package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class zw3 {
    public static final Rational a = new Rational(16, 9);

    public static boolean a(Size size, Rational rational) {
        return rational.equals(new Rational(size.getWidth(), size.getHeight()));
    }

    public static void b(Size size, mf4$b mf4_b) {
        if (((PreviewPixelHDRnetQuirk) c11.b(PreviewPixelHDRnetQuirk.class)) == null || a(size, a)) {
            return;
        }
        k20$a k20_a = new k20$a();
        k20_a.f(CaptureRequest.TONEMAP_MODE, 2);
        mf4_b.g(k20_a.c());
    }
}
