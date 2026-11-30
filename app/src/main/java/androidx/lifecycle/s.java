package androidx.lifecycle;

import defpackage.tb4;
import defpackage.uk2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class s implements i, AutoCloseable {
    public final String a;
    public final q b;
    public boolean c;

    public s(String str, q qVar) {
        str.getClass();
        qVar.getClass();
        this.a = str;
        this.b = qVar;
    }

    public final void a(tb4 tb4Var, g gVar) {
        tb4Var.getClass();
        gVar.getClass();
        if (this.c) {
            uk5.a("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        gVar.a(this);
        tb4Var.c(this.a, this.b.a());
    }

    public final q b() {
        return this.b;
    }

    @Override // androidx.lifecycle.i
    public void e(uk2 uk2Var, g$a g_a) {
        uk2Var.getClass();
        g_a.getClass();
        if (g_a == g$a.ON_DESTROY) {
            this.c = false;
            uk2Var.getLifecycle().c(this);
        }
    }

    public final boolean i() {
        return this.c;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }
}
