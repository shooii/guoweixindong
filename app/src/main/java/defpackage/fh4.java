package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$drawable;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.SherpaModelInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class fh4 extends RecyclerView$h {
    public Context d;
    public fh4$b f;
    public final List e = new ArrayList();
    public int g = -1;

    public fh4(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ fh4$b A(fh4 fh4Var) {
        return fh4Var.f;
    }

    public static /* bridge */ /* synthetic */ List z(fh4 fh4Var) {
        return fh4Var.e;
    }

    public void B(List list) {
        this.e.clear();
        this.e.addAll(list);
    }

    public void C(fh4$a fh4_a, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        SherpaModelInfo sherpaModelInfo = (SherpaModelInfo) this.e.get(i);
        fh4_a.u.setText(sherpaModelInfo.getName());
        fh4_a.v.setText(sherpaModelInfo.getPath());
        if (this.e.size() == 1) {
            ((RecyclerView$f0) fh4_a).a.setBackground(this.d.getDrawable(this.g == i ? R$drawable.z : R$drawable.y));
        } else {
            int i2 = this.g;
            int i3 = i2 == i ? R$drawable.t : R$drawable.s;
            int i4 = i2 == i ? R$drawable.x : R$drawable.w;
            int i5 = i2 == i ? R$drawable.v : R$drawable.u;
            Context context = this.d;
            if (i != 0) {
                i3 = i == this.e.size() - 1 ? i4 : i5;
            }
            ((RecyclerView$f0) fh4_a).a.setBackground(context.getDrawable(i3));
        }
        fh4_a.u.setTextColor(this.d.getColor(this.g == i ? R$color.i : R$color.p));
        fh4_a.v.setTextColor(this.d.getColor(this.g == i ? R$color.i : R$color.p));
    }

    public fh4$a D(ViewGroup viewGroup, int i) {
        return new fh4$a(this, LayoutInflater.from(this.d).inflate(R$layout.a1, viewGroup, false));
    }

    public void E(fh4$b fh4_b) {
        this.f = fh4_b;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        C((fh4$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return D(viewGroup, i);
    }
}
