package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class xz2 extends dp0 {
    public boolean c;

    public xz2(q34 q34Var) {
        super(q34Var);
        this.c = true;
    }

    @Override // defpackage.dp0
    public hq e(wp2 wp2Var) {
        if (this.c) {
            this.c = false;
            return new hq(new x42(wp2Var.e()));
        }
        this.c = true;
        return new hq(new x42(wp2Var));
    }
}
