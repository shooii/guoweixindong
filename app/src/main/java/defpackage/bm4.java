package defpackage;

import android.graphics.Color;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bm4 {
    public final String a;
    public final int b;
    public final Integer c;
    public final Integer d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;

    public bm4(String str, int i, Integer num, Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.a = str;
        this.b = i;
        this.c = num;
        this.d = num2;
        this.e = f;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = i2;
    }

    public static /* synthetic */ int a(String str) {
        return e(str);
    }

    public static bm4 b(String str, bm4$a bm4_a) {
        fw3.d(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i = bm4_a.k;
        if (length != i) {
            nn2.h("SsaStyle", f85.F("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[bm4_a.a].trim();
            int i2 = bm4_a.b;
            int iE = i2 != -1 ? e(strArrSplit[i2].trim()) : -1;
            int i3 = bm4_a.c;
            Integer numH = i3 != -1 ? h(strArrSplit[i3].trim()) : null;
            int i4 = bm4_a.d;
            Integer numH2 = i4 != -1 ? h(strArrSplit[i4].trim()) : null;
            int i5 = bm4_a.e;
            float fI = i5 != -1 ? i(strArrSplit[i5].trim()) : -3.4028235E38f;
            int i6 = bm4_a.f;
            boolean z = false;
            boolean z2 = true;
            if (i6 != -1 && f(strArrSplit[i6].trim())) {
                z = true;
            }
            int i7 = bm4_a.g;
            if (i7 == -1 || !f(strArrSplit[i7].trim())) {
                z2 = false;
            }
            int i8 = bm4_a.h;
            if (i8 == -1 || !f(strArrSplit[i8].trim())) {
                z2 = false;
            }
            int i9 = bm4_a.i;
            boolean z3 = i9 != -1 && f(strArrSplit[i9].trim());
            int i10 = bm4_a.j;
            return new bm4(strTrim, iE, numH, numH2, fI, z, z2, z2, z3, i10 != -1 ? g(strArrSplit[i10].trim()) : -1);
        } catch (RuntimeException e) {
            nn2.i("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e);
            return null;
        }
    }

    public static boolean c(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    public static boolean d(int i) {
        return i == 1 || i == 3;
    }

    public static int e(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (c(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        nn2.h("SsaStyle", "Ignoring unknown alignment: " + str);
        return -1;
    }

    public static boolean f(String str) {
        try {
            int i = Integer.parseInt(str);
            return i == 1 || i == -1;
        } catch (NumberFormatException e) {
            nn2.i("SsaStyle", "Failed to parse boolean value: '" + str + "'", e);
            return false;
        }
    }

    public static int g(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (d(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        nn2.h("SsaStyle", "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    public static Integer h(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            fw3.d(j <= 4294967295L);
            return Integer.valueOf(Color.argb(qc2.e(((j >> 24) & 255) ^ 255), qc2.e(j & 255), qc2.e((j >> 8) & 255), qc2.e((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            nn2.i("SsaStyle", "Failed to parse color expression: '" + str + "'", e);
            return null;
        }
    }

    public static float i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            nn2.i("SsaStyle", "Failed to parse font size: '" + str + "'", e);
            return -3.4028235E38f;
        }
    }
}
