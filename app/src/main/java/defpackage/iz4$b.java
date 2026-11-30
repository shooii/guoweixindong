package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class iz4$b {
    public static final String h = f85.A0(0);
    public static final String i = f85.A0(1);
    public static final String j = f85.A0(2);
    public static final String k = f85.A0(3);
    public static final String l = f85.A0(4);
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;
    public i3 g = i3.g;

    public int a(int i2) {
        return this.g.a(i2).b;
    }

    public long b(int i2, int i3) {
        i3$a i3_aA = this.g.a(i2);
        if (i3_aA.b != -1) {
            return i3_aA.g[i3];
        }
        return -9223372036854775807L;
    }

    public int c() {
        return this.g.b;
    }

    public int d(long j2) {
        return this.g.b(j2, this.d);
    }

    public int e(long j2) {
        return this.g.c(j2, this.d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && iz4$b.class.equals(obj.getClass())) {
            iz4$b iz4_b = (iz4$b) obj;
            if (Objects.equals(this.a, iz4_b.a) && Objects.equals(this.b, iz4_b.b) && this.c == iz4_b.c && this.d == iz4_b.d && this.e == iz4_b.e && this.f == iz4_b.f && Objects.equals(this.g, iz4_b.g)) {
                return true;
            }
        }
        return false;
    }

    public long f(int i2) {
        return this.g.a(i2).a;
    }

    public long g() {
        return this.g.c;
    }

    public int h(int i2, int i3) {
        i3$a i3_aA = this.g.a(i2);
        if (i3_aA.b != -1) {
            return i3_aA.f[i3];
        }
        return 0;
    }

    public int hashCode() {
        Object obj = this.a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j2 = this.d;
        int i2 = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        return ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + this.g.hashCode();
    }

    public long i(int i2) {
        return this.g.a(i2).j;
    }

    public long j() {
        return f85.r1(this.d);
    }

    public long k() {
        return this.d;
    }

    public int l(int i2) {
        return this.g.a(i2).d();
    }

    public int m(int i2, int i3) {
        return this.g.a(i2).e(i3);
    }

    public long n() {
        return f85.r1(this.e);
    }

    public long o() {
        return this.e;
    }

    public int p() {
        return this.g.e;
    }

    public boolean q(int i2) {
        return !this.g.a(i2).f();
    }

    public boolean r(int i2) {
        return i2 == c() - 1 && this.g.d(i2);
    }

    public boolean s(int i2) {
        return this.g.a(i2).k;
    }

    public iz4$b t(Object obj, Object obj2, int i2, long j2, long j3) {
        return u(obj, obj2, i2, j2, j3, i3.g, false);
    }

    public iz4$b u(Object obj, Object obj2, int i2, long j2, long j3, i3 i3Var, boolean z) {
        this.a = obj;
        this.b = obj2;
        this.c = i2;
        this.d = j2;
        this.e = j3;
        this.g = i3Var;
        this.f = z;
        return this;
    }
}
