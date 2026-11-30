package androidx.media3.ui;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView$f0;
import defpackage.c24;
import defpackage.mu3;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c$j extends c$l {
    public final /* synthetic */ c f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c$j(c cVar) {
        super(cVar);
        this.f = cVar;
    }

    public static /* synthetic */ void F(c$j c_j, View view) {
        if (c.j(c_j.f) == null || !c.j(c_j.f).p(29)) {
            return;
        }
        c.j(c_j.f).g(c.j(c_j.f).u().a().K(3).P(-3).R(null).T(0).J());
        c.O(c_j.f).dismiss();
    }

    @Override // androidx.media3.ui.c$l
    public void B(c$i c_i, int i) {
        super.B(c_i, i);
        if (i > 0) {
            c_i.v.setVisibility(((c$k) this.d.get(i + (-1))).a() ? 0 : 4);
        }
    }

    @Override // androidx.media3.ui.c$l
    public void C(c$i c_i) {
        boolean z;
        c_i.u.setText(c24.x);
        int i = 0;
        while (true) {
            if (i >= this.d.size()) {
                z = true;
                break;
            } else {
                if (((c$k) this.d.get(i)).a()) {
                    z = false;
                    break;
                }
                i++;
            }
        }
        c_i.v.setVisibility(z ? 0 : 4);
        c_i.a.setOnClickListener(new mu3(this));
    }

    public void G(List list) {
        boolean z = false;
        for (int i = 0; i < list.size(); i++) {
            if (((c$k) list.get(i)).a()) {
                z = true;
                break;
            }
        }
        if (c.K(this.f) != null) {
            ImageView imageViewK = c.K(this.f);
            c cVar = this.f;
            imageViewK.setImageDrawable(z ? c.P(cVar) : c.R(cVar));
            ImageView imageViewK2 = c.K(this.f);
            c cVar2 = this.f;
            imageViewK2.setContentDescription(z ? c.S(cVar2) : c.T(cVar2));
        }
        this.d = list;
    }

    @Override // androidx.media3.ui.c$l, androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        B((c$i) recyclerView$f0, i);
    }

    public /* synthetic */ c$j(c cVar, c$a c_a) {
        this(cVar);
    }

    @Override // androidx.media3.ui.c$l
    public void E(String str) {
    }
}
