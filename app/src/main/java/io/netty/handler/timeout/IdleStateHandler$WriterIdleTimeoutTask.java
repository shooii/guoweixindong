package io.netty.handler.timeout;

import io.netty.channel.ChannelHandlerContext;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class IdleStateHandler$WriterIdleTimeoutTask extends IdleStateHandler$AbstractIdleTask {
    final /* synthetic */ IdleStateHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdleStateHandler$WriterIdleTimeoutTask(IdleStateHandler idleStateHandler, ChannelHandlerContext channelHandlerContext) {
        super(channelHandlerContext);
        this.this$0 = idleStateHandler;
    }

    @Override // io.netty.handler.timeout.IdleStateHandler$AbstractIdleTask
    public void run(ChannelHandlerContext channelHandlerContext) {
        long jAccess$800 = IdleStateHandler.access$800(this.this$0) - (this.this$0.ticksInNanos() - IdleStateHandler.access$000(this.this$0));
        IdleStateHandler idleStateHandler = this.this$0;
        if (jAccess$800 > 0) {
            IdleStateHandler.access$902(idleStateHandler, idleStateHandler.schedule(channelHandlerContext, this, jAccess$800, TimeUnit.NANOSECONDS));
            return;
        }
        IdleStateHandler.access$902(idleStateHandler, idleStateHandler.schedule(channelHandlerContext, this, IdleStateHandler.access$800(idleStateHandler), TimeUnit.NANOSECONDS));
        boolean zAccess$100 = IdleStateHandler.access$100(this.this$0);
        IdleStateHandler.access$102(this.this$0, false);
        try {
            if (IdleStateHandler.access$1000(this.this$0, channelHandlerContext, zAccess$100)) {
                return;
            }
            this.this$0.channelIdle(channelHandlerContext, this.this$0.newIdleStateEvent(IdleState.WRITER_IDLE, zAccess$100));
        } catch (Throwable th) {
            channelHandlerContext.fireExceptionCaught(th);
        }
    }
}
