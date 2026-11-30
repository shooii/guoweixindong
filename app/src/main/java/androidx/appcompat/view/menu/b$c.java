package androidx.appcompat.view.menu;

import android.os.SystemClock;
import android.view.MenuItem;
import defpackage.xw2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$c implements xw2 {
    public final /* synthetic */ b a;

    public b$c(b bVar) {
        this.a = bVar;
    }

    @Override // defpackage.xw2
    public void c(e eVar, MenuItem menuItem) {
        this.a.g.removeCallbacksAndMessages(null);
        int size = this.a.i.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (eVar == ((b$d) this.a.i.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        this.a.g.postAtTime(new b$c$a(this, i2 < this.a.i.size() ? (b$d) this.a.i.get(i2) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // defpackage.xw2
    public void n(e eVar, MenuItem menuItem) {
        this.a.g.removeCallbacksAndMessages(eVar);
    }
}
