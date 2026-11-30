package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.DialogueModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ab2 extends RecyclerView$h {
    public Context d;
    public List e;
    public int f = -1;
    public int g = -1;
    public ab2$c h = null;
    public boolean i = true;

    public ab2(Context context, List list) {
        this.d = context;
        this.e = list;
    }

    public static /* bridge */ /* synthetic */ ab2$c A(ab2 ab2Var) {
        return ab2Var.h;
    }

    public static /* bridge */ /* synthetic */ int z(ab2 ab2Var) {
        return ab2Var.g;
    }

    public void B(List list) {
        this.e = list;
    }

    public void C(int i) {
        this.g = i;
        if (i >= 1) {
            m(i - 1);
        }
        m(i);
    }

    public void D(ab2$b ab2_b, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        DialogueModel dialogueModel = (DialogueModel) this.e.get(i);
        ab2_b.u.setText(g85.g(Math.max(dialogueModel.getTime(), 0)));
        int color = this.d.getColor(i == this.e.size() + (-1) ? R$color.o : R$color.r);
        ab2_b.v.setTextColor(color);
        ab2_b.w.setTextColor(color);
        int i2 = this.f;
        if (i2 > 0) {
            ab2_b.v.setTextSize(2, i2);
            ab2_b.w.setTextSize(2, this.f);
        }
        ab2_b.v.setText(dialogueModel.getMessage());
        int size = this.e.size() - 1;
        if (this.g == -1 || size < 0 || i != size || TextUtils.isEmpty(dialogueModel.getTranslation()) || !this.i) {
            ab2_b.w.setText(dialogueModel.getTranslation());
        } else {
            I(ab2_b, ab2_b.w, dialogueModel.getTranslation());
        }
    }

    public ab2$b E(ViewGroup viewGroup, int i) {
        return new ab2$b(this, LayoutInflater.from(this.d).inflate(R$layout.N0, viewGroup, false));
    }

    public void F(ab2$c ab2_c) {
        this.h = ab2_c;
    }

    public void G(int i) {
        this.f = i;
    }

    public void H(boolean z) {
        this.i = z;
    }

    public final void I(ab2$b ab2_b, TextView textView, String str) {
        ab2_b.x.post(new ab2$a(this, textView, str, ab2_b));
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        D((ab2$b) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return E(viewGroup, i);
    }
}
