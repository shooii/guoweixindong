package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class cb2 extends RecyclerView$h {
    public Context d;
    public List e = new ArrayList();
    public cb2$a f;
    public float g;

    public cb2(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ cb2$a A(cb2 cb2Var) {
        return cb2Var.f;
    }

    public static /* bridge */ /* synthetic */ float B(cb2 cb2Var) {
        return cb2Var.g;
    }

    public static /* bridge */ /* synthetic */ void C(cb2 cb2Var, float f) {
        cb2Var.g = f;
    }

    public static /* bridge */ /* synthetic */ void D(cb2 cb2Var, cb2$b cb2_b, float f) {
        cb2Var.H(cb2_b, f);
    }

    public static /* bridge */ /* synthetic */ List z(cb2 cb2Var) {
        return cb2Var.e;
    }

    public void E(List list) {
        this.e = list;
    }

    public void F(cb2$b cb2_b, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        InterpretationModel interpretationModel = (InterpretationModel) this.e.get(i);
        cb2_b.w.setText(interpretationModel.getLocation());
        cb2_b.x.setText(interpretationModel.getOriginText());
        cb2_b.y.setText(g85.c.format(Long.valueOf(interpretationModel.getRecordTime())));
    }

    public cb2$b G(ViewGroup viewGroup, int i) {
        return new cb2$b(this, LayoutInflater.from(this.d).inflate(R$layout.c1, viewGroup, false));
    }

    public final void H(cb2$b cb2_b, float f) {
        if (Math.abs(f) > cb2_b.v.getWidth() / 2) {
            float f2 = f > 0.0f ? -cb2_b.v.getWidth() : 0.0f;
            cb2_b.u.animate().translationX(f2).setDuration(200L).start();
            cb2_b.v.animate().translationX(f2).setDuration(200L).start();
        }
    }

    public void I(cb2$a cb2_a) {
        this.f = cb2_a;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        F((cb2$b) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return G(viewGroup, i);
    }
}
