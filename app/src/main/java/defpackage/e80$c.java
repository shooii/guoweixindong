package defpackage;

import android.util.Size;
import android.view.Surface;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class e80$c {
    public u20 b;
    public zw0 c;
    public zw0 d;
    public u20 a = new e80$c$a(this);
    public zw0 e = null;

    public static e80$c n(Size size, int i, List list, boolean z, o72 o72Var, zv3 zv3Var) {
        return new dj(size, i, list, z, o72Var, zv3Var, new c61(), new c61());
    }

    public u20 a() {
        return this.a;
    }

    public abstract c61 b();

    public abstract o72 c();

    public abstract int d();

    public abstract List e();

    public abstract zv3 f();

    public zw0 g() {
        return this.e;
    }

    public abstract c61 h();

    public u20 i() {
        return this.b;
    }

    public zw0 j() {
        return this.d;
    }

    public abstract Size k();

    public zw0 l() {
        zw0 zw0Var = this.c;
        Objects.requireNonNull(zw0Var);
        return zw0Var;
    }

    public abstract boolean m();

    public void o(u20 u20Var) {
        this.a = u20Var;
    }

    public void p(Surface surface, Size size, int i) {
        this.e = new d82(surface, size, i);
    }

    public void q(u20 u20Var) {
        this.b = u20Var;
    }

    public void r(Surface surface) {
        hw3.j(this.d == null, "The secondary surface is already set.");
        this.d = new d82(surface, k(), d());
    }

    public void s(Surface surface) {
        hw3.j(this.c == null, "The surface is already set.");
        this.c = new d82(surface, k(), d());
    }
}
