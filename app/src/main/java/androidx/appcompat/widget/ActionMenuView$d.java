package androidx.appcompat.widget;

import android.view.MenuItem;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.e$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActionMenuView$d implements e$a {
    public final /* synthetic */ ActionMenuView a;

    public ActionMenuView$d(ActionMenuView actionMenuView) {
        this.a = actionMenuView;
    }

    @Override // androidx.appcompat.view.menu.e$a
    public boolean a(e eVar, MenuItem menuItem) {
        ActionMenuView$e actionMenuView$e = this.a.A;
        return actionMenuView$e != null && actionMenuView$e.onMenuItemClick(menuItem);
    }

    @Override // androidx.appcompat.view.menu.e$a
    public void b(e eVar) {
        e$a e_a = this.a.v;
        if (e_a != null) {
            e_a.b(eVar);
        }
    }
}
