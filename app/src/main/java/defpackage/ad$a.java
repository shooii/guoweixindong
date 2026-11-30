package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ad$a implements Executor {
    public final Object a = new Object();
    public final Queue b = new ArrayDeque();
    public final Executor c;
    public Runnable d;

    public ad$a(Executor executor) {
        this.c = executor;
    }

    public static /* synthetic */ void b(ad$a ad_a, Runnable runnable) {
        ad_a.getClass();
        try {
            runnable.run();
        } finally {
            ad_a.c();
        }
    }

    public void c() {
        synchronized (this.a) {
            try {
                Runnable runnable = (Runnable) this.b.poll();
                this.d = runnable;
                if (runnable != null) {
                    this.c.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.a) {
            try {
                this.b.add(new zc(this, runnable));
                if (this.d == null) {
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
