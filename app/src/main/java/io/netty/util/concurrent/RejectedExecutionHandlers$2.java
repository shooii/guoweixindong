package io.netty.util.concurrent;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class RejectedExecutionHandlers$2 implements RejectedExecutionHandler {
    final /* synthetic */ long val$backOffNanos;
    final /* synthetic */ int val$retries;

    public RejectedExecutionHandlers$2(int i, long j) {
        this.val$retries = i;
        this.val$backOffNanos = j;
    }

    @Override // io.netty.util.concurrent.RejectedExecutionHandler
    public void rejected(Runnable runnable, SingleThreadEventExecutor singleThreadEventExecutor) {
        if (!singleThreadEventExecutor.inEventLoop()) {
            for (int i = 0; i < this.val$retries; i++) {
                singleThreadEventExecutor.wakeup(false);
                LockSupport.parkNanos(this.val$backOffNanos);
                if (singleThreadEventExecutor.offerTask(runnable)) {
                    return;
                }
            }
        }
        throw new RejectedExecutionException();
    }
}
