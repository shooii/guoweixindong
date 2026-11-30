package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o25$a {
    public static final String f = f85.A0(0);
    public static final String g = f85.A0(1);
    public static final String h = f85.A0(3);
    public static final String i = f85.A0(4);
    public final int a;
    public final d25 b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    public o25$a(d25 d25Var, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = d25Var.a;
        this.a = i2;
        boolean z2 = false;
        fw3.d(i2 == iArr.length && i2 == zArr.length);
        this.b = d25Var;
        if (z && i2 > 1) {
            z2 = true;
        }
        this.c = z2;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public d25 a() {
        return this.b;
    }

    public zr1 b(int i2) {
        return this.b.a(i2);
    }

    public int c() {
        return this.b.c;
    }

    public boolean d() {
        return pt.a(this.e, true);
    }

    public boolean e(boolean z) {
        for (int i2 = 0; i2 < this.d.length; i2++) {
            if (h(i2, z)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o25$a.class == obj.getClass()) {
            o25$a o25_a = (o25$a) obj;
            if (this.c == o25_a.c && this.b.equals(o25_a.b) && Arrays.equals(this.d, o25_a.d) && Arrays.equals(this.e, o25_a.e)) {
                return true;
            }
        }
        return false;
    }

    public boolean f(int i2) {
        return this.e[i2];
    }

    public boolean g(int i2) {
        return h(i2, false);
    }

    public boolean h(int i2, boolean z) {
        int i3 = this.d[i2];
        if (i3 != 4) {
            return z && i3 == 3;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31) + Arrays.hashCode(this.d)) * 31) + Arrays.hashCode(this.e);
    }
}
