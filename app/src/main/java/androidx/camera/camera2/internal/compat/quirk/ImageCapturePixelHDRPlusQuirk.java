package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import defpackage.tz3;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ImageCapturePixelHDRPlusQuirk implements tz3 {
    public static final List a = Arrays.asList("Pixel 2", "Pixel 2 XL", "Pixel 3", "Pixel 3 XL");

    public static boolean d() {
        return a.contains(Build.MODEL) && "Google".equals(Build.MANUFACTURER);
    }
}
