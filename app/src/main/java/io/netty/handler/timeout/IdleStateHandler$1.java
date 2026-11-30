package io.netty.handler.timeout;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class IdleStateHandler$1 implements ChannelFutureListener {
    final /* synthetic */ IdleStateHandler this$0;

    public IdleStateHandler$1(IdleStateHandler idleStateHandler) {
        this.this$0 = idleStateHandler;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        IdleStateHandler idleStateHandler = this.this$0;
        IdleStateHandler.access$002(idleStateHandler, idleStateHandler.ticksInNanos());
        IdleStateHandler idleStateHandler2 = this.this$0;
        IdleStateHandler.access$102(idleStateHandler2, IdleStateHandler.access$202(idleStateHandler2, true));
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
