package androidx.appcompat.view.menu;

import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$c$a implements Runnable {
    public final /* synthetic */ b$d a;
    public final /* synthetic */ MenuItem b;
    public final /* synthetic */ e c;
    public final /* synthetic */ b$c d;

    public b$c$a(b$c b_c, b$d b_d, MenuItem menuItem, e eVar) {
        this.d = b_c;
        this.a = b_d;
        this.b = menuItem;
        this.c = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        b$d b_d = this.a;
        if (b_d != null) {
            this.d.a.A = true;
            b_d.b.e(false);
            this.d.a.A = false;
        }
        if (this.b.isEnabled() && this.b.hasSubMenu()) {
            this.c.L(this.b, 4);
        }
    }
}
