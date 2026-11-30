package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ap0 {
    public final k44 a = new k44(dx1.m);

    public final void a(byte[] bArr, int i) throws na0 {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.a.a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (l44 unused) {
            throw na0.getChecksumInstance();
        }
    }

    public kp0 b(mq mqVar) throws na0 {
        pq pqVar = new pq(mqVar);
        an0[] an0VarArrB = an0.b(pqVar.c(), pqVar.b());
        int iC = 0;
        for (an0 an0Var : an0VarArrB) {
            iC += an0Var.c();
        }
        byte[] bArr = new byte[iC];
        int length = an0VarArrB.length;
        for (int i = 0; i < length; i++) {
            an0 an0Var2 = an0VarArrB[i];
            byte[] bArrA = an0Var2.a();
            int iC2 = an0Var2.c();
            a(bArrA, iC2);
            for (int i2 = 0; i2 < iC2; i2++) {
                bArr[(i2 * length) + i] = bArrA[i2];
            }
        }
        return ro0.a(bArr);
    }
}
