package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$drawable;
import net.bitdynamic.bitdynamicapp.R$layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class k52 extends RecyclerView$h {
    public Context d;
    public List e;
    public k52$c f;
    public int g = -1;

    public k52(Context context, List list) {
        this.d = context;
        this.e = list;
    }

    public static /* bridge */ /* synthetic */ k52$c A(k52 k52Var) {
        return k52Var.f;
    }

    public static /* bridge */ /* synthetic */ List z(k52 k52Var) {
        return k52Var.e;
    }

    public void B(k52$b k52_b, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        k52$a k52_a = (k52$a) this.e.get(i);
        k52_b.u.setText(k52_a.b);
        int i2 = this.g;
        int i3 = k52_a.a;
        int i4 = i2 == i3 ? R$drawable.t : R$drawable.s;
        int i5 = i2 == i3 ? R$drawable.x : R$drawable.w;
        int i6 = i2 == i3 ? R$drawable.v : R$drawable.u;
        Context context = this.d;
        if (i != 0) {
            i4 = i == this.e.size() + (-1) ? i5 : i6;
        }
        ((RecyclerView$f0) k52_b).a.setBackground(context.getDrawable(i4));
        k52_b.u.setTextColor(this.d.getColor(this.g == k52_a.a ? R$color.i : R$color.p));
    }

    public k52$b C(ViewGroup viewGroup, int i) {
        return new k52$b(this, LayoutInflater.from(this.d).inflate(R$layout.O0, viewGroup, false));
    }

    public void D(int i) {
        this.g = i;
    }

    public void E(k52$c k52_c) {
        this.f = k52_c;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        B((k52$b) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return C(viewGroup, i);
    }
}
