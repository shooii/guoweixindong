package defpackage;

import android.view.Window$Callback;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ob$t implements i$a {
    public final /* synthetic */ ob a;

    public ob$t(ob obVar) {
        this.a = obVar;
    }

    @Override // androidx.appcompat.view.menu.i$a
    public void b(e eVar, boolean z) {
        e eVarD = eVar.D();
        boolean z2 = eVarD != eVar;
        ob obVar = this.a;
        if (z2) {
            eVar = eVarD;
        }
        ob$s ob_sK0 = obVar.k0(eVar);
        if (ob_sK0 != null) {
            ob obVar2 = this.a;
            if (!z2) {
                obVar2.a0(ob_sK0, z);
            } else {
                obVar2.W(ob_sK0.a, ob_sK0, eVarD);
                this.a.a0(ob_sK0, true);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.i$a
    public boolean c(e eVar) {
        Window$Callback window$CallbackT0;
        if (eVar != eVar.D()) {
            return true;
        }
        ob obVar = this.a;
        if (!obVar.G || (window$CallbackT0 = obVar.t0()) == null || this.a.R) {
            return true;
        }
        window$CallbackT0.onMenuOpened(108, eVar);
        return true;
    }
}
