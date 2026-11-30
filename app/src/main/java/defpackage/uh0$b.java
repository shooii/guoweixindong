package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uh0$b {
    public float a;
    public fp3 b;
    public fp3 c;

    public uh0$b() {
        Float fValueOf = Float.valueOf(1.0f);
        this.a = 1.0f;
        Float fValueOf2 = Float.valueOf(BitmapDescriptorFactory.HUE_RED);
        this.b = fp3.a(fValueOf2, fValueOf2);
        this.c = fp3.a(fValueOf, fValueOf);
    }

    public uh0 a() {
        return new uh0(this.a, this.b, this.c, null);
    }

    public uh0$b b(float f) {
        this.a = f;
        return this;
    }

    public uh0$b c(float f, float f2) {
        this.b = fp3.a(Float.valueOf(f), Float.valueOf(f2));
        return this;
    }

    public uh0$b d(float f, float f2) {
        this.c = fp3.a(Float.valueOf(f), Float.valueOf(f2));
        return this;
    }
}
