package defpackage;

import android.text.Layout$Alignment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o45 {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout$Alignment o;
    public Layout$Alignment p;
    public kx4 r;
    public String t;
    public String u;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public o45 A(String str) {
        this.a = str;
        return this;
    }

    public o45 B(float f) {
        this.k = f;
        return this;
    }

    public o45 C(int i) {
        this.j = i;
        return this;
    }

    public o45 D(String str) {
        this.l = str;
        return this;
    }

    public o45 E(boolean z) {
        this.i = z ? 1 : 0;
        return this;
    }

    public o45 F(boolean z) {
        this.f = z ? 1 : 0;
        return this;
    }

    public o45 G(Layout$Alignment layout$Alignment) {
        this.p = layout$Alignment;
        return this;
    }

    public o45 H(String str) {
        this.t = str;
        return this;
    }

    public o45 I(int i) {
        this.n = i;
        return this;
    }

    public o45 J(int i) {
        this.m = i;
        return this;
    }

    public o45 K(float f) {
        this.s = f;
        return this;
    }

    public o45 L(Layout$Alignment layout$Alignment) {
        this.o = layout$Alignment;
        return this;
    }

    public o45 M(boolean z) {
        this.q = z ? 1 : 0;
        return this;
    }

    public o45 N(kx4 kx4Var) {
        this.r = kx4Var;
        return this;
    }

    public o45 O(boolean z) {
        this.g = z ? 1 : 0;
        return this;
    }

    public o45 a(o45 o45Var) {
        return t(o45Var, true);
    }

    public int b() {
        if (this.e) {
            return this.d;
        }
        uk5.a("Background color has not been defined.");
        return 0;
    }

    public String c() {
        return this.u;
    }

    public int d() {
        if (this.c) {
            return this.b;
        }
        uk5.a("Font color has not been defined.");
        return 0;
    }

    public String e() {
        return this.a;
    }

    public float f() {
        return this.k;
    }

    public int g() {
        return this.j;
    }

    public String h() {
        return this.l;
    }

    public Layout$Alignment i() {
        return this.p;
    }

    public String j() {
        return this.t;
    }

    public int k() {
        return this.n;
    }

    public int l() {
        return this.m;
    }

    public float m() {
        return this.s;
    }

    public int n() {
        int i = this.h;
        if (i == -1 && this.i == -1) {
            return -1;
        }
        return (i == 1 ? 1 : 0) | (this.i == 1 ? 2 : 0);
    }

    public Layout$Alignment o() {
        return this.o;
    }

    public boolean p() {
        return this.q == 1;
    }

    public kx4 q() {
        return this.r;
    }

    public boolean r() {
        return this.e;
    }

    public boolean s() {
        return this.c;
    }

    public final o45 t(o45 o45Var, boolean z) {
        int i;
        Layout$Alignment layout$Alignment;
        Layout$Alignment layout$Alignment2;
        String str;
        if (o45Var != null) {
            if (!this.c && o45Var.c) {
                z(o45Var.b);
            }
            if (this.h == -1) {
                this.h = o45Var.h;
            }
            if (this.i == -1) {
                this.i = o45Var.i;
            }
            if (this.a == null && (str = o45Var.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = o45Var.f;
            }
            if (this.g == -1) {
                this.g = o45Var.g;
            }
            if (this.n == -1) {
                this.n = o45Var.n;
            }
            if (this.o == null && (layout$Alignment2 = o45Var.o) != null) {
                this.o = layout$Alignment2;
            }
            if (this.p == null && (layout$Alignment = o45Var.p) != null) {
                this.p = layout$Alignment;
            }
            if (this.q == -1) {
                this.q = o45Var.q;
            }
            if (this.j == -1) {
                this.j = o45Var.j;
                this.k = o45Var.k;
            }
            if (this.r == null) {
                this.r = o45Var.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = o45Var.s;
            }
            if (this.t == null) {
                this.t = o45Var.t;
            }
            if (this.u == null) {
                this.u = o45Var.u;
            }
            if (z && !this.e && o45Var.e) {
                w(o45Var.d);
            }
            if (z && this.m == -1 && (i = o45Var.m) != -1) {
                this.m = i;
            }
        }
        return this;
    }

    public boolean u() {
        return this.f == 1;
    }

    public boolean v() {
        return this.g == 1;
    }

    public o45 w(int i) {
        this.d = i;
        this.e = true;
        return this;
    }

    public o45 x(boolean z) {
        this.h = z ? 1 : 0;
        return this;
    }

    public o45 y(String str) {
        this.u = str;
        return this;
    }

    public o45 z(int i) {
        this.b = i;
        this.c = true;
        return this;
    }
}
