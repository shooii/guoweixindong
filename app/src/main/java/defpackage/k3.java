package defpackage;

import androidx.lifecycle.l;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k3 extends fs1 {
    public final w40 b;
    public boolean c;
    public boolean d;
    public final u30 e;
    public l f;

    public k3(w40 w40Var, u30 u30Var) {
        super(w40Var);
        this.c = false;
        this.d = false;
        this.f = null;
        this.b = w40Var;
        this.e = u30Var;
        u30Var.d0(null);
        B(u30Var.O());
        A(u30Var.Z());
    }

    public static float y(float f, float f2, float f3) {
        if (f3 == f2) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        if (f == f3) {
            return 1.0f;
        }
        if (f == f2) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        float f4 = 1.0f / f2;
        return ((1.0f / f) - f4) / ((1.0f / f3) - f4);
    }

    public void A(boolean z) {
        this.d = z;
    }

    public void B(boolean z) {
        this.c = z;
    }

    public u30 a() {
        return this.e;
    }

    @Override // defpackage.fs1, defpackage.w40
    public w40 b() {
        return this.b;
    }

    @Override // defpackage.fs1, defpackage.v40
    public boolean m() {
        if (pf4.b(null, 5)) {
            return this.b.m();
        }
        return false;
    }

    @Override // defpackage.fs1, defpackage.v40
    public fd1 s() {
        return !pf4.b(null, 7) ? new k3$a(this) : this.b.s();
    }

    @Override // defpackage.fs1, defpackage.v40
    public l v() {
        return !pf4.b(null, 0) ? new f33(q82.e(1.0f, 1.0f, 1.0f, BitmapDescriptorFactory.HUE_RED)) : this.b.v();
    }

    @Override // defpackage.fs1, defpackage.v40
    public boolean w(xq1 xq1Var) {
        xq1 xq1VarA = pf4.a(null, xq1Var);
        if (xq1VarA == null) {
            return false;
        }
        return this.b.w(xq1VarA);
    }

    public of4 z() {
        return null;
    }
}
