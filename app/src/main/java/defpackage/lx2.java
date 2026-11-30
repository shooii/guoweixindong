package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.MessageHeaderModel;
import net.bitdynamic.bitdynamicapp.model.MessageInfoModel;
import net.bitdynamic.bitdynamicapp.model.MessageItem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class lx2 extends RecyclerView$h {
    public final Context d;
    public List e = new ArrayList();
    public lx2$c f;

    public lx2(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ lx2$c A(lx2 lx2Var) {
        return lx2Var.f;
    }

    public static /* bridge */ /* synthetic */ List z(lx2 lx2Var) {
        return lx2Var.e;
    }

    public void B(List list) {
        this.e = list;
    }

    public void C(lx2$c lx2_c) {
        this.f = lx2_c;
    }

    public int g() {
        return this.e.size();
    }

    public int i(int i) {
        return this.e.get(i) instanceof MessageHeaderModel ? 0 : 1;
    }

    public void o(RecyclerView$f0 recyclerView$f0, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        MessageItem messageItem = (MessageItem) this.e.get(i);
        if (recyclerView$f0 instanceof lx2$a) {
            ((lx2$a) recyclerView$f0).u.setText(((MessageHeaderModel) messageItem).getLocalDate());
            return;
        }
        lx2$b lx2_b = (lx2$b) recyclerView$f0;
        MessageInfoModel messageInfoModel = (MessageInfoModel) messageItem;
        lx2_b.u.setText(messageInfoModel.getTitle());
        lx2_b.v.setText(g85.v(messageInfoModel.getCreateTime()));
        lx2_b.w.setText(messageInfoModel.getIntro());
        lx2_b.x.setVisibility("10".equals(messageInfoModel.getStatus()) ? 0 : 8);
    }

    public RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        Context context = this.d;
        return i == 0 ? new lx2$a(this, LayoutInflater.from(context).inflate(R$layout.Q0, viewGroup, false)) : new lx2$b(this, LayoutInflater.from(context).inflate(R$layout.R0, viewGroup, false));
    }
}
