package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p90$j extends d35 {
    public boolean a = false;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ p90 c;

    public p90$j(p90 p90Var, ViewGroup viewGroup) {
        this.c = p90Var;
        this.b = viewGroup;
    }

    @Override // defpackage.a35$f
    public void b(a35 a35Var) {
        if (!this.a) {
            fb5.b(this.b, false);
        }
        a35Var.O(this);
    }

    @Override // defpackage.d35, defpackage.a35$f
    public void c(a35 a35Var) {
        fb5.b(this.b, false);
        this.a = true;
    }

    @Override // defpackage.d35, defpackage.a35$f
    public void d(a35 a35Var) {
        fb5.b(this.b, true);
    }

    @Override // defpackage.d35, defpackage.a35$f
    public void e(a35 a35Var) {
        fb5.b(this.b, false);
    }
}
