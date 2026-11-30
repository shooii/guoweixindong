package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class im4 extends is1 {
    public final long b;

    public im4(od1 od1Var, long j) {
        super(od1Var);
        fw3.d(od1Var.getPosition() >= j);
        this.b = j;
    }

    @Override // defpackage.is1, defpackage.od1
    public long c() {
        return super.c() - this.b;
    }

    @Override // defpackage.is1, defpackage.od1
    public long getPosition() {
        return super.getPosition() - this.b;
    }

    @Override // defpackage.is1, defpackage.od1
    public long j() {
        return super.j() - this.b;
    }
}
