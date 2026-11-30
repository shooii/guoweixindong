package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rx3 extends rl4 {
    public final long a;
    public final long b;
    public final byte[] c;

    public rx3(long j, byte[] bArr, long j2) {
        this.a = j2;
        this.b = j;
        this.c = bArr;
    }

    public static rx3 d(op3 op3Var, int i, long j) {
        long jS = op3Var.S();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        op3Var.u(bArr, 0, i2);
        return new rx3(jS, bArr, j);
    }

    @Override // defpackage.rl4
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.a + ", identifier= " + this.b + " }";
    }
}
