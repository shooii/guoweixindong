package io.netty.channel;

import io.netty.util.concurrent.EventExecutor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class DefaultChannelPipeline$PendingHandlerAddedTask extends DefaultChannelPipeline$PendingHandlerCallback {
    final /* synthetic */ DefaultChannelPipeline this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultChannelPipeline$PendingHandlerAddedTask(DefaultChannelPipeline defaultChannelPipeline, AbstractChannelHandlerContext abstractChannelHandlerContext) {
        super(abstractChannelHandlerContext);
        this.this$0 = defaultChannelPipeline;
    }

    @Override // io.netty.channel.DefaultChannelPipeline$PendingHandlerCallback
    public void execute() {
        EventExecutor eventExecutorExecutor = this.ctx.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            DefaultChannelPipeline.access$100(this.this$0, this.ctx);
            return;
        }
        try {
            eventExecutorExecutor.execute(this);
        } catch (RejectedExecutionException e) {
            if (DefaultChannelPipeline.logger.isWarnEnabled()) {
                DefaultChannelPipeline.logger.warn("Can't invoke handlerAdded() as the EventExecutor {} rejected it, removing handler {}.", new Object[]{eventExecutorExecutor, this.ctx.name(), e});
            }
            DefaultChannelPipeline.access$800(this.this$0, this.ctx);
            this.ctx.setRemoved();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        DefaultChannelPipeline.access$100(this.this$0, this.ctx);
    }
}
