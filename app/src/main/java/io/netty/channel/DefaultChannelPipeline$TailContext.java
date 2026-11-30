package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class DefaultChannelPipeline$TailContext extends AbstractChannelHandlerContext implements ChannelInboundHandler {
    final /* synthetic */ DefaultChannelPipeline this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultChannelPipeline$TailContext(DefaultChannelPipeline defaultChannelPipeline, DefaultChannelPipeline defaultChannelPipeline2) {
        super(defaultChannelPipeline2, null, DefaultChannelPipeline.access$400(), DefaultChannelPipeline$TailContext.class);
        this.this$0 = defaultChannelPipeline;
        setAddComplete();
    }

    @Override // io.netty.channel.ChannelInboundHandler
    public void channelActive(ChannelHandlerContext channelHandlerContext) {
        this.this$0.onUnhandledInboundChannelActive();
    }

    @Override // io.netty.channel.ChannelInboundHandler
    public void channelInactive(ChannelHandlerContext channelHandlerContext) {
        this.this$0.onUnhandledInboundChannelInactive();
    }

    @Override // io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) {
        this.this$0.onUnhandledInboundMessage(channelHandlerContext, obj);
    }

    @Override // io.netty.channel.ChannelInboundHandler
    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) {
        this.this$0.onUnhandledInboundChannelReadComplete();
    }

    @Override // io.netty.channel.ChannelInboundHandler
    public void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) {
        this.this$0.onUnhandledChannelWritabilityChanged();
    }

    @Override // io.netty.channel.ChannelInboundHandler, io.netty.channel.ChannelHandler
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) {
        this.this$0.onUnhandledInboundException(th);
    }

    @Override // io.netty.channel.ChannelInboundHandler
    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) {
        this.this$0.onUnhandledInboundUserEventTriggered(obj);
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public ChannelHandler handler() {
        return this;
    }

    @Override // io.netty.channel.ChannelInboundHandler
    public void channelRegistered(ChannelHandlerContext channelHandlerContext) {
    }

    @Override // io.netty.channel.ChannelInboundHandler
    public void channelUnregistered(ChannelHandlerContext channelHandlerContext) {
    }

    @Override // io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) {
    }

    @Override // io.netty.channel.ChannelHandler
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) {
    }
}
