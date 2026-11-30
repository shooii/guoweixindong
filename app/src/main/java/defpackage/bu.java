package defpackage;

import android.os.Build$VERSION;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bu {
    public static final bu a = new bu();
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;

    static {
        int i = Build$VERSION.SDK_INT;
        b = i >= 30 ? bu$a.a.a(30) : 0;
        c = i >= 30 ? bu$a.a.a(31) : 0;
        d = i >= 30 ? bu$a.a.a(33) : 0;
        e = i >= 30 ? bu$a.a.a(wt3.CUSTOM_ERROR_CODE_BASE) : 0;
    }

    public static final boolean a(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (nc2.a("REL", str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = str2.toUpperCase(locale);
        upperCase.getClass();
        String upperCase2 = str.toUpperCase(locale);
        upperCase2.getClass();
        return upperCase.compareTo(upperCase2) >= 0;
    }

    public static final boolean b() {
        int i = Build$VERSION.SDK_INT;
        if (i >= 33) {
            return true;
        }
        if (i < 32) {
            return false;
        }
        String str = Build$VERSION.CODENAME;
        str.getClass();
        return a("Tiramisu", str);
    }
}
