package androidx.lifecycle;

import defpackage.aj3;
import defpackage.uk2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$c extends l$d implements i {
    public final uk2 e;
    public final /* synthetic */ l f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l$c(l lVar, uk2 uk2Var, aj3 aj3Var) {
        super(lVar, aj3Var);
        this.f = lVar;
        this.e = uk2Var;
    }

    @Override // androidx.lifecycle.l$d
    public void b() {
        this.e.getLifecycle().c(this);
    }

    @Override // androidx.lifecycle.l$d
    public boolean c(uk2 uk2Var) {
        return this.e == uk2Var;
    }

    @Override // androidx.lifecycle.l$d
    public boolean d() {
        return this.e.getLifecycle().b().isAtLeast(g$b.STARTED);
    }

    @Override // androidx.lifecycle.i
    public void e(uk2 uk2Var, g$a g_a) {
        g$b g_bB = this.e.getLifecycle().b();
        if (g_bB == g$b.DESTROYED) {
            this.f.m(this.a);
            return;
        }
        g$b g_b = null;
        while (g_b != g_bB) {
            a(d());
            g_b = g_bB;
            g_bB = this.e.getLifecycle().b();
        }
    }
}
