package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class oz4 extends RecyclerView$h {
    public Context d;
    public List e;
    public int f = -1;
    public Integer g = 0;

    public oz4(Context context, List list) {
        this.d = context;
        this.e = list;
    }

    public static /* bridge */ /* synthetic */ int A(oz4 oz4Var) {
        return oz4Var.f;
    }

    public static /* bridge */ /* synthetic */ List B(oz4 oz4Var) {
        return oz4Var.e;
    }

    public static /* bridge */ /* synthetic */ void C(oz4 oz4Var, int i) {
        oz4Var.f = i;
    }

    public static /* synthetic */ void z(oz4 oz4Var, oz4$a oz4_a, int i, Integer num) {
        oz4Var.D(oz4_a, i, num);
    }

    public final /* synthetic */ void D(oz4$a oz4_a, int i, Integer num) {
        if (num == null) {
            oz4_a.v.setText("");
        } else if (i == this.f) {
            oz4_a.v.setText(g85.f(num.intValue()));
        }
    }

    public void E(oz4$a oz4_a, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        int iIntValue = ((Integer) this.e.get(i)).intValue();
        oz4_a.u.setText(iIntValue + " " + this.d.getString(R$string.R0));
        xg4.f().v().h(((RecyclerView$f0) oz4_a).a.getContext(), new mz4(this, oz4_a, i));
        int i2 = this.f;
        ImageView imageView = oz4_a.w;
        if (i2 == i) {
            imageView.setVisibility(0);
            oz4_a.v.setVisibility(0);
        } else {
            imageView.setVisibility(8);
            oz4_a.v.setVisibility(8);
            oz4_a.v.setText("");
        }
    }

    public oz4$a F(ViewGroup viewGroup, int i) {
        return new oz4$a(this, LayoutInflater.from(this.d).inflate(R$layout.e1, viewGroup, false));
    }

    public void G(int i) {
        this.f = i;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        E((oz4$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return F(viewGroup, i);
    }
}
