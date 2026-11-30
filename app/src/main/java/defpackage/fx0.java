package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fx0 extends bi4 {
    public final eq4 p;

    public fx0(String str, eq4 eq4Var) {
        super(str);
        this.p = eq4Var;
    }

    @Override // defpackage.bi4
    public wp4 B(byte[] bArr, int i, boolean z) {
        if (z) {
            this.p.reset();
        }
        return this.p.b(bArr, 0, i);
    }
}
