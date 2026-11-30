package androidx.appcompat.widget;

import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Toolbar$a implements ActionMenuView$e {
    public final /* synthetic */ Toolbar a;

    public Toolbar$a(Toolbar toolbar) {
        this.a = toolbar;
    }

    @Override // androidx.appcompat.widget.ActionMenuView$e
    public boolean onMenuItemClick(MenuItem menuItem) {
        if (this.a.G.d(menuItem)) {
            return true;
        }
        this.a.getClass();
        return false;
    }
}
