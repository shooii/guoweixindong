package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import defpackage.tz3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class PreviewUnderExposureQuirk implements tz3 {
    public static final PreviewUnderExposureQuirk a = new PreviewUnderExposureQuirk();
    public static final boolean b = ap4.p(Build.BRAND, "TCL", true);

    public static final boolean d() {
        return b;
    }
}
