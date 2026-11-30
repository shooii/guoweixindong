package defpackage;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class p55 {
    public final int[] a = new int[4];
    public final StringBuilder b = new StringBuilder();

    public static Map c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(y74.class);
        enumMap.put(y74.ISSUE_NUMBER, Integer.valueOf(str));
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
        for (int i2 = 0; i2 < 2 && iF < iG; i2++) {
            int iJ = s55.j(kqVar, iArr2, iF, s55.h);
            sb.append((char) ((iJ % 10) + 48));
            for (int i3 : iArr2) {
                iF += i3;
            }
            if (iJ >= 10) {
                i |= 1 << (1 - i2);
            }
            if (i2 != 1) {
                iF = kqVar.f(kqVar.e(iF));
            }
        }
        if (sb.length() != 2) {
            throw f53.getNotFoundInstance();
        }
        if (Integer.parseInt(sb.toString()) % 4 == i) {
            return iF;
        }
        throw f53.getNotFoundInstance();
    }

    public w74 b(int i, kq kqVar, int[] iArr) throws f53 {
        StringBuilder sb = this.b;
        sb.setLength(0);
        int iA = a(kqVar, iArr, sb);
        String string = sb.toString();
        Map mapC = c(string);
        float f = i;
        w74 w74Var = new w74(string, null, new z74[]{new z74((iArr[0] + iArr[1]) / 2.0f, f), new z74(iA, f)}, an.UPC_EAN_EXTENSION);
        if (mapC != null) {
            w74Var.g(mapC);
        }
        return w74Var;
    }
}
