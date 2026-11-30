package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import defpackage.tz3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RepeatingStreamConstraintForVideoRecordingQuirk implements tz3 {
    public static boolean d() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean e() {
        return d();
    }
}
