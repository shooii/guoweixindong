package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$drawable;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$mipmap;
import net.bitdynamic.bitdynamicapp.model.DialogueModel;
import net.bitdynamic.bitdynamicapp.model.DialogueModel$DialogueType;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class q11 extends RecyclerView$h {
    public Context d;
    public List e;
    public int f = -1;
    public boolean g = false;
    public boolean h = true;
    public int i = -1;
    public q11$c j = null;

    public q11(Context context, List list) {
        this.d = context;
        this.e = list;
    }

    public static /* bridge */ /* synthetic */ q11$c A(q11 q11Var) {
        return q11Var.j;
    }

    public static /* bridge */ /* synthetic */ boolean B(q11 q11Var) {
        return q11Var.g;
    }

    public static /* bridge */ /* synthetic */ int z(q11 q11Var) {
        return q11Var.i;
    }

    public void C(List list) {
        this.e = list;
    }

    public void D(int i) {
        this.i = i;
        m(i);
    }

    public void E(q11$b q11_b, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        DialogueModel dialogueModel = (DialogueModel) this.e.get(i);
        if (dialogueModel.getType() == DialogueModel$DialogueType.FACE_TO_FACE) {
            q11_b.u.setVisibility(0);
            q11_b.u.setText(dialogueModel.getMessage());
            if (dialogueModel.getSide() != 1) {
                q11_b.u.setTextColor(this.d.getColor(R$color.p));
                q11_b.u.setBackgroundResource(R$drawable.e);
                return;
            } else {
                q11_b.y.setVisibility(0);
                q11_b.u.setTextColor(this.d.getColor(R$color.d));
                q11_b.u.setBackgroundResource(R$drawable.g);
                return;
            }
        }
        if (dialogueModel.getType() == DialogueModel$DialogueType.MEETTING) {
            q11_b.z.setVisibility(8);
            q11_b.v.setVisibility(0);
            q11_b.v.setText(dialogueModel.getMessage());
            TextView textView = q11_b.v;
            boolean zIsRecognizing = dialogueModel.isRecognizing();
            Context context = this.d;
            textView.setTextColor(zIsRecognizing ? context.getColor(R$color.o) : context.getColor(R$color.a));
            return;
        }
        if (dialogueModel.getType() == DialogueModel$DialogueType.INTERPRETATION) {
            q11_b.z.setVisibility(8);
            q11_b.v.setVisibility(0);
            int i2 = this.f;
            if (i2 > 0) {
                q11_b.v.setTextSize(2, i2);
            }
            int size = this.e.size() - 1;
            q11_b.v.setTextColor(this.d.getColor(i == size ? R$color.o : R$color.a));
            if (!this.g) {
                q11_b.v.setText(dialogueModel.getMessage());
                return;
            }
            if (this.i == -1 || size < 0 || i != size || TextUtils.isEmpty(dialogueModel.getTranslation()) || !this.h) {
                q11_b.v.setText(dialogueModel.getTranslation());
                return;
            } else {
                K(q11_b, q11_b.v, dialogueModel.getTranslation());
                return;
            }
        }
        if (dialogueModel.getType() == DialogueModel$DialogueType.AI) {
            q11_b.u.setVisibility(0);
            q11_b.u.setText(dialogueModel.getMessage());
            q11_b.w.setVisibility(0);
            q11_b.x.setVisibility(0);
            int side = dialogueModel.getSide();
            ImageView imageView = q11_b.w;
            if (side == 1) {
                imageView.setImageResource(android.R$color.transparent);
                q11_b.x.setImageResource(R$mipmap.f);
                q11_b.y.setVisibility(0);
                q11_b.u.setTextColor(this.d.getColor(R$color.d));
                q11_b.u.setBackgroundResource(R$drawable.h);
                return;
            }
            imageView.setImageResource(R$mipmap.Z);
            q11_b.x.setImageResource(android.R$color.transparent);
            q11_b.y.setVisibility(8);
            q11_b.u.setTextColor(this.d.getColor(R$color.p));
            q11_b.u.setBackgroundResource(R$drawable.f);
        }
    }

    public q11$b F(ViewGroup viewGroup, int i) {
        return new q11$b(this, LayoutInflater.from(this.d).inflate(R$layout.Y0, viewGroup, false));
    }

    public void G(q11$c q11_c) {
        this.j = q11_c;
    }

    public void H(boolean z) {
        this.g = z;
    }

    public void I(int i) {
        this.f = i;
    }

    public void J(boolean z) {
        this.h = z;
    }

    public final void K(q11$b q11_b, TextView textView, String str) {
        q11_b.A.post(new q11$a(this, textView, str, q11_b));
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        E((q11$b) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return F(viewGroup, i);
    }
}
