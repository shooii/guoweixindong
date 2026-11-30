package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class es5 implements Runnable {
    public final /* synthetic */ fs5 a;

    public es5(fs5 fs5Var) {
        this.a = fs5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gs5 gs5Var = this.a.a;
        gs5.t(gs5Var).a(gs5.t(gs5Var).getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
