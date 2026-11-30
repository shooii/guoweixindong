package defpackage;

import android.view.MenuItem;
import android.view.MenuItem$OnMenuItemClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yw2$e implements MenuItem$OnMenuItemClickListener {
    public final MenuItem$OnMenuItemClickListener a;
    public final /* synthetic */ yw2 b;

    public yw2$e(yw2 yw2Var, MenuItem$OnMenuItemClickListener menuItem$OnMenuItemClickListener) {
        this.b = yw2Var;
        this.a = menuItem$OnMenuItemClickListener;
    }

    @Override // android.view.MenuItem$OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        return this.a.onMenuItemClick(this.b.c(menuItem));
    }
}
