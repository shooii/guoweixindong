package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class cj5 {
    public static Locale a = Locale.CHINA;

    public static String a(int i) {
        String[] strArr = kk5.c;
        if (a.equals(Locale.US)) {
            strArr = vl5.c;
        } else if (a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = an5.c;
        }
        return (i <= 0 || i >= strArr.length) ? b(1) : strArr[i];
    }

    public static String b(int i) {
        String[] strArr = kk5.d;
        if (a.equals(Locale.US)) {
            strArr = vl5.d;
        } else if (a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = an5.d;
        }
        return (i < 0 || i >= strArr.length) ? "" : strArr[i];
    }
}
