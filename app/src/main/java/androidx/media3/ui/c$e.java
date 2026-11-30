package androidx.media3.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import defpackage.ku3;
import defpackage.t14;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c$e extends RecyclerView$h {
    public final String[] d;
    public final float[] e;
    public int f;
    public final /* synthetic */ c g;

    public c$e(c cVar, String[] strArr, float[] fArr) {
        this.g = cVar;
        this.d = strArr;
        this.e = fArr;
    }

    public static /* synthetic */ void z(c$e c_e, int i, View view) {
        if (i != c_e.f) {
            c.N(c_e.g, c_e.e[i]);
        }
        c.O(c_e.g).dismiss();
    }

    public String A() {
        return this.d[this.f];
    }

    public void B(c$i c_i, int i) {
        String[] strArr = this.d;
        if (i < strArr.length) {
            c_i.u.setText(strArr[i]);
        }
        if (i == this.f) {
            c_i.a.setSelected(true);
            c_i.v.setVisibility(0);
        } else {
            c_i.a.setSelected(false);
            c_i.v.setVisibility(4);
        }
        c_i.a.setOnClickListener(new ku3(this, i));
    }

    public c$i C(ViewGroup viewGroup, int i) {
        return new c$i(LayoutInflater.from(this.g.getContext()).inflate(t14.e, viewGroup, false));
    }

    public void D(float f) {
        int i = 0;
        float f2 = Float.MAX_VALUE;
        int i2 = 0;
        while (true) {
            float[] fArr = this.e;
            if (i >= fArr.length) {
                this.f = i2;
                return;
            }
            float fAbs = Math.abs(f - fArr[i]);
            if (fAbs < f2) {
                i2 = i;
                f2 = fAbs;
            }
            i++;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public int g() {
        return this.d.length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        B((c$i) recyclerView$f0, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return C(viewGroup, i);
    }
}
