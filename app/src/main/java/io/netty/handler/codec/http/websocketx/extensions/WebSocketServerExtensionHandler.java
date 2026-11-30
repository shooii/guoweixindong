package io.netty.handler.codec.http.websocketx.extensions;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketServerExtensionHandler extends ChannelDuplexHandler {
    private final List<WebSocketServerExtensionHandshaker> extensionHandshakers;
    private final Queue<List<WebSocketServerExtension>> validExtensions = new ArrayDeque(4);

    public WebSocketServerExtensionHandler(WebSocketServerExtensionHandshaker... webSocketServerExtensionHandshakerArr) {
        this.extensionHandshakers = Arrays.asList(ObjectUtil.checkNonEmpty(webSocketServerExtensionHandshakerArr, "extensionHandshakers"));
    }

    private void handlePotentialUpgrade(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise, HttpResponse httpResponse, List<WebSocketServerExtension> list) {
        HttpHeaders httpHeadersHeaders = httpResponse.headers();
        if (WebSocketExtensionUtil.isWebsocketUpgrade(httpHeadersHeaders)) {
            if (list != null && !list.isEmpty()) {
                String asString = httpHeadersHeaders.getAsString(HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS);
                ArrayList arrayList = new ArrayList(this.extensionHandshakers.size());
                Iterator<WebSocketServerExtension> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().newReponseData());
                }
                String strComputeMergeExtensionsHeaderValue = WebSocketExtensionUtil.computeMergeExtensionsHeaderValue(asString, arrayList);
                channelPromise.addListener(new WebSocketServerExtensionHandler$1(this, list, channelHandlerContext));
                if (strComputeMergeExtensionsHeaderValue != null) {
                    httpHeadersHeaders.set(HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS, strComputeMergeExtensionsHeaderValue);
                }
            }
            channelPromise.addListener(new WebSocketServerExtensionHandler$2(this, channelHandlerContext));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        String asString;
        if (obj instanceof HttpRequest) {
            HttpRequest httpRequest = (HttpRequest) obj;
            List<WebSocketServerExtension> list = null;
            if (WebSocketExtensionUtil.isWebsocketUpgrade(httpRequest.headers()) && (asString = httpRequest.headers().getAsString(HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS)) != null) {
                int iRsv = 0;
                ArrayList arrayList = null;
                for (WebSocketExtensionData webSocketExtensionData : WebSocketExtensionUtil.extractExtensions(asString)) {
                    Iterator<WebSocketServerExtensionHandshaker> it = this.extensionHandshakers.iterator();
                    WebSocketServerExtension webSocketServerExtensionHandshakeExtension = null;
                    while (webSocketServerExtensionHandshakeExtension == null && it.hasNext()) {
                        webSocketServerExtensionHandshakeExtension = it.next().handshakeExtension(webSocketExtensionData);
                    }
                    if (webSocketServerExtensionHandshakeExtension != null && (webSocketServerExtensionHandshakeExtension.rsv() & iRsv) == 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList(1);
                        }
                        iRsv |= webSocketServerExtensionHandshakeExtension.rsv();
                        arrayList.add(webSocketServerExtensionHandshakeExtension);
                    }
                }
                list = arrayList;
            }
            if (list == null) {
                list = Collections.EMPTY_LIST;
            }
            this.validExtensions.offer(list);
        }
        super/*io.netty.channel.ChannelInboundHandlerAdapter*/.channelRead(channelHandlerContext, obj);
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if (obj instanceof HttpResponse) {
            List<WebSocketServerExtension> listPoll = this.validExtensions.poll();
            HttpResponse httpResponse = (HttpResponse) obj;
            if (HttpResponseStatus.SWITCHING_PROTOCOLS.equals(httpResponse.status())) {
                handlePotentialUpgrade(channelHandlerContext, channelPromise, httpResponse, listPoll);
            }
        }
        super.write(channelHandlerContext, obj, channelPromise);
    }
}
