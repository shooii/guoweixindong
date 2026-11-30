package defpackage;

import android.view.View;
import androidx.lifecycle.g$a;
import androidx.lifecycle.i;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ws1$g implements i {
    public final /* synthetic */ ws1 a;

    public ws1$g(ws1 ws1Var) {
        this.a = ws1Var;
    }

    @Override // androidx.lifecycle.i
    public void e(uk2 uk2Var, g$a g_a) {
        View view;
        if (g_a != g$a.ON_STOP || (view = this.a.I) == null) {
            return;
        }
        ws1$k.a(view);
    }
}
