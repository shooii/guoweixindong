package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ih5$d extends ih5$e {
    public final ih5 a;
    public final WindowInsetsController b;
    public final vj4 c;
    public final sh4 d;
    public Window e;

    public ih5$d(WindowInsetsController windowInsetsController, ih5 ih5Var, vj4 vj4Var) {
        this.d = new sh4();
        this.b = windowInsetsController;
        this.a = ih5Var;
        this.c = vj4Var;
    }

    @Override // defpackage.ih5$e
    public void a(boolean z) {
        Window window = this.e;
        if (z) {
            if (window != null) {
                c(16);
            }
            this.b.setSystemBarsAppearance(16, 16);
        } else {
            if (window != null) {
                d(16);
            }
            this.b.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // defpackage.ih5$e
    public void b(boolean z) {
        Window window = this.e;
        if (z) {
            if (window != null) {
                c(8192);
            }
            this.b.setSystemBarsAppearance(8, 8);
        } else {
            if (window != null) {
                d(8192);
            }
            this.b.setSystemBarsAppearance(0, 8);
        }
    }

    public void c(int i) {
        View decorView = this.e.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public void d(int i) {
        View decorView = this.e.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    public ih5$d(Window window, ih5 ih5Var, vj4 vj4Var) {
        this(window.getInsetsController(), ih5Var, vj4Var);
        this.e = window;
    }
}
