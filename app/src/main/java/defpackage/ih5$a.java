package defpackage;

import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ih5$a extends ih5$e {
    public final Window a;
    public final vj4 b;

    public ih5$a(Window window, vj4 vj4Var) {
        this.a = window;
        this.b = vj4Var;
    }

    public void c(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public void d(int i) {
        this.a.addFlags(i);
    }

    public void e(int i) {
        View decorView = this.a.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    public void f(int i) {
        this.a.clearFlags(i);
    }
}
