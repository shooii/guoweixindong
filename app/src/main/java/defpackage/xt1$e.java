package defpackage;

import android.os.Handler;
import androidx.lifecycle.g$a;
import androidx.lifecycle.i;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xt1$e implements i {
    public final /* synthetic */ Handler a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ xt1 c;

    public xt1$e(xt1 xt1Var, Handler handler, Runnable runnable) {
        this.c = xt1Var;
        this.a = handler;
        this.b = runnable;
    }

    @Override // androidx.lifecycle.i
    public void e(uk2 uk2Var, g$a g_a) {
        if (g_a == g$a.ON_DESTROY) {
            this.a.removeCallbacks(this.b);
            uk2Var.getLifecycle().c(this);
        }
    }
}
