package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class u51 extends s55 {
    public static final int[] j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    public final int[] i = new int[4];

    public static void s(StringBuilder sb, int i) throws f53 {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == j[i2]) {
                sb.insert(0, (char) (i2 + 48));
                return;
            }
        }
        throw f53.getNotFoundInstance();
    }

    @Override // defpackage.s55
    public int l(kq kqVar, int[] iArr, StringBuilder sb) throws f53 {
        int[] iArr2 = this.i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iG = kqVar.g();
        int i = iArr[1];
        int i2 = 0;
        for (int i3 = 0; i3 < 6 && i < iG; i3++) {
            int iJ = s55.j(kqVar, iArr2, i, s55.h);
            sb.append((char) ((iJ % 10) + 48));
            for (int i4 : iArr2) {
                i += i4;
            }
            if (iJ >= 10) {
                i2 |= 1 << (5 - i3);
            }
        }
        s(sb, i2);
        int i5 = s55.n(kqVar, i, true, s55.e)[1];
        for (int i6 = 0; i6 < 6 && i5 < iG; i6++) {
            sb.append((char) (s55.j(kqVar, iArr2, i5, s55.g) + 48));
            for (int i7 : iArr2) {
                i5 += i7;
            }
        }
        return i5;
    }

    @Override // defpackage.s55
    public an q() {
        return an.EAN_13;
    }
}
