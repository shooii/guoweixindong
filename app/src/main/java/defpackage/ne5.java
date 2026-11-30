package defpackage;

import android.content.Context;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ne5 {
    public final ne5$a a;
    public final mz1 b;
    public final mz1 c;
    public boolean d;
    public boolean e;

    public ne5(Context context, Looper looper, jc0 jc0Var) {
        this.a = new ne5$a(context.getApplicationContext());
        this.b = jc0Var.c(looper, null);
        this.c = jc0Var.c(Looper.getMainLooper(), null);
    }

    public static /* synthetic */ void a(ne5 ne5Var, AtomicBoolean atomicBoolean, boolean z, boolean z2) {
        ne5Var.getClass();
        atomicBoolean.set(false);
        ne5$a.b(ne5Var.a, z, z2);
    }

    public static /* synthetic */ void b(ne5 ne5Var, AtomicBoolean atomicBoolean) {
        ne5$a.c(ne5Var.a, atomicBoolean);
    }

    public static /* synthetic */ void c(ne5 ne5Var, boolean z, boolean z2) {
        ne5$a.b(ne5Var.a, z, z2);
    }

    public static /* synthetic */ boolean d(boolean z, boolean z2) {
        return h(z, z2);
    }

    public static boolean h(boolean z, boolean z2) {
        return z && z2;
    }

    public final void e(boolean z, boolean z2) {
        if (h(z, z2)) {
            this.b.j(new je5(this, z, z2));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.c.k(new ke5(this, atomicBoolean), 1000L);
        this.b.j(new le5(this, atomicBoolean, z, z2));
    }

    public void f(boolean z) {
        if (this.d == z) {
            return;
        }
        this.d = z;
        e(z, this.e);
    }

    public void g(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        if (this.d) {
            e(true, z);
        }
    }
}
