package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.DialRecentModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class k11 extends RecyclerView$h {
    public Context d;
    public List e;
    public k11$b f;
    public int g = -1;
    public final SimpleDateFormat h = new SimpleDateFormat("yyyy/MM/dd");

    public k11(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ k11$b A(k11 k11Var) {
        return k11Var.f;
    }

    public static /* bridge */ /* synthetic */ List z(k11 k11Var) {
        return k11Var.e;
    }

    public void B(List list) {
        this.e = list;
    }

    public void C(k11$a k11_a, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        DialRecentModel dialRecentModel = (DialRecentModel) this.e.get(i);
        k11_a.u.setText(dialRecentModel.getPhone());
        try {
            k11_a.v.setText(this.h.format(new Date(dialRecentModel.getRecordTime())));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public k11$a D(ViewGroup viewGroup, int i) {
        return new k11$a(this, LayoutInflater.from(this.d).inflate(R$layout.J0, viewGroup, false));
    }

    public void E(k11$b k11_b) {
        this.f = k11_b;
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        C((k11$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return D(viewGroup, i);
    }
}
