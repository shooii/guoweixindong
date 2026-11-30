package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j3 extends es1 {
    public final a40 c;

    public j3(a40 a40Var, of4 of4Var) {
        super(a40Var);
        this.c = a40Var;
    }

    @Override // defpackage.es1, defpackage.a40
    public a40 b() {
        return this.c;
    }

    @Override // defpackage.es1, defpackage.z30
    public yl2 f() {
        return this.c.f();
    }

    @Override // defpackage.es1, defpackage.z30
    public yl2 g(float f) {
        return !pf4.b(null, 0) ? vw1.n(new IllegalStateException("Zoom is not supported")) : this.c.g(f);
    }

    @Override // defpackage.es1, defpackage.z30
    public yl2 j(boolean z) {
        return !pf4.b(null, 6) ? vw1.n(new IllegalStateException("Torch is not supported")) : this.c.j(z);
    }

    @Override // defpackage.es1, defpackage.z30
    public yl2 m(xq1 xq1Var) {
        xq1 xq1VarA = pf4.a(null, xq1Var);
        return xq1VarA == null ? vw1.n(new IllegalStateException("FocusMetering is not supported")) : this.c.m(xq1VarA);
    }

    @Override // defpackage.es1, defpackage.z30
    public yl2 n(int i) {
        return !pf4.b(null, 7) ? vw1.n(new IllegalStateException("ExposureCompensation is not supported")) : this.c.n(i);
    }
}
