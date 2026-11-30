package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout$LayoutParams;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import com.bumptech.glide.a;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.MessageHeaderModel;
import net.bitdynamic.bitdynamicapp.model.MessageItem;
import net.bitdynamic.bitdynamicapp.model.MessageModel;
import net.bitdynamic.bitdynamicapp.view.ImagePreviewActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ux2 extends RecyclerView$h {
    public final Context d;
    public List e = new ArrayList();

    public ux2(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ void A(ux2 ux2Var, String str) {
        ux2Var.C(str);
    }

    public static /* bridge */ /* synthetic */ List z(ux2 ux2Var) {
        return ux2Var.e;
    }

    public void B(List list) {
        this.e = list;
    }

    public final void C(String str) {
        try {
            Intent intent = new Intent(this.d, (Class<?>) ImagePreviewActivity.class);
            intent.putExtra("image_url", str);
            this.d.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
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
        if (recyclerView$f0 instanceof ux2$a) {
            ((ux2$a) recyclerView$f0).u.setText(((MessageHeaderModel) messageItem).getLocalDate());
            return;
        }
        ux2$b ux2_b = (ux2$b) recyclerView$f0;
        MessageModel messageModel = (MessageModel) messageItem;
        if (messageModel.getMessageType().equals("10")) {
            ux2_b.v.setVisibility(8);
            if (messageModel.getFileUrl() == null) {
                ux2_b.w.setVisibility(8);
                ux2_b.u.setVisibility(0);
                ux2_b.u.setText(messageModel.getContentOriginal());
                return;
            }
            ux2_b.u.setVisibility(8);
            ux2_b.w.setVisibility(0);
            LinearLayout$LayoutParams linearLayout$LayoutParams = (LinearLayout$LayoutParams) ux2_b.w.getLayoutParams();
            linearLayout$LayoutParams.gravity = 8388613;
            ux2_b.w.setLayoutParams(linearLayout$LayoutParams);
            a.v(this.d).s(messageModel.getFileUrl()).k0(new u25[]{new vp1(), new g94((int) TypedValue.applyDimension(1, 8.0f, this.d.getResources().getDisplayMetrics()))}).h(R$color.l).y0(ux2_b.w);
            return;
        }
        ux2_b.u.setVisibility(8);
        if (messageModel.getFileUrl() == null) {
            ux2_b.w.setVisibility(8);
            ux2_b.v.setVisibility(0);
            ux2_b.v.setText(messageModel.getContentOriginal());
            return;
        }
        ux2_b.v.setVisibility(8);
        ux2_b.w.setVisibility(0);
        LinearLayout$LayoutParams linearLayout$LayoutParams2 = (LinearLayout$LayoutParams) ux2_b.w.getLayoutParams();
        linearLayout$LayoutParams2.gravity = 8388611;
        ux2_b.w.setLayoutParams(linearLayout$LayoutParams2);
        a.v(this.d).s(messageModel.getFileUrl()).k0(new u25[]{new vp1(), new g94((int) TypedValue.applyDimension(1, 8.0f, this.d.getResources().getDisplayMetrics()))}).h(R$color.l).y0(ux2_b.w);
    }

    public RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        Context context = this.d;
        return i == 0 ? new ux2$a(this, LayoutInflater.from(context).inflate(R$layout.Q0, viewGroup, false)) : new ux2$b(this, LayoutInflater.from(context).inflate(R$layout.P0, viewGroup, false));
    }
}
