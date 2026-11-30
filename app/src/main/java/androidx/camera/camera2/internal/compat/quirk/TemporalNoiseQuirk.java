package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import defpackage.r30;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class TemporalNoiseQuirk implements CaptureIntentPreviewQuirk {
    public static boolean d() {
        return "Pixel 8".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean e(r30 r30Var) {
        return d() && ((Integer) r30Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }
}
