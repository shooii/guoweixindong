package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wt4$a implements kw1 {
    public final /* synthetic */ iy$a a;
    public final /* synthetic */ yl2 b;
    public final /* synthetic */ wt4 c;

    public wt4$a(wt4 wt4Var, iy$a iy_a, yl2 yl2Var) {
        this.c = wt4Var;
        this.a = iy_a;
        this.b = yl2Var;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        if (th instanceof wt4$f) {
            hw3.i(this.b.cancel(false));
        } else {
            hw3.i(this.a.c(null));
        }
    }

    public void b(Void r1) {
        hw3.i(this.a.c(null));
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Void) obj);
    }
}
