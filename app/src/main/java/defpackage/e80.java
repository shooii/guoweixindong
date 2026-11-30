package defpackage;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.b$a;
import androidx.camera.core.c;
import androidx.camera.core.d;
import androidx.camera.core.e;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e80 {
    public e b;
    public e c;
    public e d;
    public gy3$a e;
    public e80$c f;
    public hy3 a = null;
    public w43 g = null;

    public static /* synthetic */ void a(e80 e80Var, n72 n72Var) {
        e80Var.getClass();
        try {
            c cVarB = n72Var.b();
            if (cVarB != null) {
                e80Var.k(cVarB);
                return;
            }
            hy3 hy3Var = e80Var.a;
            if (hy3Var != null) {
                e80Var.p(sv4$a.c(hy3Var.e(), new m62(2, "Failed to acquire latest image", null)));
            }
        } catch (IllegalStateException e) {
            hy3 hy3Var2 = e80Var.a;
            if (hy3Var2 != null) {
                e80Var.p(sv4$a.c(hy3Var2.e(), new m62(2, "Failed to acquire latest image", e)));
            }
        }
    }

    public static /* synthetic */ void b(e80 e80Var, hy3 hy3Var) {
        e80Var.l(hy3Var);
        e80Var.g.h(hy3Var);
    }

    public static /* synthetic */ void c(e eVar) {
        eVar.j();
    }

    public static /* synthetic */ void d(e eVar) {
        if (eVar != null) {
            eVar.j();
        }
    }

    public static /* synthetic */ void e(e80 e80Var, n72 n72Var) {
        e80Var.getClass();
        try {
            c cVarB = n72Var.b();
            if (cVarB != null) {
                e80Var.m(cVarB);
            }
        } catch (IllegalStateException e) {
            wn2.d("CaptureNode", "Failed to acquire latest image of postview", e);
        }
    }

    public static /* synthetic */ void f(e eVar) {
        if (eVar != null) {
            eVar.j();
        }
    }

    public static /* synthetic */ w43 g(e80 e80Var) {
        return e80Var.g;
    }

    public static n72 h(o72 o72Var, int i, int i2, int i3) {
        return o72Var != null ? o72Var.a(i, i2, i3, 4, 0L) : p72.a(i, i2, i3, 4);
    }

    public int i() {
        wy4.b();
        hw3.j(this.b != null, "The ImageReader is not initialized.");
        return this.b.i();
    }

    public final void j(c cVar) {
        hy3 hy3Var;
        hy3 hy3Var2;
        wy4.b();
        gy3$a gy3_a = this.e;
        Objects.requireNonNull(gy3_a);
        gy3_a.a().accept(gy3$b.c(this.a, cVar));
        hy3 hy3Var3 = this.a;
        e80$c e80_c = this.f;
        boolean z = e80_c != null && e80_c.e().size() > 1;
        if (z && (hy3Var2 = this.a) != null) {
            hy3Var2.k().u(cVar.getFormat(), true);
        }
        if (!z || ((hy3Var = this.a) != null && hy3Var.k().s())) {
            this.a = null;
        }
        hy3Var3.s();
    }

    public void k(c cVar) {
        wy4.b();
        if (this.a == null) {
            wn2.l("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + cVar);
            cVar.close();
            return;
        }
        if (((Integer) cVar.L().c().d(this.a.j())) != null) {
            j(cVar);
        } else {
            wn2.l("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            cVar.close();
        }
    }

    public void l(hy3 hy3Var) {
        wy4.b();
        hw3.j(hy3Var.i().size() == 1, "only one capture stage is supported.");
        hw3.j(i() > 0, "Too many acquire images. Close image to be able to process next.");
        this.a = hy3Var;
        vw1.j(hy3Var.a(), new e80$b(this, hy3Var), b70.a());
    }

    public final void m(c cVar) {
        if (this.a == null) {
            wn2.l("CaptureNode", "Postview image is closed due to request completed or aborted");
            cVar.close();
        } else {
            gy3$a gy3_a = this.e;
            Objects.requireNonNull(gy3_a);
            gy3_a.d().accept(gy3$b.c(this.a, cVar));
        }
    }

    public void n() {
        wy4.b();
        e80$c e80_c = this.f;
        Objects.requireNonNull(e80_c);
        e eVar = this.b;
        Objects.requireNonNull(eVar);
        o(e80_c, eVar, this.c, this.d);
    }

    public final void o(e80$c e80_c, e eVar, e eVar2, e eVar3) {
        e80_c.l().d();
        e80_c.l().k().a(new z70(eVar), b70.c());
        if (e80_c.g() != null) {
            e80_c.g().d();
            e80_c.g().k().a(new a80(eVar3), b70.c());
        }
        if (e80_c.e().size() <= 1 || e80_c.j() == null) {
            return;
        }
        e80_c.j().d();
        e80_c.j().k().a(new b80(eVar2), b70.c());
    }

    public void p(sv4$a sv4_a) {
        wy4.b();
        hy3 hy3Var = this.a;
        if (hy3Var == null || hy3Var.e() != sv4_a.b()) {
            return;
        }
        this.a.n(sv4_a.a());
    }

    public final void q(n72 n72Var) {
        n72Var.f(new c80(this), b70.c());
    }

    public void r(b$a b_a) {
        wy4.b();
        hw3.j(this.b != null, "The ImageReader is not initialized.");
        this.b.k(b_a);
    }

    public gy3$a s(e80$c e80_c) {
        yj0 w70Var;
        n72 n72Var;
        d dVar;
        n72 n72Var2;
        hw3.j(this.f == null && this.b == null, "CaptureNode does not support recreation yet.");
        this.f = e80_c;
        Size sizeK = e80_c.k();
        int iD = e80_c.d();
        boolean zM = e80_c.m();
        u20 e80_a = new e80$a(this);
        boolean z = e80_c.e().size() > 1;
        u20 u20VarB = null;
        if (zM) {
            e80_c.c();
            w43 w43Var = new w43(h(null, sizeK.getWidth(), sizeK.getHeight(), iD));
            this.g = w43Var;
            w70Var = new w70(this);
            n72Var = w43Var;
            dVar = null;
        } else {
            e80_c.c();
            if (z) {
                d dVar2 = new d(sizeK.getWidth(), sizeK.getHeight(), 256, 4);
                u20 u20VarB2 = v20.b(e80_a, dVar2.m());
                dVar = new d(sizeK.getWidth(), sizeK.getHeight(), 32, 4);
                u20[] u20VarArr = {e80_a, dVar.m()};
                e80_a = u20VarB2;
                u20VarB = v20.b(u20VarArr);
                n72Var2 = dVar2;
            } else {
                d dVar3 = new d(sizeK.getWidth(), sizeK.getHeight(), iD, 4);
                e80_a = v20.b(e80_a, dVar3.m());
                n72Var2 = dVar3;
                dVar = null;
            }
            w70Var = new v70(this);
            n72Var = n72Var2;
        }
        e80_c.o(e80_a);
        if (z && u20VarB != null) {
            e80_c.q(u20VarB);
        }
        Surface surface = n72Var.getSurface();
        Objects.requireNonNull(surface);
        e80_c.s(surface);
        this.b = new e(n72Var);
        q(n72Var);
        e80_c.f();
        if (z && dVar != null) {
            e80_c.r(dVar.getSurface());
            this.c = new e(dVar);
            q(dVar);
        }
        e80_c.h().a(w70Var);
        e80_c.b().a(new y70(this));
        gy3$a gy3_aE = gy3$a.e(e80_c.d(), e80_c.e());
        this.e = gy3_aE;
        return gy3_aE;
    }
}
