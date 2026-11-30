package androidx.media3.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import com.google.common.collect.p;
import defpackage.d25;
import defpackage.fu3;
import defpackage.j25;
import defpackage.nu3;
import defpackage.t14;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c$l extends RecyclerView$h {
    public List d = new ArrayList();
    public final /* synthetic */ c e;

    public c$l(c cVar) {
        this.e = cVar;
    }

    public static /* synthetic */ void z(c$l c_l, fu3 fu3Var, d25 d25Var, c$k c_k, View view) {
        c_l.getClass();
        if (fu3Var.p(29)) {
            fu3Var.g(fu3Var.u().a().Q(new j25(d25Var, p.of(Integer.valueOf(c_k.b)))).U(c_k.a.c(), false).J());
            c_l.E(c_k.c);
            c.O(c_l.e).dismiss();
        }
    }

    public void A() {
        this.d = Collections.EMPTY_LIST;
    }

    public void B(c$i c_i, int i) {
        fu3 fu3VarJ = c.j(this.e);
        if (fu3VarJ == null) {
            return;
        }
        if (i == 0) {
            C(c_i);
            return;
        }
        c$k c_k = (c$k) this.d.get(i - 1);
        d25 d25VarA = c_k.a.a();
        boolean z = fu3VarJ.u().H.get(d25VarA) != null && c_k.a();
        c_i.u.setText(c_k.c);
        c_i.v.setVisibility(z ? 0 : 4);
        c_i.a.setOnClickListener(new nu3(this, fu3VarJ, d25VarA, c_k));
    }

    public abstract void C(c$i c_i);

    public c$i D(ViewGroup viewGroup, int i) {
        return new c$i(LayoutInflater.from(this.e.getContext()).inflate(t14.e, viewGroup, false));
    }

    public abstract void E(String str);

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public int g() {
        if (this.d.isEmpty()) {
            return 0;
        }
        return this.d.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        B((c$i) recyclerView$f0, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return D(viewGroup, i);
    }
}
