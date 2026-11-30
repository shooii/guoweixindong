package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import com.bumptech.glide.a;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$drawable;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.AppCategoryModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class cb extends RecyclerView$h {
    public final Context d;
    public cb$b e;
    public List f = new ArrayList();

    public cb(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ cb$b A(cb cbVar) {
        return cbVar.e;
    }

    public static /* bridge */ /* synthetic */ List z(cb cbVar) {
        return cbVar.f;
    }

    public void B(List list) {
        this.f = list;
    }

    public void C(cb$a cb_a, int i) {
        if (i < 0 || i >= this.f.size()) {
            return;
        }
        AppCategoryModel appCategoryModel = (AppCategoryModel) this.f.get(i);
        cb_a.u.setText(appCategoryModel.getName());
        a.v(this.d).s(appCategoryModel.getIcon()).y0(cb_a.v);
        int size = this.f.size() - 1;
        LinearLayout linearLayout = cb_a.w;
        if (i < size) {
            linearLayout.setBackgroundResource(R$drawable.u);
        } else {
            linearLayout.setBackgroundResource(R$drawable.w);
        }
    }

    public cb$a D(ViewGroup viewGroup, int i) {
        return new cb$a(this, LayoutInflater.from(this.d).inflate(R$layout.V0, viewGroup, false));
    }

    public void E(cb$b cb_b) {
        this.e = cb_b;
    }

    public int g() {
        return this.f.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        C((cb$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return D(viewGroup, i);
    }
}
