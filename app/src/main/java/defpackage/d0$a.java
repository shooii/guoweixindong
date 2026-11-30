package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d0$a implements ac5 {
    public boolean a = false;
    public int b;
    public final /* synthetic */ d0 c;

    public d0$a(d0 d0Var) {
        this.c = d0Var;
    }

    @Override // defpackage.ac5
    public void a(View view) {
        this.a = true;
    }

    @Override // defpackage.ac5
    public void b(View view) {
        if (this.a) {
            return;
        }
        d0 d0Var = this.c;
        d0Var.f = null;
        d0.b(d0Var, this.b);
    }

    @Override // defpackage.ac5
    public void c(View view) {
        d0.a(this.c, 0);
        this.a = false;
    }

    public d0$a d(yb5 yb5Var, int i) {
        this.c.f = yb5Var;
        this.b = i;
        return this;
    }
}
