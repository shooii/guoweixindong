package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$string;
import net.bitdynamic.bitdynamicapp.model.WarrantyInfoModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class pe5 extends RecyclerView$h {
    public Context d;
    public List e = new ArrayList();
    public pe5$a f;

    public pe5(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ pe5$a A(pe5 pe5Var) {
        return pe5Var.f;
    }

    public static /* bridge */ /* synthetic */ List z(pe5 pe5Var) {
        return pe5Var.e;
    }

    public void B(List list) {
        this.e.clear();
        this.e.addAll(list);
    }

    public void C(pe5$b pe5_b, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        WarrantyInfoModel warrantyInfoModel = (WarrantyInfoModel) this.e.get(i);
        pe5_b.u.setText("ID " + warrantyInfoModel.getId());
        if (!TextUtils.isEmpty(warrantyInfoModel.getProductModelName())) {
            pe5_b.v.setText(this.d.getString(R$string.S0) + warrantyInfoModel.getProductModelName());
        }
        if (warrantyInfoModel.getStatus() == 3) {
            pe5_b.w.setTextColor(this.d.getColor(R$color.f));
            pe5_b.w.setText(this.d.getString(R$string.w));
            return;
        }
        int status = warrantyInfoModel.getStatus();
        TextView textView = pe5_b.w;
        if (status != 2) {
            textView.setText(this.d.getString(R$string.L2));
            return;
        }
        textView.setText(this.d.getString(R$string.f));
        try {
            Date date = g85.a.parse(warrantyInfoModel.getWarrantyExpiryDate());
            if (date != null) {
                String str = new SimpleDateFormat("yyyy-MM-dd").format(date);
                pe5_b.x.setText(this.d.getString(R$string.S2) + str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public pe5$b D(ViewGroup viewGroup, int i) {
        return new pe5$b(this, LayoutInflater.from(this.d).inflate(R$layout.T0, viewGroup, false));
    }

    public void E(pe5$a pe5_a) {
        this.f = pe5_a;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        C((pe5$b) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return D(viewGroup, i);
    }
}
