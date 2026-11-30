package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import com.bumptech.glide.a;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.DeviceGuideModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class oz0 extends RecyclerView$h {
    public Context d;
    public List e;
    public oz0$a f;

    public oz0(Context context, List list) {
        this.d = context;
        this.e = list;
    }

    public static /* bridge */ /* synthetic */ oz0$a z(oz0 oz0Var) {
        return oz0Var.f;
    }

    public void A(oz0$b oz0_b, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        DeviceGuideModel deviceGuideModel = (DeviceGuideModel) this.e.get(i);
        oz0_b.u.setText(deviceGuideModel.getStep());
        oz0_b.v.setText(deviceGuideModel.getDescription());
        boolean zIsEmpty = TextUtils.isEmpty(deviceGuideModel.getMark());
        TextView textView = oz0_b.v;
        if (zIsEmpty) {
            textView.setTextColor(this.d.getColor(R$color.p));
            oz0_b.v.setText(deviceGuideModel.getDescription());
        } else {
            textView.setTextColor(this.d.getColor(R$color.o));
            ArrayList arrayList = new ArrayList();
            arrayList.add(new ik4$b(deviceGuideModel.getMark(), this.d.getColor(R$color.p), null));
            ik4.a(oz0_b.v, deviceGuideModel.getDescription(), arrayList);
        }
        oz0_b.w.setText(deviceGuideModel.getGoTo());
        a.v(this.d).k().C0(Integer.valueOf(deviceGuideModel.getImageResource())).y0(oz0_b.x);
    }

    public oz0$b B(ViewGroup viewGroup, int i) {
        return new oz0$b(this, LayoutInflater.from(this.d).inflate(R$layout.i1, viewGroup, false));
    }

    public void C(oz0$a oz0_a) {
        this.f = oz0_a;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        A((oz0$b) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return B(viewGroup, i);
    }
}
