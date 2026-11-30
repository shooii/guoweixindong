package io.netty.handler.timeout;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WriteTimeoutHandler$WriteTimeoutTask implements Runnable, ChannelFutureListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final ChannelHandlerContext ctx;
    WriteTimeoutHandler$WriteTimeoutTask next;
    WriteTimeoutHandler$WriteTimeoutTask prev;
    private final ChannelPromise promise;
    Future<?> scheduledFuture;
    final /* synthetic */ WriteTimeoutHandler this$0;

    public WriteTimeoutHandler$WriteTimeoutTask(WriteTimeoutHandler writeTimeoutHandler, ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        this.this$0 = writeTimeoutHandler;
        this.ctx = channelHandlerContext;
        this.promise = channelPromise;
    }

    public static /* synthetic */ ChannelHandlerContext access$000(WriteTimeoutHandler$WriteTimeoutTask writeTimeoutHandler$WriteTimeoutTask) {
        return writeTimeoutHandler$WriteTimeoutTask.ctx;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        this.scheduledFuture.cancel(false);
        if (this.ctx.executor().inEventLoop()) {
            WriteTimeoutHandler.access$100(this.this$0, this);
        } else {
            this.ctx.executor().execute(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.promise.isDone()) {
            try {
                this.this$0.writeTimedOut(this.ctx);
            } catch (Throwable th) {
                this.ctx.fireExceptionCaught(th);
            }
        }
        WriteTimeoutHandler.access$100(this.this$0, this);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
