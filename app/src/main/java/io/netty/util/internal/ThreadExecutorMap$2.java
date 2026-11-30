package io.netty.util.internal;

import io.netty.util.concurrent.EventExecutor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ThreadExecutorMap$2 implements Runnable {
    final /* synthetic */ Runnable val$command;
    final /* synthetic */ EventExecutor val$eventExecutor;

    public ThreadExecutorMap$2(EventExecutor eventExecutor, Runnable runnable) {
        this.val$eventExecutor = eventExecutor;
        this.val$command = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        ThreadExecutorMap.access$000(this.val$eventExecutor);
        try {
            this.val$command.run();
        } finally {
            ThreadExecutorMap.access$000(null);
        }
    }
}
