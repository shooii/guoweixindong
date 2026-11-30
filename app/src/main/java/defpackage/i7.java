package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class i7 extends RecyclerView$h {
    public Context d;
    public List e = new ArrayList();
    public i7$b f;
    public float g;

    public i7(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ i7$b A(i7 i7Var) {
        return i7Var.f;
    }

    public static /* bridge */ /* synthetic */ float B(i7 i7Var) {
        return i7Var.g;
    }

    public static /* bridge */ /* synthetic */ void C(i7 i7Var, float f) {
        i7Var.g = f;
    }

    public static /* bridge */ /* synthetic */ void D(i7 i7Var, i7$a i7_a, float f) {
        i7Var.H(i7_a, f);
    }

    public static /* bridge */ /* synthetic */ List z(i7 i7Var) {
        return i7Var.e;
    }

    public void E(List list) {
        this.e = list;
    }

    public void F(i7$a i7_a, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        AiMeetingModel aiMeetingModel = (AiMeetingModel) this.e.get(i);
        i7_a.w.setText(aiMeetingModel.getTitle());
        i7_a.x.setText(aiMeetingModel.getContent().trim());
        i7_a.y.setText(g85.c.format(Long.valueOf(aiMeetingModel.getTime())));
        if (TextUtils.isEmpty(aiMeetingModel.getLocation())) {
            return;
        }
        i7_a.A.setVisibility(0);
        i7_a.z.setText(aiMeetingModel.getLocation());
    }

    public i7$a G(ViewGroup viewGroup, int i) {
        return new i7$a(this, LayoutInflater.from(this.d).inflate(R$layout.c1, viewGroup, false));
    }

    public final void H(i7$a i7_a, float f) {
        if (Math.abs(f) > i7_a.v.getWidth() / 2) {
            float f2 = f > 0.0f ? -i7_a.v.getWidth() : 0.0f;
            i7_a.u.animate().translationX(f2).setDuration(200L).start();
            i7_a.v.animate().translationX(f2).setDuration(200L).start();
        }
    }

    public void I(i7$b i7_b) {
        this.f = i7_b;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        F((i7$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return G(viewGroup, i);
    }
}
