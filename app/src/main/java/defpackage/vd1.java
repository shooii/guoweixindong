package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout$LayoutParams;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$drawable;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$mipmap;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class vd1 extends RecyclerView$h {
    public Context d;
    public List e;
    public vd1$c f;
    public List g = new ArrayList();
    public boolean h = false;
    public vd1$d i = null;
    public int j = -1;
    public volatile boolean k = false;
    public TextView l;

    public vd1(Context context, List list) {
        this.d = context;
        this.e = list;
    }

    public static /* bridge */ /* synthetic */ int A(vd1 vd1Var) {
        return vd1Var.j;
    }

    public static /* bridge */ /* synthetic */ vd1$d B(vd1 vd1Var) {
        return vd1Var.i;
    }

    public static /* bridge */ /* synthetic */ List C(vd1 vd1Var) {
        return vd1Var.e;
    }

    public static /* bridge */ /* synthetic */ vd1$c D(vd1 vd1Var) {
        return vd1Var.f;
    }

    public static /* bridge */ /* synthetic */ List z(vd1 vd1Var) {
        return vd1Var.g;
    }

    public void E() {
        this.g.clear();
        l();
    }

    public List F() {
        return this.g;
    }

    public void G(int i) {
        this.j = i;
        m(i);
    }

    public void H(vd1$b vd1_b, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        FaceDialogueModel faceDialogueModel = (FaceDialogueModel) this.e.get(i);
        vd1_b.u.setVisibility(this.h ? 0 : 8);
        if (this.h) {
            vd1_b.u.setImageResource(this.g.contains(faceDialogueModel) ? R$mipmap.j : R$mipmap.k);
        }
        LinearLayout$LayoutParams linearLayout$LayoutParams = (LinearLayout$LayoutParams) vd1_b.v.getLayoutParams();
        if (faceDialogueModel.getSide() == 1) {
            linearLayout$LayoutParams.gravity = 5;
            vd1_b.v.setLayoutParams(linearLayout$LayoutParams);
            vd1_b.v.setBackgroundResource(R$drawable.g);
            vd1_b.w.setTextColor(this.d.getColor(R$color.b));
        } else {
            linearLayout$LayoutParams.gravity = 3;
            vd1_b.v.setLayoutParams(linearLayout$LayoutParams);
            vd1_b.v.setBackgroundResource(R$drawable.e);
            vd1_b.w.setTextColor(this.d.getColor(R$color.p));
        }
        vd1_b.w.setText(faceDialogueModel.getOriginText());
        if (faceDialogueModel.getTranslateText() == null || faceDialogueModel.getTranslateText().isEmpty()) {
            vd1_b.x.setVisibility(8);
        } else {
            vd1_b.x.setVisibility(0);
            if (this.k || this.j == -1 || this.e.size() <= 1 || i != this.e.size() - 1) {
                vd1_b.x.setText(faceDialogueModel.getTranslateText());
            } else {
                O(vd1_b, vd1_b.x, faceDialogueModel.getTranslateText());
            }
        }
        if (this.k) {
            this.l = i == this.e.size() - 1 ? vd1_b.x : null;
        }
    }

    public vd1$b I(ViewGroup viewGroup, int i) {
        return new vd1$b(this, LayoutInflater.from(this.d).inflate(R$layout.Z0, viewGroup, false));
    }

    public void J(vd1$c vd1_c) {
        this.f = vd1_c;
    }

    public void K(vd1$d vd1_d) {
        this.i = vd1_d;
    }

    public void L() {
        this.g.clear();
        this.g.addAll(this.e);
        l();
    }

    public void M(boolean z) {
        this.k = z;
        if (z) {
            return;
        }
        this.l = null;
    }

    public void N(boolean z) {
        this.h = z;
    }

    public final void O(vd1$b vd1_b, TextView textView, String str) {
        vd1_b.z.post(new vd1$a(this, textView, str, vd1_b));
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        H((vd1$b) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return I(viewGroup, i);
    }
}
