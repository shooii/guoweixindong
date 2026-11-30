package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gz4 extends rl4 {
    public final long a;
    public final long b;

    public gz4(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public static gz4 d(op3 op3Var, long j, pz4 pz4Var) {
        long jE = e(op3Var, j);
        return new gz4(jE, pz4Var.b(jE));
    }

    public static long e(op3 op3Var, long j) {
        long jQ = op3Var.Q();
        if ((128 & jQ) != 0) {
            return 8589934591L & ((((jQ & 1) << 32) | op3Var.S()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.rl4
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.a + ", playbackPositionUs= " + this.b + " }";
    }
}
