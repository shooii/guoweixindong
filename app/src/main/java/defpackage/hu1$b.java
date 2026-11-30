package defpackage;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hu1$b implements a35$f {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ hu1 c;

    public hu1$b(hu1 hu1Var, View view, ArrayList arrayList) {
        this.c = hu1Var;
        this.a = view;
        this.b = arrayList;
    }

    @Override // defpackage.a35$f
    public void a(a35 a35Var) {
        a35Var.O(this);
        a35Var.a(this);
    }

    @Override // defpackage.a35$f
    public void b(a35 a35Var) {
        a35Var.O(this);
        this.a.setVisibility(8);
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            ((View) this.b.get(i)).setVisibility(0);
        }
    }

    @Override // defpackage.a35$f
    public void c(a35 a35Var) {
    }

    @Override // defpackage.a35$f
    public void d(a35 a35Var) {
    }

    @Override // defpackage.a35$f
    public void e(a35 a35Var) {
    }
}
