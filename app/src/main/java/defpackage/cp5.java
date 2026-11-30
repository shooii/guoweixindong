package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class cp5 {
    public int l;
    public boolean n;
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public long e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public int i = 0;
    public int j = 0;
    public int k = -113;
    public short m = 0;
    public int o = 32767;
    public int p = Integer.MAX_VALUE;
    public int q = Integer.MAX_VALUE;
    public boolean r = true;
    public int s = 99;
    public long t = 0;

    public cp5(int i, boolean z) {
        this.l = i;
        this.n = z;
    }

    public final long a() {
        return this.l == 5 ? this.e : this.d;
    }

    public final String b() {
        int i = this.l;
        if (i != 1) {
            if (i == 2) {
                return f();
            }
            if (i != 3 && i != 4 && i != 5) {
                return null;
            }
        }
        return e();
    }

    public final String c() {
        String strB = b();
        if (strB == null || strB.length() <= 0) {
            return "";
        }
        return (this.r ? 1 : 0) + "#" + strB;
    }

    public final /* synthetic */ Object clone() {
        return d();
    }

    public final cp5 d() {
        cp5 cp5Var = new cp5(this.l, this.n);
        cp5Var.a = this.a;
        cp5Var.b = this.b;
        cp5Var.c = this.c;
        cp5Var.d = this.d;
        cp5Var.e = this.e;
        cp5Var.f = this.f;
        cp5Var.g = this.g;
        cp5Var.h = this.h;
        cp5Var.i = this.i;
        cp5Var.j = this.j;
        cp5Var.k = this.k;
        cp5Var.m = this.m;
        cp5Var.o = this.o;
        cp5Var.p = this.p;
        cp5Var.q = this.q;
        cp5Var.r = this.r;
        cp5Var.s = this.s;
        cp5Var.t = this.t;
        return cp5Var;
    }

    public final String e() {
        return this.l + "#" + this.a + "#" + this.b + "#0#" + a();
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof cp5)) {
            cp5 cp5Var = (cp5) obj;
            int i = cp5Var.l;
            if (i != 1) {
                if (i == 2) {
                    return this.l == 2 && cp5Var.j == this.j && cp5Var.i == this.i && cp5Var.h == this.h;
                }
                if (i == 3) {
                    return this.l == 3 && cp5Var.c == this.c && cp5Var.d == this.d && cp5Var.b == this.b;
                }
                if (i != 4) {
                    return i == 5 && this.l == 5 && cp5Var.c == this.c && cp5Var.e == this.e && cp5Var.q == this.q;
                }
                return this.l == 4 && cp5Var.c == this.c && cp5Var.d == this.d && cp5Var.b == this.b;
            }
            if (this.l == 1 && cp5Var.c == this.c && cp5Var.d == this.d && cp5Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final String f() {
        return this.l + "#" + this.h + "#" + this.i + "#" + this.j;
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2 = String.valueOf(this.l).hashCode();
        if (this.l == 2) {
            iHashCode = String.valueOf(this.j).hashCode() + String.valueOf(this.i).hashCode();
            i = this.h;
        } else {
            iHashCode = String.valueOf(this.c).hashCode() + String.valueOf(this.d).hashCode();
            i = this.b;
        }
        return iHashCode2 + iHashCode + String.valueOf(i).hashCode();
    }
}
