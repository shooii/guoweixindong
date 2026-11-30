package io.netty.channel;

import io.netty.util.internal.ThrowableUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CombinedChannelDuplexHandler$1 extends CombinedChannelDuplexHandler$DelegatingChannelHandlerContext {
    final /* synthetic */ CombinedChannelDuplexHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedChannelDuplexHandler$1(CombinedChannelDuplexHandler combinedChannelDuplexHandler, ChannelHandlerContext channelHandlerContext, ChannelHandler channelHandler) {
        super(channelHandlerContext, channelHandler);
        this.this$0 = combinedChannelDuplexHandler;
    }

    @Override // io.netty.channel.CombinedChannelDuplexHandler$DelegatingChannelHandlerContext, io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireExceptionCaught(Throwable th) {
        if (CombinedChannelDuplexHandler.access$000(this.this$0).removed) {
            super.fireExceptionCaught(th);
            return this;
        }
        try {
            CombinedChannelDuplexHandler.access$100(this.this$0).exceptionCaught(CombinedChannelDuplexHandler.access$000(this.this$0), th);
            return this;
        } catch (Throwable th2) {
            if (CombinedChannelDuplexHandler.access$200().isDebugEnabled()) {
                CombinedChannelDuplexHandler.access$200().debug("An exception {}was thrown by a user handler's exceptionCaught() method while handling the following exception:", ThrowableUtil.stackTraceToString(th2), th);
            } else if (CombinedChannelDuplexHandler.access$200().isWarnEnabled()) {
                CombinedChannelDuplexHandler.access$200().warn("An exception '{}' [enable DEBUG level for full stacktrace] was thrown by a user handler's exceptionCaught() method while handling the following exception:", th2, th);
            }
            return this;
        }
    }

    @Override // io.netty.channel.CombinedChannelDuplexHandler$DelegatingChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireExceptionCaught(Throwable th) {
        return fireExceptionCaught(th);
    }
}
