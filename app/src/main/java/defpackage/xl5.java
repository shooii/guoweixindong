package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class xl5 extends am5 {
    public StringBuilder c;
    public boolean d;

    public xl5(am5 am5Var) {
        super(am5Var);
        this.c = new StringBuilder();
        this.d = true;
    }

    @Override // defpackage.am5
    public final byte[] b(byte[] bArr) {
        byte[] bArrN = fr5.n(this.c.toString());
        this.b = bArrN;
        this.d = true;
        StringBuilder sb = this.c;
        sb.delete(0, sb.length());
        return bArrN;
    }

    @Override // defpackage.am5
    public final void c(byte[] bArr) {
        String strF = fr5.f(bArr);
        if (this.d) {
            this.d = false;
        } else {
            this.c.append(",");
        }
        StringBuilder sb = this.c;
        sb.append("{\"log\":\"");
        sb.append(strF);
        sb.append("\"}");
    }
}
