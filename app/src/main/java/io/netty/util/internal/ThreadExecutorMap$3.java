package io.netty.util.internal;

import io.netty.util.concurrent.EventExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ThreadExecutorMap$3 implements ThreadFactory {
    final /* synthetic */ EventExecutor val$eventExecutor;
    final /* synthetic */ ThreadFactory val$threadFactory;

    public ThreadExecutorMap$3(ThreadFactory threadFactory, EventExecutor eventExecutor) {
        this.val$threadFactory = threadFactory;
        this.val$eventExecutor = eventExecutor;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return this.val$threadFactory.newThread(ThreadExecutorMap.apply(runnable, this.val$eventExecutor));
    }
}
