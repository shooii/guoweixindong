package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class at4$a extends zw0 {
    public final yl2 o;
    public iy$a p;
    public zw0 q;
    public ft4 r;

    public at4$a(Size size, int i) {
        super(size, i);
        this.o = iy.a(new ys4(this));
    }

    public static /* synthetic */ void q(at4$a at4_a) {
        ft4 ft4Var = at4_a.r;
        if (ft4Var != null) {
            ft4Var.k();
        }
        if (at4_a.q == null) {
            at4_a.p.d();
        }
        at4_a.q = null;
    }

    public static /* synthetic */ Object r(at4$a at4_a, iy$a iy_a) {
        at4_a.p = iy_a;
        return "SettableFuture hashCode: " + at4_a.hashCode();
    }

    @Override // defpackage.zw0
    public void d() {
        super.d();
        wy4.e(new xs4(this));
    }

    @Override // defpackage.zw0
    public yl2 o() {
        return this.o;
    }

    public boolean s() {
        wy4.b();
        return this.q == null && !m();
    }

    public void t(ft4 ft4Var) {
        hw3.j(this.r == null, "Consumer can only be linked once.");
        this.r = ft4Var;
    }

    public boolean u(zw0 zw0Var, Runnable runnable) {
        wy4.b();
        hw3.g(zw0Var);
        zw0 zw0Var2 = this.q;
        if (zw0Var2 == zw0Var) {
            return false;
        }
        hw3.j(zw0Var2 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
        hw3.b(h().equals(zw0Var.h()), String.format("The provider's size(%s) must match the parent(%s)", h(), zw0Var.h()));
        hw3.b(i() == zw0Var.i(), String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(i()), Integer.valueOf(zw0Var.i())));
        hw3.j(!m(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
        this.q = zw0Var;
        vw1.t(zw0Var.j(), this.p);
        zw0Var.l();
        k().a(new zs4(zw0Var), b70.a());
        zw0Var.f().a(runnable, b70.c());
        return true;
    }
}
