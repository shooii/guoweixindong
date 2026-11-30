package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$mipmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ph1 extends RecyclerView$h {
    public Context d;
    public List e;
    public String f = "";
    public int g = -1;

    public ph1(Context context, List list) {
        this.d = context;
        this.e = list;
    }

    public static /* bridge */ /* synthetic */ void z(ph1 ph1Var, int i) {
        ph1Var.g = i;
    }

    public void A(List list) {
        this.e = list;
    }

    public void B(ph1$a ph1_a, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        cj2 cj2Var = (cj2) this.e.get(i);
        ph1_a.u.setText(String.valueOf(i + 1));
        ph1_a.v.setText(cj2Var.getName());
        ph1_a.w.setText(cj2Var.getEnName());
        int i2 = this.g;
        TextView textView = ph1_a.v;
        if (i2 == i) {
            textView.setMaxLines(Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE);
            ph1_a.z.setVisibility(0);
            ph1_a.A.setImageResource(R$mipmap.h);
        } else {
            textView.setMaxLines(1);
            ph1_a.z.setVisibility(8);
            ph1_a.A.setImageResource(R$mipmap.g);
        }
    }

    public ph1$a C(ViewGroup viewGroup, int i) {
        return new ph1$a(this, LayoutInflater.from(this.d).inflate(R$layout.M0, viewGroup, false));
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        B((ph1$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return C(viewGroup, i);
    }
}
