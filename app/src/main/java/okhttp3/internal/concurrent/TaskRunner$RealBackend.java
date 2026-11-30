package okhttp3.internal.concurrent;

import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class TaskRunner$RealBackend implements TaskRunner$Backend {
    private final ThreadPoolExecutor executor;

    public TaskRunner$RealBackend(ThreadFactory threadFactory) {
        threadFactory.getClass();
        this.executor = new ThreadPoolExecutor(0, Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
    }

    @Override // okhttp3.internal.concurrent.TaskRunner$Backend
    public void beforeTask(TaskRunner taskRunner) {
        taskRunner.getClass();
    }

    @Override // okhttp3.internal.concurrent.TaskRunner$Backend
    public void coordinatorNotify(TaskRunner taskRunner) {
        taskRunner.getClass();
        taskRunner.notify();
    }

    @Override // okhttp3.internal.concurrent.TaskRunner$Backend
    public void coordinatorWait(TaskRunner taskRunner, long j) throws InterruptedException {
        taskRunner.getClass();
        long j2 = j / 1000000;
        long j3 = j - (1000000 * j2);
        if (j2 > 0 || j > 0) {
            taskRunner.wait(j2, (int) j3);
        }
    }

    @Override // okhttp3.internal.concurrent.TaskRunner$Backend
    public void execute(Runnable runnable) {
        runnable.getClass();
        this.executor.execute(runnable);
    }

    @Override // okhttp3.internal.concurrent.TaskRunner$Backend
    public long nanoTime() {
        return System.nanoTime();
    }

    public final void shutdown() {
        this.executor.shutdown();
    }
}
