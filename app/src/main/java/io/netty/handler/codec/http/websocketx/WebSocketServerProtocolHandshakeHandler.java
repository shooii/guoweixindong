package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpObject;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.ssl.SslHandler;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
class WebSocketServerProtocolHandshakeHandler extends ChannelInboundHandlerAdapter {
    private ChannelHandlerContext ctx;
    private ChannelPromise handshakePromise;
    private boolean isWebSocketPath;
    private final WebSocketServerProtocolConfig serverConfig;

    public WebSocketServerProtocolHandshakeHandler(WebSocketServerProtocolConfig webSocketServerProtocolConfig) {
        this.serverConfig = (WebSocketServerProtocolConfig) ObjectUtil.checkNotNull(webSocketServerProtocolConfig, "serverConfig");
    }

    public static /* synthetic */ ChannelHandlerContext access$000(WebSocketServerProtocolHandshakeHandler webSocketServerProtocolHandshakeHandler) {
        return webSocketServerProtocolHandshakeHandler.ctx;
    }

    private void applyHandshakeTimeout() {
        ChannelPromise channelPromise = this.handshakePromise;
        long jHandshakeTimeoutMillis = this.serverConfig.handshakeTimeoutMillis();
        if (jHandshakeTimeoutMillis <= 0 || channelPromise.isDone()) {
            return;
        }
        channelPromise.addListener(new WebSocketServerProtocolHandshakeHandler$3(this, this.ctx.executor().schedule((Runnable) new WebSocketServerProtocolHandshakeHandler$2(this, channelPromise), jHandshakeTimeoutMillis, TimeUnit.MILLISECONDS)));
    }

    private boolean checkNextUri(String str, String str2) {
        char cCharAt;
        int length = str2.length();
        return str.length() <= length || (cCharAt = str.charAt(length)) == '/' || cCharAt == '?';
    }

    private static String getWebSocketLocation(ChannelPipeline channelPipeline, HttpRequest httpRequest, String str) {
        return (channelPipeline.get(SslHandler.class) != null ? "wss" : "ws") + "://" + httpRequest.headers().get(HttpHeaderNames.HOST) + str;
    }

    private boolean isWebSocketPath(HttpRequest httpRequest) {
        String strWebsocketPath = this.serverConfig.websocketPath();
        String strUri = httpRequest.uri();
        boolean zStartsWith = strUri.startsWith(strWebsocketPath);
        boolean z = "/".equals(strWebsocketPath) || checkNextUri(strUri, strWebsocketPath);
        if (this.serverConfig.checkStartsWith()) {
            return zStartsWith && z;
        }
        return strUri.equals(strWebsocketPath);
    }

    private static void sendHttpResponse(ChannelHandlerContext channelHandlerContext, HttpRequest httpRequest, HttpResponse httpResponse) {
        ChannelFuture channelFutureWriteAndFlush = channelHandlerContext.writeAndFlush(httpResponse);
        if (HttpUtil.isKeepAlive(httpRequest) && httpResponse.status().code() == 200) {
            return;
        }
        channelFutureWriteAndFlush.addListener(ChannelFutureListener.CLOSE);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        HttpObject httpObject = (HttpObject) obj;
        if (!(httpObject instanceof HttpRequest)) {
            if (this.isWebSocketPath) {
                ReferenceCountUtil.release(obj);
                return;
            } else {
                channelHandlerContext.fireChannelRead(obj);
                return;
            }
        }
        HttpRequest httpRequest = (HttpRequest) httpObject;
        boolean zIsWebSocketPath = isWebSocketPath(httpRequest);
        this.isWebSocketPath = zIsWebSocketPath;
        if (!zIsWebSocketPath) {
            channelHandlerContext.fireChannelRead(obj);
            return;
        }
        try {
            if (!HttpMethod.GET.equals(httpRequest.method())) {
                sendHttpResponse(channelHandlerContext, httpRequest, new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.FORBIDDEN, channelHandlerContext.alloc().buffer(0)));
                return;
            }
            WebSocketServerHandshaker webSocketServerHandshakerNewHandshaker = new WebSocketServerHandshakerFactory(getWebSocketLocation(channelHandlerContext.pipeline(), httpRequest, this.serverConfig.websocketPath()), this.serverConfig.subprotocols(), this.serverConfig.decoderConfig()).newHandshaker(httpRequest);
            ChannelPromise channelPromise = this.handshakePromise;
            if (webSocketServerHandshakerNewHandshaker == null) {
                WebSocketServerHandshakerFactory.sendUnsupportedVersionResponse(channelHandlerContext.channel());
            } else {
                WebSocketServerProtocolHandler.setHandshaker(channelHandlerContext.channel(), webSocketServerHandshakerNewHandshaker);
                channelHandlerContext.pipeline().remove(this);
                webSocketServerHandshakerNewHandshaker.handshake(channelHandlerContext.channel(), httpRequest).addListener(new WebSocketServerProtocolHandshakeHandler$1(this, channelPromise, channelHandlerContext, httpRequest, webSocketServerHandshakerNewHandshaker));
                applyHandshakeTimeout();
            }
        } finally {
            ReferenceCountUtil.release(httpRequest);
        }
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) {
        this.ctx = channelHandlerContext;
        this.handshakePromise = channelHandlerContext.newPromise();
    }
}
