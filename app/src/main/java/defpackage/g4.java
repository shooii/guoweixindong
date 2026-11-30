package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$mipmap;
import net.bitdynamic.bitdynamicapp.model.AiChatModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class g4 extends RecyclerView$h {
    public Context d;
    public List e;
    public List f = new ArrayList();
    public List g = new ArrayList();
    public boolean h = false;
    public g4$b i;

    public g4(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ boolean A(g4 g4Var) {
        return g4Var.h;
    }

    public static /* bridge */ /* synthetic */ List B(g4 g4Var) {
        return g4Var.e;
    }

    public static /* bridge */ /* synthetic */ g4$b C(g4 g4Var) {
        return g4Var.i;
    }

    public static /* bridge */ /* synthetic */ List D(g4 g4Var) {
        return g4Var.f;
    }

    public static /* bridge */ /* synthetic */ List z(g4 g4Var) {
        return g4Var.g;
    }

    public void E(List list) {
        this.e = list;
    }

    public void F(AiChatModel aiChatModel) {
        List arrayList = this.e;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.e = arrayList;
        }
        arrayList.add(aiChatModel);
    }

    public void G() {
        this.f.clear();
        this.g.clear();
        l();
    }

    public List H() {
        return this.g;
    }

    public List I() {
        return this.f;
    }

    public void J(g4$a g4_a, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        AiChatModel aiChatModel = (AiChatModel) this.e.get(i);
        g4_a.x.setVisibility(this.h ? 0 : 8);
        g4_a.w.setVisibility(this.h ? 0 : 8);
        if (this.h) {
            g4_a.x.setImageResource(this.g.contains(aiChatModel) ? R$mipmap.j : R$mipmap.k);
            g4_a.w.setImageResource(this.f.contains(aiChatModel) ? R$mipmap.j : R$mipmap.k);
        }
        String userMessage = aiChatModel.getUserMessage();
        LinearLayout linearLayout = g4_a.y;
        if (userMessage == null) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            g4_a.u.setText(aiChatModel.getUserMessage());
        }
        String aiMessage = aiChatModel.getAiMessage();
        LinearLayout linearLayout2 = g4_a.z;
        if (aiMessage == null) {
            linearLayout2.setVisibility(8);
        } else {
            linearLayout2.setVisibility(0);
            g4_a.v.setText(aiChatModel.getAiMessage());
        }
    }

    public g4$a K(ViewGroup viewGroup, int i) {
        return new g4$a(this, LayoutInflater.from(this.d).inflate(R$layout.U0, viewGroup, false));
    }

    public void L(g4$b g4_b) {
        this.i = g4_b;
    }

    public void M() {
        this.f.clear();
        this.g.clear();
        this.f.addAll(this.e);
        this.g.addAll(this.e);
        l();
    }

    public void N(boolean z) {
        this.h = z;
    }

    public int g() {
        List list = this.e;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        J((g4$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return K(viewGroup, i);
    }
}
