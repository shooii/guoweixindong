package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v51 extends s55 {
    public final int[] i = new int[4];

    @Override // defpackage.s55
    public int l(kq kqVar, int[] iArr, StringBuilder sb) {
        int[] iArr2 = this.i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iG = kqVar.g();
        int i = iArr[1];
        for (int i2 = 0; i2 < 4 && i < iG; i2++) {
            sb.append((char) (s55.j(kqVar, iArr2, i, s55.g) + 48));
            for (int i3 : iArr2) {
                i += i3;
            }
        }
        int i4 = s55.n(kqVar, i, true, s55.e)[1];
        for (int i5 = 0; i5 < 4 && i4 < iG; i5++) {
            sb.append((char) (s55.j(kqVar, iArr2, i4, s55.g) + 48));
            for (int i6 : iArr2) {
                i4 += i6;
            }
        }
        return i4;
    }

    @Override // defpackage.s55
    public an q() {
        return an.EAN_8;
    }
}
