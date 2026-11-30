package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rf0 {
    public static final rf0 h = new rf0$b().d(1).c(2).e(3).a();
    public static final rf0 i = new rf0$b().d(1).c(1).e(2).a();
    public static final String j = f85.A0(0);
    public static final String k = f85.A0(1);
    public static final String l = f85.A0(2);
    public static final String m = f85.A0(3);
    public static final String n = f85.A0(4);
    public static final String o = f85.A0(5);
    public final int a;
    public final int b;
    public final int c;
    public final byte[] d;
    public final int e;
    public final int f;
    public int g;

    public rf0(int i2, int i3, int i4, byte[] bArr, int i5, int i6) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = bArr;
        this.e = i5;
        this.f = i6;
    }

    public static String b(int i2) {
        if (i2 == -1) {
            return "NA";
        }
        return i2 + "bit Chroma";
    }

    public static String c(int i2) {
        if (i2 == -1) {
            return "Unset color range";
        }
        if (i2 == 1) {
            return "Full range";
        }
        if (i2 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i2;
    }

    public static String d(int i2) {
        if (i2 == -1) {
            return "Unset color space";
        }
        if (i2 == 6) {
            return "BT2020";
        }
        if (i2 == 1) {
            return "BT709";
        }
        if (i2 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i2;
    }

    public static String e(int i2) {
        if (i2 == -1) {
            return "Unset color transfer";
        }
        if (i2 == 10) {
            return "Gamma 2.2";
        }
        if (i2 == 1) {
            return "Linear";
        }
        if (i2 == 2) {
            return "sRGB";
        }
        if (i2 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i2 == 6) {
            return "ST2084 PQ";
        }
        if (i2 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i2;
    }

    public static boolean h(rf0 rf0Var) {
        if (rf0Var == null) {
            return true;
        }
        int i2 = rf0Var.a;
        if (i2 != -1 && i2 != 1 && i2 != 2) {
            return false;
        }
        int i3 = rf0Var.b;
        if (i3 != -1 && i3 != 2) {
            return false;
        }
        int i4 = rf0Var.c;
        if ((i4 != -1 && i4 != 3) || rf0Var.d != null) {
            return false;
        }
        int i5 = rf0Var.f;
        if (i5 != -1 && i5 != 8) {
            return false;
        }
        int i6 = rf0Var.e;
        return i6 == -1 || i6 == 8;
    }

    public static int j(int i2) {
        if (i2 == 1) {
            return 1;
        }
        if (i2 != 9) {
            return (i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int k(int i2) {
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 4) {
            return 10;
        }
        if (i2 == 13) {
            return 2;
        }
        if (i2 == 16) {
            return 6;
        }
        if (i2 != 18) {
            return (i2 == 6 || i2 == 7) ? 3 : -1;
        }
        return 7;
    }

    public static String l(int i2) {
        if (i2 == -1) {
            return "NA";
        }
        return i2 + "bit Luma";
    }

    public rf0$b a() {
        return new rf0$b(this, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rf0.class == obj.getClass()) {
            rf0 rf0Var = (rf0) obj;
            if (this.a == rf0Var.a && this.b == rf0Var.b && this.c == rf0Var.c && Arrays.equals(this.d, rf0Var.d) && this.e == rf0Var.e && this.f == rf0Var.f) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return (this.e == -1 || this.f == -1) ? false : true;
    }

    public boolean g() {
        return (this.a == -1 || this.b == -1 || this.c == -1) ? false : true;
    }

    public int hashCode() {
        int i2 = this.g;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = ((((((((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31) + Arrays.hashCode(this.d)) * 31) + this.e) * 31) + this.f;
        this.g = iHashCode;
        return iHashCode;
    }

    public boolean i() {
        return f() || g();
    }

    public String m() {
        String str;
        String strF = g() ? f85.F("%s/%s/%s", d(this.a), c(this.b), e(this.c)) : "NA/NA/NA";
        if (f()) {
            str = this.e + "/" + this.f;
        } else {
            str = "NA/NA";
        }
        return strF + "/" + str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(d(this.a));
        sb.append(", ");
        sb.append(c(this.b));
        sb.append(", ");
        sb.append(e(this.c));
        sb.append(", ");
        sb.append(this.d != null);
        sb.append(", ");
        sb.append(l(this.e));
        sb.append(", ");
        sb.append(b(this.f));
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ rf0(int i2, int i3, int i4, byte[] bArr, int i5, int i6, rf0$a rf0_a) {
        this(i2, i3, i4, bArr, i5, i6);
    }
}
