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
public class ye4 extends RecyclerView$h {
    public Context d;
    public List e;
    public String f = "";
    public int g = -1;

    public ye4(Context context, List list) {
        this.d = context;
        this.e = list;
    }

    public static /* bridge */ /* synthetic */ void A(ye4 ye4Var, String str) {
        ye4Var.f = str;
    }

    public static /* bridge */ /* synthetic */ List z(ye4 ye4Var) {
        return ye4Var.e;
    }

    public void B(List list) {
        this.e = list;
    }

    public String C() {
        return this.f;
    }

    public void D(ye4$a ye4_a, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        cj2 cj2Var = (cj2) this.e.get(i);
        ye4_a.u.setText(cj2Var.getName());
        ((RecyclerView$f0) ye4_a).a.setBackground(this.d.getDrawable(this.f.equals(cj2Var.getSpeechCode()) ? R$drawable.z : R$drawable.r));
        ye4_a.u.setTextColor(this.d.getColor(this.f.equals(cj2Var.getSpeechCode()) ? R$color.i : R$color.p));
    }

    public ye4$a E(ViewGroup viewGroup, int i) {
        return new ye4$a(this, LayoutInflater.from(this.d).inflate(R$layout.b1, viewGroup, false));
    }

    public void F(String str) {
        this.f = str;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        D((ye4$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return E(viewGroup, i);
    }
}
