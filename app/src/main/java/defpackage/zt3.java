package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zt3 {
    public static final zt3 d = new zt3(1.0f);
    public static final String e = f85.A0(0);
    public static final String f = f85.A0(1);
    public final float a;
    public final float b;
    public final int c;

    public zt3(float f2, float f3) {
        fw3.d(f2 > BitmapDescriptorFactory.HUE_RED);
        fw3.d(f3 > BitmapDescriptorFactory.HUE_RED);
        this.a = f2;
        this.b = f3;
        this.c = Math.round(f2 * 1000.0f);
    }

    public long a(long j) {
        return j * ((long) this.c);
    }

    public zt3 b(float f2) {
        return new zt3(f2, this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zt3.class == obj.getClass()) {
            zt3 zt3Var = (zt3) obj;
            if (this.a == zt3Var.a && this.b == zt3Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.a)) * 31) + Float.floatToRawIntBits(this.b);
    }

    public String toString() {
        return f85.F("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.a), Float.valueOf(this.b));
    }

    public zt3(float f2) {
        this(f2, 1.0f);
    }
}
