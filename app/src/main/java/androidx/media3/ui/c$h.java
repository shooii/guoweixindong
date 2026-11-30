package androidx.media3.ui;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import androidx.recyclerview.widget.RecyclerView$q;
import defpackage.t14;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$h extends RecyclerView$h {
    public final String[] d;
    public final String[] e;
    public final Drawable[] f;
    public final /* synthetic */ c g;

    public c$h(c cVar, String[] strArr, Drawable[] drawableArr) {
        this.g = cVar;
        this.d = strArr;
        this.e = new String[strArr.length];
        this.f = drawableArr;
    }

    public void A(c$g c_g, int i) {
        if (D(i)) {
            c_g.a.setLayoutParams(new RecyclerView$q(-1, -2));
        } else {
            c_g.a.setLayoutParams(new RecyclerView$q(0, 0));
        }
        c$g.O(c_g).setText(this.d[i]);
        if (this.e[i] == null) {
            c$g.P(c_g).setVisibility(8);
        } else {
            c$g.P(c_g).setText(this.e[i]);
        }
        if (this.f[i] == null) {
            c$g.Q(c_g).setVisibility(8);
        } else {
            c$g.Q(c_g).setImageDrawable(this.f[i]);
        }
    }

    public c$g B(ViewGroup viewGroup, int i) {
        return new c$g(this.g, LayoutInflater.from(this.g.getContext()).inflate(t14.d, viewGroup, false));
    }

    public void C(int i, String str) {
        this.e[i] = str;
    }

    public final boolean D(int i) {
        if (c.j(this.g) == null) {
            return false;
        }
        if (i == 0) {
            return c.j(this.g).p(13);
        }
        if (i != 1) {
            return true;
        }
        return c.j(this.g).p(30) && c.j(this.g).p(29);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public int g() {
        return this.d.length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public long h(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        A((c$g) recyclerView$f0, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return B(viewGroup, i);
    }

    public boolean z() {
        return D(1) || D(0);
    }
}
