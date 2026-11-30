package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ok5 {
    public ok5 a;

    public ok5(ok5 ok5Var) {
        this.a = ok5Var;
    }

    public abstract byte[] a(byte[] bArr);

    public final byte[] b(byte[] bArr) {
        ok5 ok5Var = this.a;
        if (ok5Var != null) {
            bArr = ok5Var.b(bArr);
        }
        return a(bArr);
    }

    public ok5() {
    }
}
