package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sm {
    public final mz1 a;
    public final mz1 b;
    public final sm$a c;
    public Object d;
    public Object e;
    public int f;

    public sm(Object obj, Looper looper, Looper looper2, jc0 jc0Var, sm$a sm_a) {
        this.a = jc0Var.c(looper, null);
        this.b = jc0Var.c(looper2, null);
        this.d = obj;
        this.e = obj;
        this.c = sm_a;
    }

    public static /* synthetic */ void a(sm smVar, uv1 uv1Var) {
        Object objApply = uv1Var.apply(smVar.e);
        smVar.e = objApply;
        smVar.f(new rm(smVar, objApply));
    }

    public static /* synthetic */ void b(sm smVar, Object obj) {
        if (smVar.f == 0) {
            smVar.i(obj);
        }
    }

    public static /* synthetic */ void c(sm smVar, Object obj) {
        int i = smVar.f - 1;
        smVar.f = i;
        if (i == 0) {
            smVar.i(obj);
        }
    }

    public Object d() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == this.b.g()) {
            return this.d;
        }
        fw3.s(looperMyLooper == this.a.g());
        return this.e;
    }

    public void e(Runnable runnable) {
        if (this.a.g().getThread().isAlive()) {
            this.a.j(runnable);
        }
    }

    public final void f(Runnable runnable) {
        if (this.b.g().getThread().isAlive()) {
            this.b.j(runnable);
        }
    }

    public void g(Object obj) {
        this.e = obj;
        f(new pm(this, obj));
    }

    public void h(uv1 uv1Var, uv1 uv1Var2) {
        fw3.s(Looper.myLooper() == this.b.g());
        this.f++;
        e(new qm(this, uv1Var2));
        i(uv1Var.apply(this.d));
    }

    public final void i(Object obj) {
        Object obj2 = this.d;
        this.d = obj;
        if (obj2.equals(obj)) {
            return;
        }
        this.c.a(obj2, obj);
    }
}
