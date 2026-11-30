package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class og4$b {
    public cl0 a;
    public cl0 b;
    public cl0 c;
    public cl0 d;
    public bl0 e;
    public bl0 f;
    public bl0 g;
    public bl0 h;
    public l61 i;
    public l61 j;
    public l61 k;
    public l61 l;

    public og4$b(og4 og4Var) {
        this.a = us2.b();
        this.b = us2.b();
        this.c = us2.b();
        this.d = us2.b();
        this.e = new g0(0.0f);
        this.f = new g0(0.0f);
        this.g = new g0(0.0f);
        this.h = new g0(0.0f);
        this.i = us2.c();
        this.j = us2.c();
        this.k = us2.c();
        this.l = us2.c();
        this.a = og4Var.a;
        this.b = og4Var.b;
        this.c = og4Var.c;
        this.d = og4Var.d;
        this.e = og4Var.e;
        this.f = og4Var.f;
        this.g = og4Var.g;
        this.h = og4Var.h;
        this.i = og4Var.i;
        this.j = og4Var.j;
        this.k = og4Var.k;
        this.l = og4Var.l;
    }

    public static /* synthetic */ cl0 a(og4$b og4_b) {
        return og4_b.a;
    }

    public static /* synthetic */ l61 b(og4$b og4_b) {
        return og4_b.j;
    }

    public static /* synthetic */ l61 c(og4$b og4_b) {
        return og4_b.k;
    }

    public static /* synthetic */ l61 d(og4$b og4_b) {
        return og4_b.l;
    }

    public static /* synthetic */ cl0 e(og4$b og4_b) {
        return og4_b.b;
    }

    public static /* synthetic */ cl0 f(og4$b og4_b) {
        return og4_b.c;
    }

    public static /* synthetic */ cl0 g(og4$b og4_b) {
        return og4_b.d;
    }

    public static /* synthetic */ bl0 h(og4$b og4_b) {
        return og4_b.e;
    }

    public static /* synthetic */ bl0 i(og4$b og4_b) {
        return og4_b.f;
    }

    public static /* synthetic */ bl0 j(og4$b og4_b) {
        return og4_b.g;
    }

    public static /* synthetic */ bl0 k(og4$b og4_b) {
        return og4_b.h;
    }

    public static /* synthetic */ l61 l(og4$b og4_b) {
        return og4_b.i;
    }

    public static float n(cl0 cl0Var) {
        if (cl0Var instanceof f94) {
            return ((f94) cl0Var).a;
        }
        if (cl0Var instanceof um0) {
            return ((um0) cl0Var).a;
        }
        return -1.0f;
    }

    public og4$b A(bl0 bl0Var) {
        this.e = bl0Var;
        return this;
    }

    public og4$b B(int i, bl0 bl0Var) {
        return C(us2.a(i)).E(bl0Var);
    }

    public og4$b C(cl0 cl0Var) {
        this.b = cl0Var;
        float fN = n(cl0Var);
        if (fN != -1.0f) {
            D(fN);
        }
        return this;
    }

    public og4$b D(float f) {
        this.f = new g0(f);
        return this;
    }

    public og4$b E(bl0 bl0Var) {
        this.f = bl0Var;
        return this;
    }

    public og4 m() {
        return new og4(this, null);
    }

    public og4$b o(float f) {
        return z(f).D(f).v(f).r(f);
    }

    public og4$b p(int i, bl0 bl0Var) {
        return q(us2.a(i)).s(bl0Var);
    }

    public og4$b q(cl0 cl0Var) {
        this.d = cl0Var;
        float fN = n(cl0Var);
        if (fN != -1.0f) {
            r(fN);
        }
        return this;
    }

    public og4$b r(float f) {
        this.h = new g0(f);
        return this;
    }

    public og4$b s(bl0 bl0Var) {
        this.h = bl0Var;
        return this;
    }

    public og4$b t(int i, bl0 bl0Var) {
        return u(us2.a(i)).w(bl0Var);
    }

    public og4$b u(cl0 cl0Var) {
        this.c = cl0Var;
        float fN = n(cl0Var);
        if (fN != -1.0f) {
            v(fN);
        }
        return this;
    }

    public og4$b v(float f) {
        this.g = new g0(f);
        return this;
    }

    public og4$b w(bl0 bl0Var) {
        this.g = bl0Var;
        return this;
    }

    public og4$b x(int i, bl0 bl0Var) {
        return y(us2.a(i)).A(bl0Var);
    }

    public og4$b y(cl0 cl0Var) {
        this.a = cl0Var;
        float fN = n(cl0Var);
        if (fN != -1.0f) {
            z(fN);
        }
        return this;
    }

    public og4$b z(float f) {
        this.e = new g0(f);
        return this;
    }

    public og4$b() {
        this.a = us2.b();
        this.b = us2.b();
        this.c = us2.b();
        this.d = us2.b();
        this.e = new g0(0.0f);
        this.f = new g0(0.0f);
        this.g = new g0(0.0f);
        this.h = new g0(0.0f);
        this.i = us2.c();
        this.j = us2.c();
        this.k = us2.c();
        this.l = us2.c();
    }
}
