package androidx.appcompat.widget;

import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i$a;
import androidx.appcompat.view.menu.l;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$f implements i$a {
    public final /* synthetic */ a a;

    public a$f(a aVar) {
        this.a = aVar;
    }

    @Override // androidx.appcompat.view.menu.i$a
    public void b(e eVar, boolean z) {
        if (eVar instanceof l) {
            eVar.D().e(false);
        }
        i$a i_aM = this.a.m();
        if (i_aM != null) {
            i_aM.b(eVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.i$a
    public boolean c(e eVar) {
        if (eVar == a.u(this.a)) {
            return false;
        }
        this.a.D = ((l) eVar).getItem().getItemId();
        i$a i_aM = this.a.m();
        if (i_aM != null) {
            return i_aM.c(eVar);
        }
        return false;
    }
}
