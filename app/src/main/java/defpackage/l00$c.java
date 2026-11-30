package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l00$c implements kw1 {
    public final /* synthetic */ q80 a;
    public final /* synthetic */ l00 b;

    public l00$c(l00 l00Var, q80 q80Var) {
        this.b = l00Var;
        this.a = q80Var;
    }

    public void b(Void r2) {
        this.b.q.remove(this.a);
        int iOrdinal = this.b.e.ordinal();
        if (iOrdinal != 1 && iOrdinal != 5) {
            if (iOrdinal != 6 && (iOrdinal != 7 || this.b.l == 0)) {
                return;
            } else {
                this.b.Z("Camera reopen required. Checking if the current camera can be closed safely.");
            }
        }
        if (this.b.n0()) {
            l00 l00Var = this.b;
            if (l00Var.k != null) {
                l00Var.Z("closing camera");
                ra.a(this.b.k);
                this.b.k = null;
            }
        }
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Void) obj);
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
    }
}
