package io.netty.channel;

import io.netty.buffer.ByteBufAllocator;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.EventExecutor;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CombinedChannelDuplexHandler$DelegatingChannelHandlerContext implements ChannelHandlerContext {
    private final ChannelHandlerContext ctx;
    private final ChannelHandler handler;
    boolean removed;

    public CombinedChannelDuplexHandler$DelegatingChannelHandlerContext(ChannelHandlerContext channelHandlerContext, ChannelHandler channelHandler) {
        this.ctx = channelHandlerContext;
        this.handler = channelHandler;
    }

    public static /* synthetic */ ChannelHandlerContext access$300(CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext) {
        return combinedChannelDuplexHandler$DelegatingChannelHandlerContext.ctx;
    }

    public static /* synthetic */ void access$400(CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext) {
        combinedChannelDuplexHandler$DelegatingChannelHandlerContext.remove0();
    }

    private void remove0() {
        if (this.removed) {
            return;
        }
        this.removed = true;
        try {
            this.handler.handlerRemoved(this);
        } catch (Throwable th) {
            fireExceptionCaught((Throwable) new ChannelPipelineException(this.handler.getClass().getName().concat(".handlerRemoved() has thrown an exception."), th));
        }
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public ByteBufAllocator alloc() {
        return this.ctx.alloc();
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public <T> Attribute<T> attr(AttributeKey<T> attributeKey) {
        return this.ctx.channel().attr(attributeKey);
    }

    public ChannelFuture bind(SocketAddress socketAddress) {
        return this.ctx.bind(socketAddress);
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public Channel channel() {
        return this.ctx.channel();
    }

    public ChannelFuture close() {
        return this.ctx.close();
    }

    public ChannelFuture connect(SocketAddress socketAddress) {
        return this.ctx.connect(socketAddress);
    }

    public ChannelFuture deregister() {
        return this.ctx.deregister();
    }

    public ChannelFuture disconnect() {
        return this.ctx.disconnect();
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public EventExecutor executor() {
        return this.ctx.executor();
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelActive() {
        this.ctx.fireChannelActive();
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelInactive() {
        this.ctx.fireChannelInactive();
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelRead(Object obj) {
        this.ctx.fireChannelRead(obj);
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelReadComplete() {
        this.ctx.fireChannelReadComplete();
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelRegistered() {
        this.ctx.fireChannelRegistered();
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelUnregistered() {
        this.ctx.fireChannelUnregistered();
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelWritabilityChanged() {
        this.ctx.fireChannelWritabilityChanged();
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireExceptionCaught(Throwable th) {
        this.ctx.fireExceptionCaught(th);
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireUserEventTriggered(Object obj) {
        this.ctx.fireUserEventTriggered(obj);
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public ChannelHandlerContext flush() {
        this.ctx.flush();
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public ChannelHandler handler() {
        return this.ctx.handler();
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public <T> boolean hasAttr(AttributeKey<T> attributeKey) {
        return this.ctx.channel().hasAttr(attributeKey);
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public boolean isRemoved() {
        return this.removed || this.ctx.isRemoved();
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public String name() {
        return this.ctx.name();
    }

    public ChannelFuture newFailedFuture(Throwable th) {
        return this.ctx.newFailedFuture(th);
    }

    public ChannelProgressivePromise newProgressivePromise() {
        return this.ctx.newProgressivePromise();
    }

    public ChannelPromise newPromise() {
        return this.ctx.newPromise();
    }

    public ChannelFuture newSucceededFuture() {
        return this.ctx.newSucceededFuture();
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public ChannelPipeline pipeline() {
        return this.ctx.pipeline();
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public ChannelHandlerContext read() {
        this.ctx.read();
        return this;
    }

    public final void remove() {
        EventExecutor eventExecutorExecutor = executor();
        if (eventExecutorExecutor.inEventLoop()) {
            remove0();
        } else {
            eventExecutorExecutor.execute(new CombinedChannelDuplexHandler$DelegatingChannelHandlerContext$1(this));
        }
    }

    public ChannelPromise voidPromise() {
        return this.ctx.voidPromise();
    }

    public ChannelFuture write(Object obj) {
        return this.ctx.write(obj);
    }

    public ChannelFuture writeAndFlush(Object obj, ChannelPromise channelPromise) {
        return this.ctx.writeAndFlush(obj, channelPromise);
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelActive() {
        return fireChannelActive();
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelInactive() {
        return fireChannelInactive();
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelRead(Object obj) {
        return fireChannelRead(obj);
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelReadComplete() {
        return fireChannelReadComplete();
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelRegistered() {
        return fireChannelRegistered();
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelUnregistered() {
        return fireChannelUnregistered();
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelWritabilityChanged() {
        return fireChannelWritabilityChanged();
    }

    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireExceptionCaught(Throwable th) {
        return fireExceptionCaught(th);
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireUserEventTriggered(Object obj) {
        return fireUserEventTriggered(obj);
    }

    /* JADX INFO: renamed from: flush, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ChannelOutboundInvoker m103flush() {
        return flush();
    }

    /* JADX INFO: renamed from: read, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ChannelOutboundInvoker m104read() {
        return read();
    }

    public ChannelFuture bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
        return this.ctx.bind(socketAddress, channelPromise);
    }

    public ChannelFuture close(ChannelPromise channelPromise) {
        return this.ctx.close(channelPromise);
    }

    public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2) {
        return this.ctx.connect(socketAddress, socketAddress2);
    }

    public ChannelFuture deregister(ChannelPromise channelPromise) {
        return this.ctx.deregister(channelPromise);
    }

    public ChannelFuture disconnect(ChannelPromise channelPromise) {
        return this.ctx.disconnect(channelPromise);
    }

    public ChannelFuture write(Object obj, ChannelPromise channelPromise) {
        return this.ctx.write(obj, channelPromise);
    }

    public ChannelFuture writeAndFlush(Object obj) {
        return this.ctx.writeAndFlush(obj);
    }

    public ChannelFuture connect(SocketAddress socketAddress, ChannelPromise channelPromise) {
        return this.ctx.connect(socketAddress, channelPromise);
    }

    public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        return this.ctx.connect(socketAddress, socketAddress2, channelPromise);
    }
}
