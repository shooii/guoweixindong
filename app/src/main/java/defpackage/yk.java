package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import androidx.recyclerview.widget.RecyclerView$q;
import com.bumptech.glide.a;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$mipmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class yk extends RecyclerView$h {
    public Context d;
    public final List e = new ArrayList();
    public int f;
    public yk$a g;

    public yk(Context context) {
        this.d = context;
        this.f = (context.getResources().getDisplayMetrics().widthPixels - (g85.e(20) * 2)) / 3;
    }

    private /* synthetic */ void B(int i, View view) {
        yk$a yk_a = this.g;
        if (yk_a != null) {
            yk_a.a(i);
        }
    }

    public static /* synthetic */ void z(yk ykVar, int i, View view) {
        ykVar.B(i, view);
    }

    public void A(List list) {
        this.e.addAll(list);
    }

    public void C(yk$b yk_b, int i) {
        try {
            a.v(this.d).s((String) this.e.get(i)).h(R$mipmap.g0).y0(yk_b.u);
            yk_b.u.setOnClickListener(new xk(this, i));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public yk$b D(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(this.d).inflate(R$layout.H0, viewGroup, false);
        int i2 = this.f;
        viewInflate.setLayoutParams(new RecyclerView$q(i2, i2));
        return new yk$b(this, viewInflate);
    }

    public void E(yk$a yk_a) {
        this.g = yk_a;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        C((yk$b) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return D(viewGroup, i);
    }
}
