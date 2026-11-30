package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dd5$a extends d35 {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ View c;
    public final /* synthetic */ dd5 d;

    public dd5$a(dd5 dd5Var, ViewGroup viewGroup, View view, View view2) {
        this.d = dd5Var;
        this.a = viewGroup;
        this.b = view;
        this.c = view2;
    }

    @Override // defpackage.a35$f
    public void b(a35 a35Var) {
        this.c.setTag(d14.a, null);
        fb5.a(this.a).d(this.b);
        a35Var.O(this);
    }

    @Override // defpackage.d35, defpackage.a35$f
    public void d(a35 a35Var) {
        if (this.b.getParent() == null) {
            fb5.a(this.a).c(this.b);
        } else {
            this.d.cancel();
        }
    }

    @Override // defpackage.d35, defpackage.a35$f
    public void e(a35 a35Var) {
        fb5.a(this.a).d(this.b);
    }
}
