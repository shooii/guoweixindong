package okhttp3.internal.concurrent;

import defpackage.y55;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class TaskRunner$runnable$1 implements Runnable {
    final /* synthetic */ TaskRunner this$0;

    public TaskRunner$runnable$1(TaskRunner taskRunner) {
        this.this$0 = taskRunner;
    }

    @Override // java.lang.Runnable
    public void run() {
        Task taskAwaitTaskToRun;
        long jNanoTime;
        while (true) {
            TaskRunner taskRunner = this.this$0;
            synchronized (taskRunner) {
                taskAwaitTaskToRun = taskRunner.awaitTaskToRun();
            }
            if (taskAwaitTaskToRun == null) {
                return;
            }
            TaskQueue queue$okhttp = taskAwaitTaskToRun.getQueue$okhttp();
            queue$okhttp.getClass();
            TaskRunner taskRunner2 = this.this$0;
            boolean zIsLoggable = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
            if (zIsLoggable) {
                jNanoTime = queue$okhttp.getTaskRunner$okhttp().getBackend().nanoTime();
                TaskLoggerKt.access$log(taskAwaitTaskToRun, queue$okhttp, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                TaskRunner.access$runTask(taskRunner2, taskAwaitTaskToRun);
                try {
                    y55 y55Var = y55.a;
                    if (zIsLoggable) {
                        TaskLoggerKt.access$log(taskAwaitTaskToRun, queue$okhttp, "finished run in " + TaskLoggerKt.formatDuration(queue$okhttp.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime));
                    }
                } catch (Throwable th) {
                    if (zIsLoggable) {
                        TaskLoggerKt.access$log(taskAwaitTaskToRun, queue$okhttp, "failed a run in " + TaskLoggerKt.formatDuration(queue$okhttp.getTaskRunner$okhttp().getBackend().nanoTime() - jNanoTime));
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                taskRunner2.getBackend().execute(this);
                throw th2;
            }
        }
    }
}
