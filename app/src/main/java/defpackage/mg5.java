package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class mg5 {
    public static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(op3 op3Var) {
        String strB = op3Var.B();
        return strB != null && strB.startsWith("WEBVTT");
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        String[] strArrI1 = f85.i1(str, "\\.");
        long j = 0;
        for (String str2 : f85.h1(strArrI1[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrI1.length == 2) {
            String strTrim = strArrI1[1].trim();
            if (strTrim.length() != 3) {
                xm5.a("Expected 3 decimal places, got: ".concat(strTrim));
                return 0L;
            }
            j2 += Long.parseLong(strTrim);
        }
        return j2 * 1000;
    }

    public static void d(op3 op3Var) throws rp3 {
        int iG = op3Var.g();
        if (a(op3Var)) {
            return;
        }
        op3Var.f0(iG);
        throw rp3.createForMalformedContainer("Expected WEBVTT. Got " + op3Var.B(), null);
    }
}
