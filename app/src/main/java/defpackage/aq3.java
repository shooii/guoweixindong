package defpackage;

import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class aq3 {
    public static void a(ArrayList arrayList, char c, float[] fArr) {
        arrayList.add(new aq3$b(c, fArr));
    }

    public static boolean b(aq3$b[] aq3_bArr, aq3$b[] aq3_bArr2) {
        if (aq3_bArr == null || aq3_bArr2 == null || aq3_bArr.length != aq3_bArr2.length) {
            return false;
        }
        for (int i = 0; i < aq3_bArr.length; i++) {
            if (aq3$b.a(aq3_bArr[i]) != aq3$b.a(aq3_bArr2[i]) || aq3$b.c(aq3_bArr[i]).length != aq3$b.c(aq3_bArr2[i]).length) {
                return false;
            }
        }
        return true;
    }

    public static float[] c(float[] fArr, int i, int i2) {
        if (i > i2) {
            ce4.a();
            return null;
        }
        int length = fArr.length;
        if (i < 0 || i > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = i2 - i;
        int iMin = Math.min(i3, length - i);
        float[] fArr2 = new float[i3];
        System.arraycopy(fArr, i, fArr2, 0, iMin);
        return fArr2;
    }

    public static aq3$b[] d(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 1;
        while (i2 < str.length()) {
            int i3 = i(str, i2);
            String strTrim = str.substring(i, i3).trim();
            if (!strTrim.isEmpty()) {
                a(arrayList, strTrim.charAt(0), h(strTrim));
            }
            i = i3;
            i2 = i3 + 1;
        }
        if (i2 - i == 1 && i < str.length()) {
            a(arrayList, str.charAt(i), new float[0]);
        }
        return (aq3$b[]) arrayList.toArray(new aq3$b[0]);
    }

    public static Path e(String str) {
        Path path = new Path();
        try {
            aq3$b.h(d(str), path);
            return path;
        } catch (RuntimeException e) {
            z34.a("Error in parsing ", str, e);
            return null;
        }
    }

    public static aq3$b[] f(aq3$b[] aq3_bArr) {
        aq3$b[] aq3_bArr2 = new aq3$b[aq3_bArr.length];
        for (int i = 0; i < aq3_bArr.length; i++) {
            aq3_bArr2[i] = new aq3$b(aq3_bArr[i]);
        }
        return aq3_bArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    public static void g(String str, int i, aq3$a aq3_a) {
        aq3_a.b = false;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (int i2 = i; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == ' ') {
                z = false;
                z3 = true;
            } else if (cCharAt != 'E' && cCharAt != 'e') {
                switch (cCharAt) {
                    case ',':
                        z = false;
                        z3 = true;
                        break;
                    case '-':
                        if (i2 == i || z) {
                            z = false;
                        } else {
                            aq3_a.b = true;
                            z = false;
                            z3 = true;
                        }
                        break;
                    case '.':
                        if (z2) {
                            aq3_a.b = true;
                            z = false;
                            z3 = true;
                        } else {
                            z = false;
                            z2 = true;
                        }
                        break;
                    default:
                        z = false;
                        break;
                }
            } else {
                z = true;
            }
            if (z3) {
                aq3_a.a = i2;
            }
        }
        aq3_a.a = i2;
    }

    public static float[] h(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            aq3$a aq3_a = new aq3$a();
            int length = str.length();
            int i = 1;
            int i2 = 0;
            while (i < length) {
                g(str, i, aq3_a);
                int i3 = aq3_a.a;
                if (i < i3) {
                    fArr[i2] = Float.parseFloat(str.substring(i, i3));
                    i2++;
                }
                i = aq3_a.b ? i3 : i3 + 1;
            }
            return c(fArr, 0, i2);
        } catch (NumberFormatException e) {
            a44.a("error in parsing \"", str, "\"", e);
            return null;
        }
    }

    public static int i(String str, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                break;
            }
            i++;
        }
        return i;
    }

    public static void j(aq3$b[] aq3_bArr, Path path) {
        float[] fArr = new float[6];
        char cA = 'm';
        for (aq3$b aq3_b : aq3_bArr) {
            aq3$b.d(path, fArr, cA, aq3$b.a(aq3_b), aq3$b.c(aq3_b));
            cA = aq3$b.a(aq3_b);
        }
    }

    public static void k(aq3$b[] aq3_bArr, aq3$b[] aq3_bArr2) {
        for (int i = 0; i < aq3_bArr2.length; i++) {
            aq3$b.b(aq3_bArr[i], aq3$b.a(aq3_bArr2[i]));
            for (int i2 = 0; i2 < aq3$b.c(aq3_bArr2[i]).length; i2++) {
                aq3$b.c(aq3_bArr[i])[i2] = aq3$b.c(aq3_bArr2[i])[i2];
            }
        }
    }
}
