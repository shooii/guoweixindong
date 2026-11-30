package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.EmptyHttpHeaders;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpObject;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.ReferenceCountUtil;
import java.nio.channels.ClosedChannelException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketServerHandshaker$2 extends ChannelInboundHandlerAdapter {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private FullHttpRequest fullHttpRequest;
    final /* synthetic */ WebSocketServerHandshaker this$0;
    final /* synthetic */ Channel val$channel;
    final /* synthetic */ ChannelPromise val$promise;
    final /* synthetic */ HttpHeaders val$responseHeaders;

    public WebSocketServerHandshaker$2(WebSocketServerHandshaker webSocketServerHandshaker, ChannelPromise channelPromise, Channel channel, HttpHeaders httpHeaders) {
        this.this$0 = webSocketServerHandshaker;
        this.val$promise = channelPromise;
        this.val$channel = channel;
        this.val$responseHeaders = httpHeaders;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [io.netty.handler.codec.http.FullHttpRequest, io.netty.util.ReferenceCounted] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void handleHandshakeRequest(ChannelHandlerContext channelHandlerContext, HttpObject httpObject) {
        if (httpObject instanceof FullHttpRequest) {
            channelHandlerContext.pipeline().remove(this);
            this.this$0.handshake(this.val$channel, (FullHttpRequest) httpObject, this.val$responseHeaders, this.val$promise);
            return;
        }
        if (httpObject instanceof LastHttpContent) {
            ?? r9 = this.fullHttpRequest;
            this.fullHttpRequest = null;
            try {
                channelHandlerContext.pipeline().remove(this);
                this.this$0.handshake(this.val$channel, (FullHttpRequest) r9, this.val$responseHeaders, this.val$promise);
                return;
            } finally {
                r9.release();
            }
        }
        if (httpObject instanceof HttpRequest) {
            HttpRequest httpRequest = (HttpRequest) httpObject;
            this.fullHttpRequest = new DefaultFullHttpRequest(httpRequest.protocolVersion(), httpRequest.method(), httpRequest.uri(), Unpooled.EMPTY_BUFFER, httpRequest.headers(), EmptyHttpHeaders.INSTANCE);
            if (httpRequest.decoderResult().isFailure()) {
                this.fullHttpRequest.setDecoderResult(httpRequest.decoderResult());
            }
        }
    }

    private void releaseFullHttpRequest() {
        ByteBufHolder byteBufHolder = this.fullHttpRequest;
        if (byteBufHolder != null) {
            byteBufHolder.release();
            this.fullHttpRequest = null;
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
            releaseFullHttpRequest();
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (!(obj instanceof HttpObject)) {
            super.channelRead(channelHandlerContext, obj);
            return;
        }
        try {
            handleHandshakeRequest(channelHandlerContext, (HttpObject) obj);
        } finally {
            ReferenceCountUtil.release(obj);
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) throws Exception {
        channelHandlerContext.pipeline().remove(this);
        this.val$promise.tryFailure(th);
        channelHandlerContext.fireExceptionCaught(th);
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        releaseFullHttpRequest();
    }
}
