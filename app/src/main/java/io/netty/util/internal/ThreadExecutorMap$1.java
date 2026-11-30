package io.netty.util.internal;

import io.netty.util.concurrent.EventExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ThreadExecutorMap$1 implements Executor {
    final /* synthetic */ EventExecutor val$eventExecutor;
    final /* synthetic */ Executor val$executor;

    public ThreadExecutorMap$1(Executor executor, EventExecutor eventExecutor) {
        this.val$executor = executor;
        this.val$eventExecutor = eventExecutor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.val$executor.execute(ThreadExecutorMap.apply(runnable, this.val$eventExecutor));
    }
}
