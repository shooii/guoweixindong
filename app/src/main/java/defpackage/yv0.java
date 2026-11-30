package defpackage;

import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yv0 implements f25 {
    public final Resources a;

    public yv0(Resources resources) {
        this.a = (Resources) fw3.n(resources);
    }

    public static int i(zr1 zr1Var) {
        int i = vz2.i(zr1Var.o);
        if (i != -1) {
            return i;
        }
        if (vz2.k(zr1Var.k) != null) {
            return 2;
        }
        if (vz2.b(zr1Var.k) != null) {
            return 1;
        }
        if (zr1Var.v == -1 && zr1Var.w == -1) {
            return (zr1Var.G == -1 && zr1Var.H == -1) ? -1 : 1;
        }
        return 2;
    }

    @Override // defpackage.f25
    public String a(zr1 zr1Var) {
        String strJ;
        int i = i(zr1Var);
        if (i == 2) {
            strJ = j(h(zr1Var), g(zr1Var), c(zr1Var));
        } else {
            strJ = i == 1 ? j(e(zr1Var), b(zr1Var), c(zr1Var)) : e(zr1Var);
        }
        if (!strJ.isEmpty()) {
            return strJ;
        }
        String str = zr1Var.d;
        return (str == null || str.trim().isEmpty()) ? this.a.getString(c24.D) : this.a.getString(c24.E, str);
    }

    public final String b(zr1 zr1Var) {
        int i = zr1Var.G;
        if (i == -1 || i < 1) {
            return "";
        }
        if (i == 1) {
            return this.a.getString(c24.q);
        }
        if (i == 2) {
            return this.a.getString(c24.z);
        }
        if (i == 6 || i == 7) {
            return this.a.getString(c24.B);
        }
        Resources resources = this.a;
        return i != 8 ? resources.getString(c24.A) : resources.getString(c24.C);
    }

    public final String c(zr1 zr1Var) {
        int i = zr1Var.j;
        return i == -1 ? "" : this.a.getString(c24.p, Float.valueOf(i / 1000000.0f));
    }

    public final String d(zr1 zr1Var) {
        return TextUtils.isEmpty(zr1Var.b) ? "" : zr1Var.b;
    }

    public final String e(zr1 zr1Var) {
        String strJ = j(f(zr1Var), h(zr1Var));
        return TextUtils.isEmpty(strJ) ? d(zr1Var) : strJ;
    }

    public final String f(zr1 zr1Var) {
        String str = zr1Var.d;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        Locale localeU = f85.U();
        String displayName = localeForLanguageTag.getDisplayName(localeU);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeU) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    public final String g(zr1 zr1Var) {
        int i = zr1Var.v;
        int i2 = zr1Var.w;
        return (i == -1 || i2 == -1) ? "" : this.a.getString(c24.r, Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final String h(zr1 zr1Var) {
        String string = (zr1Var.f & 2) != 0 ? this.a.getString(c24.s) : "";
        if ((zr1Var.f & 4) != 0) {
            string = j(string, this.a.getString(c24.v));
        }
        if ((zr1Var.f & 8) != 0) {
            string = j(string, this.a.getString(c24.u));
        }
        return (zr1Var.f & 1088) != 0 ? j(string, this.a.getString(c24.t)) : string;
    }

    public final String j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (!str.isEmpty()) {
                string = TextUtils.isEmpty(string) ? str : this.a.getString(c24.o, string, str);
            }
        }
        return string;
    }
}
