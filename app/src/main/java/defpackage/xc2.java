package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class xc2 extends wp2 {
    public final wp2 c;

    public xc2(wp2 wp2Var) {
        super(wp2Var.d(), wp2Var.a());
        this.c = wp2Var;
    }

    @Override // defpackage.wp2
    public byte[] b() {
        byte[] bArrB = this.c.b();
        int iD = d() * a();
        byte[] bArr = new byte[iD];
        for (int i = 0; i < iD; i++) {
            bArr[i] = (byte) (255 - (bArrB[i] & 255));
        }
        return bArr;
    }

    @Override // defpackage.wp2
    public byte[] c(int i, byte[] bArr) {
        byte[] bArrC = this.c.c(i, bArr);
        int iD = d();
        for (int i2 = 0; i2 < iD; i2++) {
            bArrC[i2] = (byte) (255 - (bArrC[i2] & 255));
        }
        return bArrC;
    }

    @Override // defpackage.wp2
    public wp2 e() {
        return this.c;
    }

    @Override // defpackage.wp2
    public boolean f() {
        return this.c.f();
    }

    @Override // defpackage.wp2
    public wp2 g() {
        return new xc2(this.c.g());
    }
}
