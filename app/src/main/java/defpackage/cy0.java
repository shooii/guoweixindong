package defpackage;

import android.os.Build;
import android.os.Build$VERSION;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cy0 {
    public static final cy0 a = new cy0();

    public static final boolean d() {
        if (Build$VERSION.SDK_INT < 31 || !ap4.p("Spreadtrum", by0.a(), true)) {
            String str = Build.HARDWARE;
            str.getClass();
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            lowerCase.getClass();
            if (!ap4.B(lowerCase, "ums", false, 2, (Object) null)) {
                if (a.c()) {
                    str.getClass();
                    String lowerCase2 = str.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (ap4.B(lowerCase2, "sp", false, 2, (Object) null)) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean a(String str, String str2) {
        return ap4.p(str, str2, true);
    }

    public final boolean b(String str) {
        String str2 = Build.MANUFACTURER;
        str2.getClass();
        if (a(str2, str)) {
            return true;
        }
        String str3 = Build.BRAND;
        str3.getClass();
        return a(str3, str);
    }

    public final boolean c() {
        return b("Itel");
    }
}
