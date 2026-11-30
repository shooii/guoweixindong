package defpackage;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class q55 {
    public static final int[] c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};
    public final int[] a = new int[4];
    public final StringBuilder b = new StringBuilder();

    public static int c(int i) throws f53 {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == c[i2]) {
                return i2;
            }
        }
        throw f53.getNotFoundInstance();
    }

    public static int d(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i = length - 2; i >= 0; i -= 2) {
            iCharAt += charSequence.charAt(i) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            iCharAt2 += charSequence.charAt(i2) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    public static String e(String str) {
        String str2;
        byte b = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt == '0') {
            str2 = "£";
        } else if (cCharAt != '5') {
            str2 = "";
            if (cCharAt == '9') {
                switch (str.hashCode()) {
                    case 54118329:
                        if (!str.equals("90000")) {
                            b = -1;
                        }
                        break;
                    case 54395376:
                        b = !str.equals("99990") ? (byte) -1 : (byte) 1;
                        break;
                    case 54395377:
                        b = !str.equals("99991") ? (byte) -1 : (byte) 2;
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        return null;
                    case 1:
                        return "Used";
                    case 2:
                        return "0.00";
                }
            }
        } else {
            str2 = "$";
        }
        int i = Integer.parseInt(str.substring(1));
        String strValueOf = String.valueOf(i / 100);
        int i2 = i % 100;
        return str2 + strValueOf + '.' + (i2 < 10 ? "0".concat(String.valueOf(i2)) : String.valueOf(i2));
    }

    public static Map f(String str) {
        String strE;
        if (str.length() != 5 || (strE = e(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(y74.class);
        enumMap.put(y74.SUGGESTED_PRICE, strE);
        return enumMap;
    }

    public final int a(kq kqVar, int[] iArr, StringBuilder sb) throws f53 {
        int[] iArr2 = this.a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iG = kqVar.g();
        int iF = iArr[1];
        int i = 0;
        for (int i2 = 0; i2 < 5 && iF < iG; i2++) {
            int iJ = s55.j(kqVar, iArr2, iF, s55.h);
            sb.append((char) ((iJ % 10) + 48));
            for (int i3 : iArr2) {
                iF += i3;
            }
            if (iJ >= 10) {
                i |= 1 << (4 - i2);
            }
            if (i2 != 4) {
                iF = kqVar.f(kqVar.e(iF));
            }
        }
        if (sb.length() != 5) {
            throw f53.getNotFoundInstance();
        }
        if (d(sb.toString()) == c(i)) {
            return iF;
        }
        throw f53.getNotFoundInstance();
    }

    public w74 b(int i, kq kqVar, int[] iArr) throws f53 {
        StringBuilder sb = this.b;
        sb.setLength(0);
        int iA = a(kqVar, iArr, sb);
        String string = sb.toString();
        Map mapF = f(string);
        float f = i;
        w74 w74Var = new w74(string, null, new z74[]{new z74((iArr[0] + iArr[1]) / 2.0f, f), new z74(iA, f)}, an.UPC_EAN_EXTENSION);
        if (mapF != null) {
            w74Var.g(mapF);
        }
        return w74Var;
    }
}
