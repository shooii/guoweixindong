package defpackage;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class s55 extends qm3 {
    public static final int[] d = {1, 1, 1};
    public static final int[] e = {1, 1, 1, 1, 1};
    public static final int[] f = {1, 1, 1, 1, 1, 1};
    public static final int[][] g;
    public static final int[][] h;
    public final StringBuilder a = new StringBuilder(20);
    public final r55 b = new r55();
    public final w51 c = new w51();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        g = iArr;
        int[][] iArr2 = new int[20][];
        h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = g[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            h[i] = iArr4;
        }
    }

    public static boolean i(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return r(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    public static int j(kq kqVar, int[] iArr, int i, int[][] iArr2) throws f53 {
        qm3.f(kqVar, i, iArr);
        int length = iArr2.length;
        float f2 = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float fE = qm3.e(iArr, iArr2[i3], 0.7f);
            if (fE < f2) {
                i2 = i3;
                f2 = fE;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw f53.getNotFoundInstance();
    }

    public static int[] n(kq kqVar, int i, boolean z, int[] iArr) {
        return o(kqVar, i, z, iArr, new int[iArr.length]);
    }

    public static int[] o(kq kqVar, int i, boolean z, int[] iArr, int[] iArr2) throws f53 {
        int iG = kqVar.g();
        int iF = z ? kqVar.f(i) : kqVar.e(i);
        int length = iArr.length;
        boolean z2 = z;
        int i2 = 0;
        int i3 = iF;
        while (iF < iG) {
            if (kqVar.c(iF) != z2) {
                iArr2[i2] = iArr2[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else {
                    if (qm3.e(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i3, iF};
                    }
                    i3 += iArr2[0] + iArr2[1];
                    int i4 = i2 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i2] = 0;
                    i2--;
                }
                iArr2[i2] = 1;
                z2 = !z2;
            }
            iF++;
        }
        throw f53.getNotFoundInstance();
    }

    public static int[] p(kq kqVar) throws f53 {
        int[] iArr = new int[d.length];
        int[] iArrO = null;
        boolean zH = false;
        int i = 0;
        while (!zH) {
            int[] iArr2 = d;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrO = o(kqVar, i, false, iArr2, iArr);
            int i2 = iArrO[0];
            int i3 = iArrO[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                zH = kqVar.h(i4, i2, false);
            }
            i = i3;
        }
        return iArrO;
    }

    public static int r(CharSequence charSequence) throws as1 {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int iCharAt = charSequence.charAt(i2) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw as1.getFormatInstance();
            }
            i += iCharAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int iCharAt2 = charSequence.charAt(i4) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw as1.getFormatInstance();
            }
            i3 += iCharAt2;
        }
        return (1000 - i3) % 10;
    }

    @Override // defpackage.qm3
    public w74 c(int i, kq kqVar, Map map) {
        return m(i, kqVar, p(kqVar), map);
    }

    public boolean h(String str) {
        return i(str);
    }

    public int[] k(kq kqVar, int i) {
        return n(kqVar, i, false, d);
    }

    public abstract int l(kq kqVar, int[] iArr, StringBuilder sb);

    public w74 m(int i, kq kqVar, int[] iArr, Map map) throws f53, na0, as1 {
        int length;
        String strC;
        a84 a84Var = map == null ? null : (a84) map.get(oo0.NEED_RESULT_POINT_CALLBACK);
        int i2 = 0;
        if (a84Var != null) {
            a84Var.a(new z74((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.a;
        sb.setLength(0);
        int iL = l(kqVar, iArr, sb);
        if (a84Var != null) {
            a84Var.a(new z74(iL, i));
        }
        int[] iArrK = k(kqVar, iL);
        if (a84Var != null) {
            a84Var.a(new z74((iArrK[0] + iArrK[1]) / 2.0f, i));
        }
        int i3 = iArrK[1];
        int i4 = (i3 - iArrK[0]) + i3;
        if (i4 >= kqVar.g() || !kqVar.h(i3, i4, false)) {
            throw f53.getNotFoundInstance();
        }
        String string = sb.toString();
        if (string.length() < 8) {
            throw as1.getFormatInstance();
        }
        if (!h(string)) {
            throw na0.getChecksumInstance();
        }
        float f2 = (iArr[1] + iArr[0]) / 2.0f;
        float f3 = (iArrK[1] + iArrK[0]) / 2.0f;
        an anVarQ = q();
        float f4 = i;
        w74 w74Var = new w74(string, null, new z74[]{new z74(f2, f4), new z74(f3, f4)}, anVarQ);
        try {
            w74 w74VarA = this.b.a(i, kqVar, iArrK[1]);
            w74Var.h(y74.UPC_EAN_EXTENSION, w74VarA.f());
            w74Var.g(w74VarA.d());
            w74Var.a(w74VarA.e());
            length = w74VarA.f().length();
        } catch (r34 unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(oo0.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            while (true) {
                if (i2 >= length2) {
                    throw f53.getNotFoundInstance();
                }
                if (length == iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        if ((anVarQ == an.EAN_13 || anVarQ == an.UPC_A) && (strC = this.c.c(string)) != null) {
            w74Var.h(y74.POSSIBLE_COUNTRY, strC);
        }
        return w74Var;
    }

    public abstract an q();
}
