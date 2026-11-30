package defpackage;

import android.graphics.PointF;
import android.util.Rational;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class my2 {
    public Rational a;

    public my2(Rational rational) {
        this.a = rational;
    }

    public static float d() {
        return 0.15f;
    }

    public abstract PointF a(float f, float f2);

    public final ly2 b(float f, float f2) {
        return c(f, f2, d());
    }

    public final ly2 c(float f, float f2, float f3) {
        PointF pointFA = a(f, f2);
        return new ly2(pointFA.x, pointFA.y, f3, this.a);
    }

    public void e(Rational rational) {
        this.a = rational;
    }

    public my2() {
        this(null);
    }
}
