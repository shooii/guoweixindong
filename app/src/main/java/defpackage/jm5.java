package defpackage;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jm5 extends lm5 {
    public static Thread$UncaughtExceptionHandler d = new jm5$a();
    public static jm5 e = new jm5(new im5$b().b(d).a("amap-global-threadPool").c());

    public jm5(im5 im5Var) {
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(im5Var.a(), im5Var.b(), im5Var.d(), TimeUnit.SECONDS, (BlockingQueue<Runnable>) im5Var.c(), im5Var);
            this.a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            ak5.l(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }

    public static jm5 f() {
        return e;
    }
}
