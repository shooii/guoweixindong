package defpackage;

import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h61 extends g61 {
    @Override // defpackage.f61, defpackage.k61
    public void a(fv4 fv4Var, fv4 fv4Var2, Window window, View view, boolean z, boolean z2) {
        fv4Var.getClass();
        fv4Var2.getClass();
        window.getClass();
        view.getClass();
        bh5.b(window, false);
        window.setStatusBarColor(fv4Var.d(z));
        window.setNavigationBarColor(fv4Var2.d(z2));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(fv4Var2.b() == 0);
        ih5 ih5Var = new ih5(window, view);
        ih5Var.b(!z);
        ih5Var.a(!z2);
    }
}
