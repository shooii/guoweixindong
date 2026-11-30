package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import defpackage.tz3;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class LowMemoryQuirk implements tz3 {
    public static final Set a = new HashSet(Arrays.asList("SM-A520W", "MOTOG3"));

    public static boolean d() {
        return a.contains(Build.MODEL.toUpperCase(Locale.US));
    }
}
