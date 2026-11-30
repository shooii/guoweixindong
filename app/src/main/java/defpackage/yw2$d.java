package defpackage;

import android.view.MenuItem;
import android.view.MenuItem$OnActionExpandListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yw2$d implements MenuItem$OnActionExpandListener {
    public final MenuItem$OnActionExpandListener a;
    public final /* synthetic */ yw2 b;

    public yw2$d(yw2 yw2Var, MenuItem$OnActionExpandListener menuItem$OnActionExpandListener) {
        this.b = yw2Var;
        this.a = menuItem$OnActionExpandListener;
    }

    @Override // android.view.MenuItem$OnActionExpandListener
    public boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.a.onMenuItemActionCollapse(this.b.c(menuItem));
    }

    @Override // android.view.MenuItem$OnActionExpandListener
    public boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.a.onMenuItemActionExpand(this.b.c(menuItem));
    }
}
