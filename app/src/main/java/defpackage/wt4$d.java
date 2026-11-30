package defpackage;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wt4$d implements kw1 {
    public final /* synthetic */ yj0 a;
    public final /* synthetic */ Surface b;
    public final /* synthetic */ wt4 c;

    public wt4$d(wt4 wt4Var, yj0 yj0Var, Surface surface) {
        this.c = wt4Var;
        this.a = yj0Var;
        this.b = surface;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        hw3.j(th instanceof wt4$f, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th);
        this.a.accept(wt4$g.c(1, this.b));
    }

    public void b(Void r2) {
        this.a.accept(wt4$g.c(0, this.b));
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Void) obj);
    }
}
