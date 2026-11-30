package defpackage;

import android.os.Build$VERSION;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ih5 {
    public final ih5$e a;

    public ih5(Window window, View view) {
        vj4 vj4Var = new vj4(view);
        if (Build$VERSION.SDK_INT >= 30) {
            this.a = new ih5$d(window, this, vj4Var);
        } else {
            this.a = new ih5$c(window, vj4Var);
        }
    }

    public void a(boolean z) {
        this.a.a(z);
    }

    public void b(boolean z) {
        this.a.b(z);
    }
}
