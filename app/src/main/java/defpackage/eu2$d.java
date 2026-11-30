package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class eu2$d {
    public static final eu2$d i = new eu2$d$a().g();
    public static final String j = f85.A0(0);
    public static final String k = f85.A0(1);
    public static final String l = f85.A0(2);
    public static final String m = f85.A0(3);
    public static final String n = f85.A0(4);
    public static final String o = f85.A0(5);
    public static final String p = f85.A0(6);
    public static final String q = f85.A0(7);
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public eu2$d(eu2$d$a eu2_d_a) {
        this.a = f85.r1(eu2$d$a.a(eu2_d_a));
        this.c = f85.r1(eu2$d$a.b(eu2_d_a));
        this.b = eu2$d$a.a(eu2_d_a);
        this.d = eu2$d$a.b(eu2_d_a);
        this.e = eu2$d$a.c(eu2_d_a);
        this.f = eu2$d$a.d(eu2_d_a);
        this.g = eu2$d$a.e(eu2_d_a);
        this.h = eu2$d$a.f(eu2_d_a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu2$d)) {
            return false;
        }
        eu2$d eu2_d = (eu2$d) obj;
        return this.b == eu2_d.b && this.d == eu2_d.d && this.e == eu2_d.e && this.f == eu2_d.f && this.g == eu2_d.g && this.h == eu2_d.h;
    }

    public int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((((i2 + ((int) ((j3 >>> 32) ^ j3))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }

    public /* synthetic */ eu2$d(eu2$d$a eu2_d_a, eu2$a eu2_a) {
        this(eu2_d_a);
    }
}
