package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wv4$a implements kw1 {
    public final /* synthetic */ z50 a;
    public final /* synthetic */ wv4 b;

    public wv4$a(wv4 wv4Var, z50 z50Var) {
        this.b = wv4Var;
        this.a = z50Var;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        if (this.a.b()) {
            return;
        }
        int iF = ((o70) this.a.a().get(0)).f();
        boolean z = th instanceof m62;
        wv4 wv4Var = this.b;
        if (z) {
            wv4Var.c.j(sv4$a.c(iF, (m62) th));
        } else {
            wv4Var.c.j(sv4$a.c(iF, new m62(2, "Failed to submit capture request", th)));
        }
        this.b.b.c();
    }

    public void b(Void r1) {
        this.b.b.c();
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Void) obj);
    }
}
