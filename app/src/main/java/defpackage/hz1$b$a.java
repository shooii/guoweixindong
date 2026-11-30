package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hz1$b$a {
    public boolean a;
    public boolean b;
    public o33$m c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;

    public hz1$b$a() {
    }

    public static /* synthetic */ boolean a(hz1$b$a hz1_b_a, hz1$b$a hz1_b_a2) {
        return hz1_b_a.c(hz1_b_a2);
    }

    public void b() {
        this.b = false;
        this.a = false;
    }

    public final boolean c(hz1$b$a hz1_b_a) {
        int i;
        int i2;
        int i3;
        boolean z;
        if (!this.a) {
            return false;
        }
        if (!hz1_b_a.a) {
            return true;
        }
        o33$m o33_m = (o33$m) fw3.n(this.c);
        o33$m o33_m2 = (o33$m) fw3.n(hz1_b_a.c);
        return (this.f == hz1_b_a.f && this.g == hz1_b_a.g && this.h == hz1_b_a.h && (!this.i || !hz1_b_a.i || this.j == hz1_b_a.j) && (((i = this.d) == (i2 = hz1_b_a.d) || (i != 0 && i2 != 0)) && (((i3 = o33_m.n) != 0 || o33_m2.n != 0 || (this.m == hz1_b_a.m && this.n == hz1_b_a.n)) && ((i3 != 1 || o33_m2.n != 1 || (this.o == hz1_b_a.o && this.p == hz1_b_a.p)) && (z = this.k) == hz1_b_a.k && (!z || this.l == hz1_b_a.l))))) ? false : true;
    }

    public boolean d() {
        if (!this.b) {
            return false;
        }
        int i = this.e;
        return i == 7 || i == 2;
    }

    public void e(o33$m o33_m, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
        this.c = o33_m;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = i5;
        this.m = i6;
        this.n = i7;
        this.o = i8;
        this.p = i9;
        this.a = true;
        this.b = true;
    }

    public void f(int i) {
        this.e = i;
        this.b = true;
    }

    public /* synthetic */ hz1$b$a(hz1$a hz1_a) {
        this();
    }
}
