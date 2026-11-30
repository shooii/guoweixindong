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
import net.bitdynamic.bitdynamicapp.model.VideoTranslationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class sa5 extends RecyclerView$h {
    public Context d;
    public final List e = new ArrayList();
    public final List f = new ArrayList();

    public sa5(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ List A(sa5 sa5Var) {
        return sa5Var.e;
    }

    public static /* bridge */ /* synthetic */ sa5$b B(sa5 sa5Var) {
        sa5Var.getClass();
        return null;
    }

    public static /* bridge */ /* synthetic */ Context z(sa5 sa5Var) {
        return sa5Var.d;
    }

    public void C(List list) {
        this.e.clear();
        this.e.addAll(list);
    }

    public void D(sa5$a sa5_a, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        VideoTranslationModel videoTranslationModel = (VideoTranslationModel) this.e.get(i);
        sa5_a.x.setText(videoTranslationModel.getName().endsWith(".mp4") ? videoTranslationModel.getName().substring(0, videoTranslationModel.getName().length() - 4) : videoTranslationModel.getName());
        sa5_a.y.setText(g85.g(videoTranslationModel.getDuration()));
        sa5_a.z.setText(g85.c.format(Long.valueOf(videoTranslationModel.getRecordTime())));
        boolean zIsEmpty = TextUtils.isEmpty(videoTranslationModel.getLocation());
        LinearLayout linearLayout = sa5_a.w;
        if (zIsEmpty) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            sa5_a.A.setText(videoTranslationModel.getLocation());
        }
    }

    public sa5$a E(ViewGroup viewGroup, int i) {
        return new sa5$a(this, LayoutInflater.from(this.d).inflate(R$layout.X0, viewGroup, false));
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        D((sa5$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return E(viewGroup, i);
    }
}
