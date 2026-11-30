package defpackage;

import android.view.Window$Callback;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ob$f implements i$a {
    public final /* synthetic */ ob a;

    public ob$f(ob obVar) {
        this.a = obVar;
    }

    @Override // androidx.appcompat.view.menu.i$a
    public void b(e eVar, boolean z) {
        this.a.X(eVar);
    }

    @Override // androidx.appcompat.view.menu.i$a
    public boolean c(e eVar) {
        Window$Callback window$CallbackT0 = this.a.t0();
        if (window$CallbackT0 == null) {
            return true;
        }
        window$CallbackT0.onMenuOpened(108, eVar);
        return true;
    }
}
