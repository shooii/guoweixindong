package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.EmptyHttpHeaders;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpObject;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.ReferenceCountUtil;
import java.nio.channels.ClosedChannelException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketClientHandshaker$4 extends ChannelInboundHandlerAdapter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private FullHttpResponse fullHttpResponse;
    final /* synthetic */ WebSocketClientHandshaker this$0;
    final /* synthetic */ Channel val$channel;
    final /* synthetic */ ChannelPromise val$promise;

    public WebSocketClientHandshaker$4(WebSocketClientHandshaker webSocketClientHandshaker, ChannelPromise channelPromise, Channel channel) {
        this.this$0 = webSocketClientHandshaker;
        this.val$promise = channelPromise;
        this.val$channel = channel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [io.netty.handler.codec.http.FullHttpResponse, io.netty.util.ReferenceCounted] */
    private void handleHandshakeResponse(ChannelHandlerContext channelHandlerContext, HttpObject httpObject) {
        if (httpObject instanceof FullHttpResponse) {
            channelHandlerContext.pipeline().remove(this);
            tryFinishHandshake((FullHttpResponse) httpObject);
            return;
        }
        if (httpObject instanceof LastHttpContent) {
            ?? r8 = this.fullHttpResponse;
            this.fullHttpResponse = null;
            try {
                channelHandlerContext.pipeline().remove(this);
                tryFinishHandshake(r8);
                return;
            } finally {
                r8.release();
            }
        }
        if (httpObject instanceof HttpResponse) {
            HttpResponse httpResponse = (HttpResponse) httpObject;
            this.fullHttpResponse = new DefaultFullHttpResponse(httpResponse.protocolVersion(), httpResponse.status(), Unpooled.EMPTY_BUFFER, httpResponse.headers(), EmptyHttpHeaders.INSTANCE);
            if (httpResponse.decoderResult().isFailure()) {
                this.fullHttpResponse.setDecoderResult(httpResponse.decoderResult());
            }
        }
    }

    private void releaseFullHttpResponse() {
        ByteBufHolder byteBufHolder = this.fullHttpResponse;
        if (byteBufHolder != null) {
            byteBufHolder.release();
            this.fullHttpResponse = null;
        }
    }

    private void tryFinishHandshake(FullHttpResponse fullHttpResponse) {
        try {
            this.this$0.finishHandshake(this.val$channel, fullHttpResponse);
            this.val$promise.setSuccess();
        } catch (Throwable th) {
            this.val$promise.setFailure(th);
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            if (!this.val$promise.isDone()) {
                this.val$promise.tryFailure(new ClosedChannelException());
            }
            channelHandlerContext.fireChannelInactive();
        } finally {
            releaseFullHttpResponse();
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (!(obj instanceof HttpObject)) {
            super.channelRead(channelHandlerContext, obj);
            return;
        }
        try {
            handleHandshakeResponse(channelHandlerContext, (HttpObject) obj);
        } finally {
            ReferenceCountUtil.release(obj);
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) throws Exception {
        channelHandlerContext.pipeline().remove(this);
        this.val$promise.setFailure(th);
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        releaseFullHttpResponse();
    }
}
