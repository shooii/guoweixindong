package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$string;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class rw extends RecyclerView$h {
    public Context d;
    public List e = new ArrayList();
    public rw$a f;

    public rw(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ rw$a A(rw rwVar) {
        return rwVar.f;
    }

    public static /* bridge */ /* synthetic */ List z(rw rwVar) {
        return rwVar.e;
    }

    public void B(List list) {
        this.e = list;
    }

    public void C(rw$b rw_b, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        InterpretationModel interpretationModel = (InterpretationModel) this.e.get(i);
        rw_b.x.setText(this.d.getString("2".equals(interpretationModel.getTranslateText()) ? R$string.N2 : R$string.P2));
        rw_b.y.setText(g85.g(interpretationModel.getDuration()));
        rw_b.z.setText(g85.c.format(Long.valueOf(interpretationModel.getRecordTime())));
        boolean zIsEmpty = TextUtils.isEmpty(interpretationModel.getLocation());
        LinearLayout linearLayout = rw_b.w;
        if (zIsEmpty) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            rw_b.A.setText(interpretationModel.getLocation());
        }
    }

    public rw$b D(ViewGroup viewGroup, int i) {
        return new rw$b(this, LayoutInflater.from(this.d).inflate(R$layout.X0, viewGroup, false));
    }

    public void E(rw$a rw_a) {
        this.f = rw_a;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        C((rw$b) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return D(viewGroup, i);
    }
}
