package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kq3 extends RecyclerView$h {
    public Context d;
    public List e;

    public kq3(Context context, List list) {
        this.d = context;
        this.e = list;
    }

    public kq3$a A(ViewGroup viewGroup, int i) {
        return new kq3$a(this, LayoutInflater.from(this.d).inflate(R$layout.d1, viewGroup, false));
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        z((kq3$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return A(viewGroup, i);
    }

    public void z(kq3$a kq3_a, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        cj2 cj2Var = (cj2) this.e.get(i);
        kq3_a.u.setText(cj2Var.getName());
        kq3_a.v.setText(cj2Var.getEnName());
    }
}
