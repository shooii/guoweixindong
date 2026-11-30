package io.netty.util.concurrent;

import io.netty.util.internal.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class GlobalEventExecutor$TaskRunner implements Runnable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ GlobalEventExecutor this$0;

    public GlobalEventExecutor$TaskRunner(GlobalEventExecutor globalEventExecutor) {
        this.this$0 = globalEventExecutor;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            Runnable runnableTakeTask = this.this$0.takeTask();
            if (runnableTakeTask != null) {
                try {
                    AbstractEventExecutor.runTask(runnableTakeTask);
                } catch (Throwable th) {
                    GlobalEventExecutor.access$000().warn("Unexpected exception from the global event executor: ", th);
                }
                if (runnableTakeTask != this.this$0.quietPeriodTask) {
                    continue;
                }
            }
            GlobalEventExecutor globalEventExecutor = this.this$0;
            PriorityQueue<ScheduledFutureTask<?>> priorityQueue = globalEventExecutor.scheduledTaskQueue;
            if (globalEventExecutor.taskQueue.isEmpty() && (priorityQueue == null || priorityQueue.size() == 1)) {
                GlobalEventExecutor.access$100(this.this$0).compareAndSet(true, false);
                if (this.this$0.taskQueue.isEmpty() || !GlobalEventExecutor.access$100(this.this$0).compareAndSet(false, true)) {
                    return;
                }
            }
        }
    }
}
