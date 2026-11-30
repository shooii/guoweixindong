package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class zo5$b implements Runnable {
    public final /* synthetic */ zo5 a;

    public zo5$b(zo5 zo5Var) {
        this.a = zo5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (zo5.k(this.a)) {
            if (zo5.n(this.a)) {
                zo5.q(this.a);
                zo5.t(this.a);
            }
            if (zo5.u(this.a) != null) {
                zo5.u(this.a).postDelayed(zo5.v(this.a), 60000L);
            }
        }
    }
}
