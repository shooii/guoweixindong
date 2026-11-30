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
public class bj2 extends RecyclerView$h {
    public Context d;
    public List e;
    public bj2$b f;
    public int g = -1;

    public bj2(Context context, List list) {
        this.d = context;
        this.e = list;
    }

    public static /* bridge */ /* synthetic */ bj2$b A(bj2 bj2Var) {
        return bj2Var.f;
    }

    public static /* bridge */ /* synthetic */ List z(bj2 bj2Var) {
        return bj2Var.e;
    }

    public void B(List list) {
        this.e = list;
    }

    public void C(bj2$a bj2_a, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        cj2 cj2Var = (cj2) this.e.get(i);
        bj2_a.u.setText(cj2Var.getName());
        bj2_a.v.setText(cj2Var.getEnName());
        if (this.e.size() == 1) {
            ((RecyclerView$f0) bj2_a).a.setBackground(this.d.getDrawable(this.g == i ? R$drawable.z : R$drawable.y));
        } else {
            int i2 = this.g;
            int i3 = i2 == i ? R$drawable.t : R$drawable.s;
            int i4 = i2 == i ? R$drawable.x : R$drawable.w;
            int i5 = i2 == i ? R$drawable.v : R$drawable.u;
            Context context = this.d;
            if (i != 0) {
                i3 = i == this.e.size() - 1 ? i4 : i5;
            }
            ((RecyclerView$f0) bj2_a).a.setBackground(context.getDrawable(i3));
        }
        bj2_a.u.setTextColor(this.d.getColor(this.g == i ? R$color.i : R$color.p));
        bj2_a.v.setTextColor(this.d.getColor(this.g == i ? R$color.i : R$color.p));
    }

    public bj2$a D(ViewGroup viewGroup, int i) {
        return new bj2$a(this, LayoutInflater.from(this.d).inflate(R$layout.a1, viewGroup, false));
    }

    public void E(int i) {
        this.g = i;
    }

    public void F(bj2$b bj2_b) {
        this.f = bj2_b;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        C((bj2$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return D(viewGroup, i);
    }
}
