package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class am5 {
    public am5 a;
    public byte[] b = null;

    public am5(am5 am5Var) {
        this.a = am5Var;
    }

    public final byte[] a() {
        byte[] bArrB = b(this.b);
        am5 am5Var = this.a;
        if (am5Var == null) {
            return bArrB;
        }
        am5Var.b = bArrB;
        return am5Var.a();
    }

    public abstract byte[] b(byte[] bArr);

    public am5() {
    }

    public void c(byte[] bArr) {
    }
}
