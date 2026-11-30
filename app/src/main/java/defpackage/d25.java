package defpackage;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d25 {
    public static final String f = f85.A0(0);
    public static final String g = f85.A0(1);
    public final int a;
    public final String b;
    public final int c;
    public final zr1[] d;
    public int e;

    public d25(String str, zr1... zr1VarArr) {
        fw3.d(zr1VarArr.length > 0);
        this.b = str;
        this.d = zr1VarArr;
        this.a = zr1VarArr.length;
        String str2 = zr1VarArr[0].o;
        this.c = TextUtils.isEmpty(str2) ? vz2.i(zr1VarArr[0].n) : vz2.i(str2);
        f();
    }

    public static void c(String str, String str2, String str3, int i) {
        nn2.d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i + ")"));
    }

    public static String d(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    public static int e(int i) {
        return i | 16384;
    }

    public zr1 a(int i) {
        return this.d[i];
    }

    public int b(zr1 zr1Var) {
        int i = 0;
        while (true) {
            zr1[] zr1VarArr = this.d;
            if (i >= zr1VarArr.length) {
                return -1;
            }
            if (zr1Var == zr1VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d25.class == obj.getClass()) {
            d25 d25Var = (d25) obj;
            if (this.b.equals(d25Var.b) && Arrays.equals(this.d, d25Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        String strD = d(this.d[0].d);
        int iE = e(this.d[0].f);
        int i = 1;
        while (true) {
            zr1[] zr1VarArr = this.d;
            if (i >= zr1VarArr.length) {
                return;
            }
            boolean zEquals = strD.equals(d(zr1VarArr[i].d));
            zr1[] zr1VarArr2 = this.d;
            if (!zEquals) {
                c("languages", zr1VarArr2[0].d, zr1VarArr2[i].d, i);
                return;
            } else {
                if (iE != e(zr1VarArr2[i].f)) {
                    c("role flags", Integer.toBinaryString(this.d[0].f), Integer.toBinaryString(this.d[i].f), i);
                    return;
                }
                i++;
            }
        }
    }

    public int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((527 + this.b.hashCode()) * 31) + Arrays.hashCode(this.d);
        this.e = iHashCode;
        return iHashCode;
    }

    public String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
