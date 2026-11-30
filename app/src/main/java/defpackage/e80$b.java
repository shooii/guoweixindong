package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e80$b implements kw1 {
    public final /* synthetic */ hy3 a;
    public final /* synthetic */ e80 b;

    public e80$b(e80 e80Var, hy3 hy3Var) {
        this.b = e80Var;
        this.a = hy3Var;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        wy4.b();
        if (this.a == this.b.a) {
            wn2.l("CaptureNode", "request aborted, id=" + this.b.a.e());
            if (e80.g(this.b) != null) {
                e80.g(this.b).i();
            }
            this.b.a = null;
        }
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Void) obj);
    }

    public void b(Void r1) {
    }
}
