package androidx.media3.ui;

import android.view.View;
import defpackage.c24;
import defpackage.f85;
import defpackage.fu3;
import defpackage.ju3;
import defpackage.k25;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c$b extends c$l {
    public final /* synthetic */ c f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c$b(c cVar) {
        super(cVar);
        this.f = cVar;
    }

    public static /* synthetic */ void F(c$b c_b, View view) {
        if (c.j(c_b.f) == null || !c.j(c_b.f).p(29)) {
            return;
        }
        ((fu3) f85.h(c.j(c_b.f))).g(c.j(c_b.f).u().a().K(1).U(1, false).J());
        c.D(c_b.f).C(1, c_b.f.getResources().getString(c24.w));
        c.O(c_b.f).dismiss();
    }

    @Override // androidx.media3.ui.c$l
    public void C(c$i c_i) {
        c_i.u.setText(c24.w);
        c_i.v.setVisibility(G(((fu3) fw3.n(c.j(this.f))).u()) ? 4 : 0);
        c_i.a.setOnClickListener(new ju3(this));
    }

    @Override // androidx.media3.ui.c$l
    public void E(String str) {
        c.D(this.f).C(1, str);
    }

    public final boolean G(k25 k25Var) {
        for (int i = 0; i < this.d.size(); i++) {
            if (k25Var.H.containsKey(((c$k) this.d.get(i)).a.a())) {
                return true;
            }
        }
        return false;
    }

    public void H(List list) {
        this.d = list;
        k25 k25VarU = ((fu3) fw3.n(c.j(this.f))).u();
        if (list.isEmpty()) {
            c.D(this.f).C(1, this.f.getResources().getString(c24.x));
            return;
        }
        if (!G(k25VarU)) {
            c.D(this.f).C(1, this.f.getResources().getString(c24.w));
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            c$k c_k = (c$k) list.get(i);
            if (c_k.a()) {
                c.D(this.f).C(1, c_k.c);
                return;
            }
        }
    }

    public /* synthetic */ c$b(c cVar, c$a c_a) {
        this(cVar);
    }
}
