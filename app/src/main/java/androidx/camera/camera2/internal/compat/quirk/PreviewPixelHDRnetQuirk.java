package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import defpackage.tz3;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PreviewPixelHDRnetQuirk implements tz3 {
    public static final List a = Arrays.asList("sunfish", "bramble", "redfin", "barbet");

    public static boolean d() {
        return "Google".equals(Build.MANUFACTURER) && a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()));
    }
}
