package defpackage;

import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r2 {
    public final boolean a;
    public final Executor b;
    public final Map c;
    public final ReferenceQueue d;
    public q81$a e;
    public volatile boolean f;

    public r2(boolean z, Executor executor) {
        this.c = new HashMap();
        this.d = new ReferenceQueue();
        this.a = z;
        this.b = executor;
        executor.execute(new r2$b(this));
    }

    public synchronized void a(fi2 fi2Var, q81 q81Var) {
        r2$c r2_c = (r2$c) this.c.put(fi2Var, new r2$c(fi2Var, q81Var, this.d, this.a));
        if (r2_c != null) {
            r2_c.a();
        }
    }

    public void b() {
        while (!this.f) {
            try {
                c((r2$c) this.d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void c(r2$c r2_c) {
        u64 u64Var;
        synchronized (this) {
            this.c.remove(r2_c.a);
            if (r2_c.b && (u64Var = r2_c.c) != null) {
                this.e.b(r2_c.a, new q81(u64Var, true, false, r2_c.a, this.e));
            }
        }
    }

    public synchronized void d(fi2 fi2Var) {
        r2$c r2_c = (r2$c) this.c.remove(fi2Var);
        if (r2_c != null) {
            r2_c.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized q81 e(fi2 fi2Var) {
        r2$c r2_c = (r2$c) this.c.get(fi2Var);
        if (r2_c == null) {
            return null;
        }
        q81 q81Var = (q81) r2_c.get();
        if (q81Var == null) {
            c(r2_c);
        }
        return q81Var;
    }

    public void f(q81$a q81_a) {
        synchronized (q81_a) {
            synchronized (this) {
                this.e = q81_a;
            }
        }
    }

    public r2(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new r2$a()));
    }
}
