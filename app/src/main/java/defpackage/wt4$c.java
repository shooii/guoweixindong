package defpackage;

import android.view.Surface;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wt4$c implements kw1 {
    public final /* synthetic */ yl2 a;
    public final /* synthetic */ iy$a b;
    public final /* synthetic */ String c;
    public final /* synthetic */ wt4 d;

    public wt4$c(wt4 wt4Var, yl2 yl2Var, iy$a iy_a, String str) {
        this.d = wt4Var;
        this.a = yl2Var;
        this.b = iy_a;
        this.c = str;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        boolean z = th instanceof CancellationException;
        iy$a iy_a = this.b;
        if (!z) {
            iy_a.c(null);
            return;
        }
        hw3.i(iy_a.f(new wt4$f(this.c + " cancelled.", th)));
    }

    public void b(Surface surface) {
        vw1.t(this.a, this.b);
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Surface) obj);
    }
}
