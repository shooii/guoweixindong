package io.netty.handler.codec.http;

import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.AsciiString;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpServerUpgradeHandler extends HttpObjectAggregator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean handlingUpgrade;
    private final HttpServerUpgradeHandler$SourceCodec sourceCodec;
    private final HttpServerUpgradeHandler$UpgradeCodecFactory upgradeCodecFactory;
    private final boolean validateHeaders;

    public HttpServerUpgradeHandler(HttpServerUpgradeHandler$SourceCodec httpServerUpgradeHandler$SourceCodec, HttpServerUpgradeHandler$UpgradeCodecFactory httpServerUpgradeHandler$UpgradeCodecFactory, int i, boolean z) {
        super(i);
        this.sourceCodec = (HttpServerUpgradeHandler$SourceCodec) ObjectUtil.checkNotNull(httpServerUpgradeHandler$SourceCodec, "sourceCodec");
        this.upgradeCodecFactory = (HttpServerUpgradeHandler$UpgradeCodecFactory) ObjectUtil.checkNotNull(httpServerUpgradeHandler$UpgradeCodecFactory, "upgradeCodecFactory");
        this.validateHeaders = z;
    }

    private FullHttpResponse createUpgradeResponse(CharSequence charSequence) {
        DefaultFullHttpResponse defaultFullHttpResponse = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.SWITCHING_PROTOCOLS, Unpooled.EMPTY_BUFFER, this.validateHeaders);
        defaultFullHttpResponse.headers().add(HttpHeaderNames.CONNECTION, HttpHeaderValues.UPGRADE);
        defaultFullHttpResponse.headers().add(HttpHeaderNames.UPGRADE, charSequence);
        return defaultFullHttpResponse;
    }

    private static List<CharSequence> splitHeader(CharSequence charSequence) {
        StringBuilder sb = new StringBuilder(charSequence.length());
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (!Character.isWhitespace(cCharAt)) {
                if (cCharAt == ',') {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                } else {
                    sb.append(cCharAt);
                }
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    private boolean upgrade(ChannelHandlerContext channelHandlerContext, FullHttpRequest fullHttpRequest) {
        CharSequence charSequence;
        HttpServerUpgradeHandler$UpgradeCodec httpServerUpgradeHandler$UpgradeCodecNewUpgradeCodec;
        List<String> all;
        List<CharSequence> listSplitHeader = splitHeader(fullHttpRequest.headers().get(HttpHeaderNames.UPGRADE));
        int size = listSplitHeader.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                charSequence = null;
                httpServerUpgradeHandler$UpgradeCodecNewUpgradeCodec = null;
                break;
            }
            charSequence = listSplitHeader.get(i);
            httpServerUpgradeHandler$UpgradeCodecNewUpgradeCodec = this.upgradeCodecFactory.newUpgradeCodec(charSequence);
            if (httpServerUpgradeHandler$UpgradeCodecNewUpgradeCodec != null) {
                break;
            }
            i++;
        }
        if (httpServerUpgradeHandler$UpgradeCodecNewUpgradeCodec != null && (all = fullHttpRequest.headers().getAll(HttpHeaderNames.CONNECTION)) != null && !all.isEmpty()) {
            StringBuilder sb = new StringBuilder(all.size() * 10);
            Iterator<String> it = all.iterator();
            while (it.hasNext()) {
                sb.append((CharSequence) it.next());
                sb.append(StringUtil.COMMA);
            }
            sb.setLength(sb.length() - 1);
            Collection<CharSequence> collectionRequiredUpgradeHeaders = httpServerUpgradeHandler$UpgradeCodecNewUpgradeCodec.requiredUpgradeHeaders();
            List<CharSequence> listSplitHeader2 = splitHeader(sb);
            if (AsciiString.containsContentEqualsIgnoreCase(listSplitHeader2, HttpHeaderNames.UPGRADE) && AsciiString.containsAllContentEqualsIgnoreCase(listSplitHeader2, collectionRequiredUpgradeHeaders)) {
                Iterator<CharSequence> it2 = collectionRequiredUpgradeHeaders.iterator();
                while (it2.hasNext()) {
                    if (!fullHttpRequest.headers().contains(it2.next())) {
                        return false;
                    }
                }
                FullHttpResponse fullHttpResponseCreateUpgradeResponse = createUpgradeResponse(charSequence);
                if (!httpServerUpgradeHandler$UpgradeCodecNewUpgradeCodec.prepareUpgradeResponse(channelHandlerContext, fullHttpRequest, fullHttpResponseCreateUpgradeResponse.headers())) {
                    return false;
                }
                HttpServerUpgradeHandler$UpgradeEvent httpServerUpgradeHandler$UpgradeEvent = new HttpServerUpgradeHandler$UpgradeEvent(charSequence, fullHttpRequest);
                try {
                    ChannelFuture channelFutureWriteAndFlush = channelHandlerContext.writeAndFlush(fullHttpResponseCreateUpgradeResponse);
                    this.sourceCodec.upgradeFrom(channelHandlerContext);
                    httpServerUpgradeHandler$UpgradeCodecNewUpgradeCodec.upgradeTo(channelHandlerContext, fullHttpRequest);
                    channelHandlerContext.pipeline().remove(this);
                    channelHandlerContext.fireUserEventTriggered(httpServerUpgradeHandler$UpgradeEvent.retain());
                    channelFutureWriteAndFlush.addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
                    return true;
                } finally {
                    httpServerUpgradeHandler$UpgradeEvent.release();
                }
            }
        }
        return false;
    }

    public void decode(ChannelHandlerContext channelHandlerContext, HttpObject httpObject, List<Object> list) throws Exception {
        FullHttpRequest fullHttpRequest;
        if (!this.handlingUpgrade) {
            if (!(httpObject instanceof HttpRequest)) {
                ReferenceCountUtil.retain(httpObject);
                channelHandlerContext.fireChannelRead(httpObject);
                return;
            }
            HttpRequest httpRequest = (HttpRequest) httpObject;
            if (!httpRequest.headers().contains(HttpHeaderNames.UPGRADE) || !shouldHandleUpgradeRequest(httpRequest)) {
                ReferenceCountUtil.retain(httpObject);
                channelHandlerContext.fireChannelRead(httpObject);
                return;
            }
            this.handlingUpgrade = true;
        }
        if (httpObject instanceof FullHttpRequest) {
            fullHttpRequest = (FullHttpRequest) httpObject;
            ReferenceCountUtil.retain(httpObject);
            list.add(httpObject);
        } else {
            super.decode(channelHandlerContext, httpObject, list);
            if (list.isEmpty()) {
                return;
            }
            this.handlingUpgrade = false;
            fullHttpRequest = (FullHttpRequest) list.get(0);
        }
        if (upgrade(channelHandlerContext, fullHttpRequest)) {
            list.clear();
        }
    }

    public boolean shouldHandleUpgradeRequest(HttpRequest httpRequest) {
        return true;
    }

    public HttpServerUpgradeHandler(HttpServerUpgradeHandler$SourceCodec httpServerUpgradeHandler$SourceCodec, HttpServerUpgradeHandler$UpgradeCodecFactory httpServerUpgradeHandler$UpgradeCodecFactory, int i) {
        this(httpServerUpgradeHandler$SourceCodec, httpServerUpgradeHandler$UpgradeCodecFactory, i, true);
    }

    public HttpServerUpgradeHandler(HttpServerUpgradeHandler$SourceCodec httpServerUpgradeHandler$SourceCodec, HttpServerUpgradeHandler$UpgradeCodecFactory httpServerUpgradeHandler$UpgradeCodecFactory) {
        this(httpServerUpgradeHandler$SourceCodec, httpServerUpgradeHandler$UpgradeCodecFactory, 0);
    }

    @Override // io.netty.handler.codec.MessageAggregator, io.netty.handler.codec.MessageToMessageDecoder
    public /* bridge */ /* synthetic */ void decode(ChannelHandlerContext channelHandlerContext, Object obj, List list) throws Exception {
        decode(channelHandlerContext, (HttpObject) obj, (List<Object>) list);
    }
}
