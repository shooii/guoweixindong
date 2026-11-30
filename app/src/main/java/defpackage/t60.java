package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Build$VERSION;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class t60 {
    public static final b60 a = new b60$a().b(2).a();

    public static void a(Context context, y50 y50Var, b60 b60Var) throws t60$b {
        Integer numD;
        if (Build$VERSION.SDK_INT >= 34 && t60$a.a(context) != 0) {
            wn2.a("CameraValidator", "Virtual device with ID: " + t60$a.a(context) + " has " + y50Var.m().size() + " cameras. Skipping validation.");
            return;
        }
        IllegalArgumentException e = null;
        if (b60Var != null) {
            try {
                numD = b60Var.d();
                if (numD == null) {
                    wn2.l("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e2) {
                wn2.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e2);
                return;
            }
        } else {
            numD = null;
        }
        wn2.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numD);
        PackageManager packageManager = context.getPackageManager();
        int i = 0;
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (b60Var == null || numD.intValue() == 1)) {
                b60.d.g(y50Var.m());
                i = 1;
            }
        } catch (IllegalArgumentException e3) {
            e = e3;
            wn2.m("CameraValidator", "Camera LENS_FACING_BACK verification failed", e);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (b60Var == null || numD.intValue() == 0)) {
                b60.c.g(y50Var.m());
                i++;
            }
        } catch (IllegalArgumentException e4) {
            e = e4;
            wn2.m("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e);
        }
        try {
            a.g(y50Var.m());
            wn2.a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i++;
        } catch (IllegalArgumentException unused) {
        }
        if (e == null) {
            return;
        }
        wn2.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + y50Var.m());
        throw new t60$b("Expected camera missing from device.", i, e);
    }
}
