package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wt4$e implements kw1 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ wt4 b;

    public wt4$e(wt4 wt4Var, Runnable runnable) {
        this.b = wt4Var;
        this.a = runnable;
    }

    public void b(Void r1) {
        this.a.run();
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Void) obj);
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
    }
}
