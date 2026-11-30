package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import defpackage.tz3;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class FlashAvailabilityBufferUnderflowQuirk implements tz3 {
    public static final Set a = new HashSet();

    static {
        d("sprd", "lemp");
        d("sprd", "DM20C");
    }

    public static void d(String str, String str2) {
        Set set = a;
        Locale locale = Locale.US;
        set.add(new Pair(str.toLowerCase(locale), str2.toLowerCase(locale)));
    }

    public static boolean e() {
        Set set = a;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return set.contains(new Pair(str.toLowerCase(locale), Build.MODEL.toLowerCase(locale)));
    }
}
