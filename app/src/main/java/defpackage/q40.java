package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q40 implements Executor {
    public static final ThreadFactory c = new q40$a();
    public final Object a = new Object();
    public ThreadPoolExecutor b = c();

    public static /* synthetic */ void b(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        wn2.c("CameraExecutor", "A rejected execution occurred in CameraExecutor!");
    }

    public static ThreadPoolExecutor c() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), c);
        threadPoolExecutor.setRejectedExecutionHandler(new o40());
        return threadPoolExecutor;
    }

    public void d() {
        synchronized (this.a) {
            try {
                if (!this.b.isShutdown()) {
                    this.b.shutdown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(r40 r40Var) {
        ThreadPoolExecutor threadPoolExecutor;
        hw3.g(r40Var);
        synchronized (this.a) {
            try {
                if (this.b.isShutdown()) {
                    this.b = c();
                }
                threadPoolExecutor = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iMax = Math.max(1, r40Var.d().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        hw3.g(runnable);
        synchronized (this.a) {
            this.b.execute(runnable);
        }
    }
}
