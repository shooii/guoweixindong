package io.netty.handler.timeout;

import io.netty.channel.ChannelHandlerContext;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class IdleStateHandler$ReaderIdleTimeoutTask extends IdleStateHandler$AbstractIdleTask {
    final /* synthetic */ IdleStateHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdleStateHandler$ReaderIdleTimeoutTask(IdleStateHandler idleStateHandler, ChannelHandlerContext channelHandlerContext) {
        super(channelHandlerContext);
        this.this$0 = idleStateHandler;
    }

    @Override // io.netty.handler.timeout.IdleStateHandler$AbstractIdleTask
    public void run(ChannelHandlerContext channelHandlerContext) {
        long jAccess$300 = IdleStateHandler.access$300(this.this$0);
        if (!IdleStateHandler.access$400(this.this$0)) {
            jAccess$300 -= this.this$0.ticksInNanos() - IdleStateHandler.access$500(this.this$0);
        }
        long j = jAccess$300;
        IdleStateHandler idleStateHandler = this.this$0;
        if (j > 0) {
            IdleStateHandler.access$602(idleStateHandler, idleStateHandler.schedule(channelHandlerContext, this, j, TimeUnit.NANOSECONDS));
            return;
        }
        IdleStateHandler.access$602(idleStateHandler, idleStateHandler.schedule(channelHandlerContext, this, IdleStateHandler.access$300(idleStateHandler), TimeUnit.NANOSECONDS));
        boolean zAccess$700 = IdleStateHandler.access$700(this.this$0);
        IdleStateHandler.access$702(this.this$0, false);
        try {
            this.this$0.channelIdle(channelHandlerContext, this.this$0.newIdleStateEvent(IdleState.READER_IDLE, zAccess$700));
        } catch (Throwable th) {
            channelHandlerContext.fireExceptionCaught(th);
        }
    }
}
