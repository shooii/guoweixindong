package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g21$e extends g21 {
    @Override // defpackage.g21
    public boolean a() {
        return true;
    }

    @Override // defpackage.g21
    public boolean b() {
        return true;
    }

    @Override // defpackage.g21
    public boolean c(qn0 qn0Var) {
        return qn0Var == qn0.REMOTE;
    }

    @Override // defpackage.g21
    public boolean d(boolean z, qn0 qn0Var, a81 a81Var) {
        return ((z && qn0Var == qn0.DATA_DISK_CACHE) || qn0Var == qn0.LOCAL) && a81Var == a81.TRANSFORMED;
    }
}
