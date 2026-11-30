package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class fp5$a implements Runnable {
    public final /* synthetic */ fp5 a;

    public fp5$a(fp5 fp5Var) {
        this.a = fp5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (fp5.f(this.a)) {
            return;
        }
        if (fp5.i(this.a)) {
            fp5.l(this.a);
            fp5.m(this.a);
        }
        if (fp5.n(this.a) != null) {
            fp5.n(this.a).postDelayed(fp5.o(this.a), 60000L);
        }
    }
}
