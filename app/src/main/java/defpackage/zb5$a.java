package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zb5$a extends bc5 {
    public boolean a = false;
    public int b = 0;
    public final /* synthetic */ zb5 c;

    public zb5$a(zb5 zb5Var) {
        this.c = zb5Var;
    }

    @Override // defpackage.ac5
    public void b(View view) {
        int i = this.b + 1;
        this.b = i;
        if (i == this.c.a.size()) {
            ac5 ac5Var = this.c.d;
            if (ac5Var != null) {
                ac5Var.b(null);
            }
            d();
        }
    }

    @Override // defpackage.bc5, defpackage.ac5
    public void c(View view) {
        if (this.a) {
            return;
        }
        this.a = true;
        ac5 ac5Var = this.c.d;
        if (ac5Var != null) {
            ac5Var.c(null);
        }
    }

    public void d() {
        this.b = 0;
        this.a = false;
        this.c.b();
    }
}
