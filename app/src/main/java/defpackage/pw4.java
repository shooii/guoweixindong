package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class pw4 {
    public boolean b;
    public final Object a = new Object();
    public final Queue c = new ArrayDeque();
    public final AtomicReference d = new AtomicReference();

    public static /* bridge */ /* synthetic */ AtomicReference b(pw4 pw4Var) {
        return pw4Var.d;
    }

    public static /* bridge */ /* synthetic */ void c(pw4 pw4Var) {
        pw4Var.d();
    }

    public void a(Executor executor, Runnable runnable) {
        synchronized (this.a) {
            try {
                if (this.b) {
                    this.c.add(new rc7(executor, runnable, null));
                } else {
                    this.b = true;
                    e(executor, runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                if (this.c.isEmpty()) {
                    this.b = false;
                } else {
                    rc7 rc7Var = (rc7) this.c.remove();
                    e(rc7Var.a, rc7Var.b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(Executor executor, Runnable runnable) {
        try {
            executor.execute(new fa7(this, runnable));
        } catch (RejectedExecutionException unused) {
            d();
        }
    }
}
