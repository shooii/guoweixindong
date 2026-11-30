package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Build$VERSION;
import defpackage.r30;
import defpackage.tz3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AfRegionFlipHorizontallyQuirk implements tz3 {
    public static boolean d(r30 r30Var) {
        return Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build$VERSION.SDK_INT < 33 && ((Integer) r30Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
