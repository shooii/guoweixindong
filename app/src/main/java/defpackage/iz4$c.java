package defpackage;

import android.net.Uri;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class iz4$c {
    public Object b;
    public Object d;
    public long e;
    public long f;
    public long g;
    public boolean h;
    public boolean i;
    public eu2$g j;
    public boolean k;
    public long l;
    public long m;
    public int n;
    public int o;
    public long p;
    public static final Object q = new Object();
    public static final Object r = new Object();
    public static final eu2 s = new eu2$c().b("androidx.media3.common.Timeline").c(Uri.EMPTY).a();
    public static final String t = f85.A0(1);
    public static final String u = f85.A0(2);
    public static final String v = f85.A0(3);
    public static final String w = f85.A0(4);
    public static final String x = f85.A0(5);
    public static final String y = f85.A0(6);
    public static final String z = f85.A0(7);
    public static final String A = f85.A0(8);
    public static final String B = f85.A0(9);
    public static final String C = f85.A0(10);
    public static final String D = f85.A0(11);
    public static final String E = f85.A0(12);
    public static final String F = f85.A0(13);
    public Object a = q;
    public eu2 c = s;

    public long a() {
        return f85.e0(this.g);
    }

    public long b() {
        return f85.r1(this.l);
    }

    public long c() {
        return this.l;
    }

    public long d() {
        return f85.r1(this.m);
    }

    public boolean e() {
        return this.j != null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && iz4$c.class.equals(obj.getClass())) {
            iz4$c iz4_c = (iz4$c) obj;
            if (Objects.equals(this.a, iz4_c.a) && Objects.equals(this.c, iz4_c.c) && Objects.equals(this.d, iz4_c.d) && Objects.equals(this.j, iz4_c.j) && this.e == iz4_c.e && this.f == iz4_c.f && this.g == iz4_c.g && this.h == iz4_c.h && this.i == iz4_c.i && this.k == iz4_c.k && this.l == iz4_c.l && this.m == iz4_c.m && this.n == iz4_c.n && this.o == iz4_c.o && this.p == iz4_c.p) {
                return true;
            }
        }
        return false;
    }

    public iz4$c f(Object obj, eu2 eu2Var, Object obj2, long j, long j2, long j3, boolean z2, boolean z3, eu2$g eu2_g, long j4, long j5, int i, int i2, long j6) {
        eu2$h eu2_h;
        this.a = obj;
        this.c = eu2Var != null ? eu2Var : s;
        this.b = (eu2Var == null || (eu2_h = eu2Var.b) == null) ? null : eu2_h.h;
        this.d = obj2;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = z2;
        this.i = z3;
        this.j = eu2_g;
        this.l = j4;
        this.m = j5;
        this.n = i;
        this.o = i2;
        this.p = j6;
        this.k = false;
        return this;
    }

    public int hashCode() {
        int iHashCode = (((217 + this.a.hashCode()) * 31) + this.c.hashCode()) * 31;
        Object obj = this.d;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        eu2$g eu2_g = this.j;
        int iHashCode3 = (iHashCode2 + (eu2_g != null ? eu2_g.hashCode() : 0)) * 31;
        long j = this.e;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.g;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31;
        long j4 = this.l;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.m;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.n) * 31) + this.o) * 31;
        long j6 = this.p;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
