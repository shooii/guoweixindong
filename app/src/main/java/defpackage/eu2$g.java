package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eu2$g {
    public static final eu2$g f = new eu2$g$a().f();
    public static final String g = f85.A0(0);
    public static final String h = f85.A0(1);
    public static final String i = f85.A0(2);
    public static final String j = f85.A0(3);
    public static final String k = f85.A0(4);
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;

    public eu2$g(eu2$g$a eu2_g_a) {
        this(eu2$g$a.a(eu2_g_a), eu2$g$a.b(eu2_g_a), eu2$g$a.c(eu2_g_a), eu2$g$a.d(eu2_g_a), eu2$g$a.e(eu2_g_a));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu2$g)) {
            return false;
        }
        eu2$g eu2_g = (eu2$g) obj;
        return this.a == eu2_g.a && this.b == eu2_g.b && this.c == eu2_g.c && this.d == eu2_g.d && this.e == eu2_g.e;
    }

    public int hashCode() {
        long j2 = this.a;
        long j3 = this.b;
        int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.c;
        int i3 = (i2 + ((int) ((j4 >>> 32) ^ j4))) * 31;
        float f2 = this.d;
        int iFloatToIntBits = (i3 + (f2 != BitmapDescriptorFactory.HUE_RED ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.e;
        return iFloatToIntBits + (f3 != BitmapDescriptorFactory.HUE_RED ? Float.floatToIntBits(f3) : 0);
    }

    public /* synthetic */ eu2$g(eu2$g$a eu2_g_a, eu2$a eu2_a) {
        this(eu2_g_a);
    }

    public eu2$g(long j2, long j3, long j4, float f2, float f3) {
        this.a = j2;
        this.b = j3;
        this.c = j4;
        this.d = f2;
        this.e = f3;
    }
}
