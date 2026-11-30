package androidx.appcompat.widget;

import android.view.MenuItem;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.e$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Toolbar$c implements e$a {
    public final /* synthetic */ Toolbar a;

    public Toolbar$c(Toolbar toolbar) {
        this.a = toolbar;
    }

    @Override // androidx.appcompat.view.menu.e$a
    public boolean a(e eVar, MenuItem menuItem) {
        e$a e_a = this.a.N;
        return e_a != null && e_a.a(eVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e$a
    public void b(e eVar) {
        if (!this.a.a.F()) {
            this.a.G.e(eVar);
        }
        e$a e_a = this.a.N;
        if (e_a != null) {
            e_a.b(eVar);
        }
    }
}
