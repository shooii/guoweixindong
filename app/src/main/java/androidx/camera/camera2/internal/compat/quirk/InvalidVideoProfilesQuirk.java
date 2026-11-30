package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.os.Build$VERSION;
import defpackage.tz3;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class InvalidVideoProfilesQuirk implements tz3 {
    public static final List a = Arrays.asList("pixel 4", "pixel 4a", "pixel 4a (5g)", "pixel 4 xl", "pixel 5", "pixel 5a", "pixel 6", "pixel 6a", "pixel 6 pro", "pixel 7", "pixel 7 pro");
    public static final List b = Arrays.asList("cph2417", "cph2451");
    public static final List c = Arrays.asList("cph2437", "cph2525", "pht110");

    public static boolean d() {
        return Build$VERSION.SDK_INT == 33;
    }

    public static boolean e() {
        return f() && d();
    }

    public static boolean f() {
        return b.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    public static boolean g() {
        return h() && d();
    }

    public static boolean h() {
        return c.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    public static boolean i() {
        return p() || n();
    }

    public static boolean j() {
        return k() && i();
    }

    public static boolean k() {
        return a.contains(Build.MODEL.toLowerCase(Locale.ROOT));
    }

    public static boolean l() {
        return "samsung".equalsIgnoreCase(Build.BRAND) && p();
    }

    public static boolean m() {
        String str = Build.BRAND;
        if ("redmi".equalsIgnoreCase(str) || "xiaomi".equalsIgnoreCase(str)) {
            return o() || p();
        }
        return false;
    }

    public static boolean n() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("td1a");
    }

    public static boolean o() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tkq1");
    }

    public static boolean p() {
        return Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a");
    }

    public static boolean q() {
        return l() || j() || m() || e() || g();
    }
}
