package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zc2 implements Executor {
    public static volatile Executor b;
    public final ExecutorService a = Executors.newFixedThreadPool(2, new zc2$a(this));

    public static Executor b() {
        if (b != null) {
            return b;
        }
        synchronized (zc2.class) {
            try {
                if (b == null) {
                    b = new zc2();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
