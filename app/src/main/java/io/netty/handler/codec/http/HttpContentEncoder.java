package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.MessageToMessageCodec;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.StringUtil;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class HttpContentEncoder extends MessageToMessageCodec<HttpRequest, HttpObject> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private EmbeddedChannel encoder;
    private static final CharSequence ZERO_LENGTH_HEAD = "HEAD";
    private static final CharSequence ZERO_LENGTH_CONNECT = "CONNECT";
    private final Queue<CharSequence> acceptEncodingQueue = new ArrayDeque();
    private HttpContentEncoder$State state = HttpContentEncoder$State.AWAIT_HEADERS;

    private void cleanup() {
        EmbeddedChannel embeddedChannel = this.encoder;
        if (embeddedChannel != null) {
            embeddedChannel.finishAndReleaseAll();
            this.encoder = null;
        }
    }

    private void cleanupSafely(ChannelHandlerContext channelHandlerContext) {
        try {
            cleanup();
        } catch (Throwable th) {
            channelHandlerContext.fireExceptionCaught(th);
        }
    }

    private boolean encodeContent(HttpContent httpContent, List<Object> list) {
        encode(httpContent.content(), list);
        if (!(httpContent instanceof LastHttpContent)) {
            return false;
        }
        finishEncode(list);
        HttpHeaders httpHeadersTrailingHeaders = ((LastHttpContent) httpContent).trailingHeaders();
        if (httpHeadersTrailingHeaders.isEmpty()) {
            list.add(LastHttpContent.EMPTY_LAST_CONTENT);
            return true;
        }
        list.add(new ComposedLastHttpContent(httpHeadersTrailingHeaders, DecoderResult.SUCCESS));
        return true;
    }

    private void encodeFullResponse(HttpResponse httpResponse, HttpContent httpContent, List<Object> list) {
        encodeContent(httpContent, list);
        if (!HttpUtil.isContentLengthSet(httpResponse)) {
            httpResponse.headers().set(HttpHeaderNames.TRANSFER_ENCODING, HttpHeaderValues.CHUNKED);
            return;
        }
        int i = 0;
        for (int size = list.size(); size < list.size(); size++) {
            Object obj = list.get(size);
            if (obj instanceof HttpContent) {
                i += ((HttpContent) obj).content().readableBytes();
            }
        }
        HttpUtil.setContentLength(httpResponse, i);
    }

    private static void ensureContent(HttpObject httpObject) {
        if (httpObject instanceof HttpContent) {
            return;
        }
        throw new IllegalStateException("unexpected message type: " + httpObject.getClass().getName() + " (expected: " + HttpContent.class.getSimpleName() + ')');
    }

    private static void ensureHeaders(HttpObject httpObject) {
        if (httpObject instanceof HttpResponse) {
            return;
        }
        throw new IllegalStateException("unexpected message type: " + httpObject.getClass().getName() + " (expected: " + HttpResponse.class.getSimpleName() + ')');
    }

    private void fetchEncoderOutput(List<Object> list) {
        while (true) {
            ByteBuf byteBuf = (ByteBuf) this.encoder.readOutbound();
            if (byteBuf == null) {
                return;
            }
            if (byteBuf.isReadable()) {
                list.add(new DefaultHttpContent(byteBuf));
            } else {
                byteBuf.release();
            }
        }
    }

    private void finishEncode(List<Object> list) {
        if (this.encoder.finish()) {
            fetchEncoderOutput(list);
        }
        this.encoder = null;
    }

    private static boolean isPassthru(HttpVersion httpVersion, int i, CharSequence charSequence) {
        if (i < 200 || i == 204 || i == 304 || charSequence == ZERO_LENGTH_HEAD) {
            return true;
        }
        return (charSequence == ZERO_LENGTH_CONNECT && i == 200) || httpVersion == HttpVersion.HTTP_1_0;
    }

    @Override // io.netty.handler.codec.MessageToMessageCodec
    public boolean acceptOutboundMessage(Object obj) throws Exception {
        return (obj instanceof HttpContent) || (obj instanceof HttpResponse);
    }

    public abstract HttpContentEncoder$Result beginEncode(HttpResponse httpResponse, String str) throws Exception;

    /* JADX WARN: Multi-variable type inference failed */
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        cleanupSafely(channelHandlerContext);
        super/*io.netty.channel.ChannelInboundHandlerAdapter*/.channelInactive(channelHandlerContext);
    }

    /* JADX INFO: renamed from: decode, reason: avoid collision after fix types in other method */
    public void decode2(ChannelHandlerContext channelHandlerContext, HttpRequest httpRequest, List<Object> list) throws Exception {
        String strJoin;
        List<String> all = httpRequest.headers().getAll(HttpHeaderNames.ACCEPT_ENCODING);
        int size = all.size();
        if (size != 0) {
            strJoin = size != 1 ? StringUtil.join(",", all) : all.get(0);
        } else {
            strJoin = HttpContentDecoder.IDENTITY;
        }
        HttpMethod httpMethodMethod = httpRequest.method();
        if (HttpMethod.HEAD.equals(httpMethodMethod)) {
            strJoin = ZERO_LENGTH_HEAD;
        } else if (HttpMethod.CONNECT.equals(httpMethodMethod)) {
            strJoin = ZERO_LENGTH_CONNECT;
        }
        this.acceptEncodingQueue.add(strJoin);
        list.add(ReferenceCountUtil.retain(httpRequest));
    }

    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    public void encode2(ChannelHandlerContext channelHandlerContext, HttpObject httpObject, List<Object> list) throws Exception {
        CharSequence charSequencePoll;
        boolean z = (httpObject instanceof HttpResponse) && (httpObject instanceof LastHttpContent);
        int i = HttpContentEncoder$1.$SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State[this.state.ordinal()];
        if (i == 1) {
            ensureHeaders(httpObject);
            ByteBufHolder byteBufHolder = (HttpResponse) httpObject;
            int iCode = byteBufHolder.status().code();
            if (byteBufHolder.status().codeClass() == HttpStatusClass.INFORMATIONAL) {
                charSequencePoll = null;
            } else {
                charSequencePoll = this.acceptEncodingQueue.poll();
                if (charSequencePoll == null) {
                    uk5.a("cannot send more responses than requests");
                    return;
                }
            }
            if (isPassthru(byteBufHolder.protocolVersion(), iCode, charSequencePoll)) {
                if (z) {
                    list.add(ReferenceCountUtil.retain(byteBufHolder));
                    return;
                } else {
                    list.add(ReferenceCountUtil.retain(byteBufHolder));
                    this.state = HttpContentEncoder$State.PASS_THROUGH;
                    return;
                }
            }
            if (z && !byteBufHolder.content().isReadable()) {
                list.add(ReferenceCountUtil.retain(byteBufHolder));
                return;
            }
            HttpContentEncoder$Result httpContentEncoder$ResultBeginEncode = beginEncode(byteBufHolder, charSequencePoll.toString());
            if (httpContentEncoder$ResultBeginEncode == null) {
                if (z) {
                    list.add(ReferenceCountUtil.retain(byteBufHolder));
                    return;
                } else {
                    list.add(ReferenceCountUtil.retain(byteBufHolder));
                    this.state = HttpContentEncoder$State.PASS_THROUGH;
                    return;
                }
            }
            this.encoder = httpContentEncoder$ResultBeginEncode.contentEncoder();
            byteBufHolder.headers().set(HttpHeaderNames.CONTENT_ENCODING, httpContentEncoder$ResultBeginEncode.targetContentEncoding());
            if (z) {
                DefaultHttpResponse defaultHttpResponse = new DefaultHttpResponse(byteBufHolder.protocolVersion(), byteBufHolder.status());
                defaultHttpResponse.headers().set(byteBufHolder.headers());
                list.add(defaultHttpResponse);
                ensureContent(byteBufHolder);
                encodeFullResponse(defaultHttpResponse, (HttpContent) byteBufHolder, list);
                return;
            }
            byteBufHolder.headers().remove(HttpHeaderNames.CONTENT_LENGTH);
            byteBufHolder.headers().set(HttpHeaderNames.TRANSFER_ENCODING, HttpHeaderValues.CHUNKED);
            list.add(ReferenceCountUtil.retain(byteBufHolder));
            this.state = HttpContentEncoder$State.AWAIT_CONTENT;
            if (!(httpObject instanceof HttpContent)) {
                return;
            }
        } else if (i != 2) {
            if (i != 3) {
                return;
            }
            ensureContent(httpObject);
            list.add(ReferenceCountUtil.retain(httpObject));
            if (httpObject instanceof LastHttpContent) {
                this.state = HttpContentEncoder$State.AWAIT_HEADERS;
                return;
            }
            return;
        }
        ensureContent(httpObject);
        if (encodeContent((HttpContent) httpObject, list)) {
            this.state = HttpContentEncoder$State.AWAIT_HEADERS;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        cleanupSafely(channelHandlerContext);
        super/*io.netty.channel.ChannelHandlerAdapter*/.handlerRemoved(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.MessageToMessageCodec
    public /* bridge */ /* synthetic */ void decode(ChannelHandlerContext channelHandlerContext, HttpRequest httpRequest, List list) throws Exception {
        decode2(channelHandlerContext, httpRequest, (List<Object>) list);
    }

    @Override // io.netty.handler.codec.MessageToMessageCodec
    public /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, HttpObject httpObject, List list) throws Exception {
        encode2(channelHandlerContext, httpObject, (List<Object>) list);
    }

    private void encode(ByteBuf byteBuf, List<Object> list) {
        this.encoder.writeOutbound(new Object[]{byteBuf.retain()});
        fetchEncoderOutput(list);
    }
}
