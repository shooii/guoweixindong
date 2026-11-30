package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cv1 {
    public final Executor a;
    public final ev1 b;
    public final Object c;
    public int d;
    public boolean e;
    public boolean f;
    public final List g;
    public final Runnable h;

    public cv1(Executor executor, ev1 ev1Var) {
        executor.getClass();
        ev1Var.getClass();
        this.a = executor;
        this.b = ev1Var;
        this.c = new Object();
        this.g = new ArrayList();
        this.h = new bv1(this);
    }

    public static void a(cv1 cv1Var) {
        synchronized (cv1Var.c) {
            try {
                cv1Var.e = false;
                if (cv1Var.d == 0 && !cv1Var.f) {
                    cv1Var.b.invoke();
                    cv1Var.b();
                }
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.c) {
            try {
                this.f = true;
                Iterator it = this.g.iterator();
                while (it.hasNext()) {
                    ((ev1) it.next()).invoke();
                }
                this.g.clear();
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z;
        synchronized (this.c) {
            z = this.f;
        }
        return z;
    }
}
