package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.AudioHistoryModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class cg extends RecyclerView$h {
    public Context d;
    public cg$a f;
    public float g;
    public List e = new ArrayList();
    public int h = -1;
    public int i = 0;
    public int j = 100;
    public WeakReference k = null;

    public cg(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ cg$a A(cg cgVar) {
        return cgVar.f;
    }

    public static /* bridge */ /* synthetic */ float B(cg cgVar) {
        return cgVar.g;
    }

    public static /* bridge */ /* synthetic */ void C(cg cgVar, float f) {
        cgVar.g = f;
    }

    public static /* bridge */ /* synthetic */ void D(cg cgVar, cg$b cg_b, float f) {
        cgVar.H(cg_b, f);
    }

    public static /* bridge */ /* synthetic */ List z(cg cgVar) {
        return cgVar.e;
    }

    public void E(List list) {
        this.e = list;
        this.h = -1;
        this.i = 0;
    }

    public void F(cg$b cg_b, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        AudioHistoryModel audioHistoryModel = (AudioHistoryModel) this.e.get(i);
        cg_b.y.setText(audioHistoryModel.getFileName());
        cg_b.z.setText(g85.g(audioHistoryModel.getDuration()));
        cg_b.A.setText(g85.c.format(Long.valueOf(audioHistoryModel.getRecordTime())));
        int i2 = this.h;
        LinearLayout linearLayout = cg_b.w;
        if (i != i2) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        cg_b.x.setMax(this.j);
        cg_b.x.setProgress(this.i);
        cg_b.B.setText(g85.g(this.i));
        cg_b.C.setText(g85.g(this.j));
        this.k = new WeakReference(cg_b);
    }

    public cg$b G(ViewGroup viewGroup, int i) {
        return new cg$b(this, LayoutInflater.from(this.d).inflate(R$layout.W0, viewGroup, false));
    }

    public final void H(cg$b cg_b, float f) {
        if (Math.abs(f) > cg_b.v.getWidth() / 2) {
            float f2 = f > 0.0f ? -cg_b.v.getWidth() : 0.0f;
            cg_b.u.animate().translationX(f2).setDuration(200L).start();
            cg_b.v.animate().translationX(f2).setDuration(200L).start();
        }
    }

    public void I(cg$a cg_a) {
        this.f = cg_a;
    }

    public void J(int i, int i2, int i3) {
        int i4 = this.h;
        this.h = i;
        this.i = i2;
        this.j = i3;
        if (i4 != i) {
            if (i4 >= 0 && i4 < this.e.size()) {
                m(i4);
            }
            if (i >= 0 && i < this.e.size()) {
                m(i);
            }
            this.k = null;
            return;
        }
        if (i >= 0) {
            WeakReference weakReference = this.k;
            cg$b cg_b = weakReference != null ? (cg$b) weakReference.get() : null;
            if (cg_b != null) {
                cg_b.x.setMax(i3);
                cg_b.x.setProgress(i2);
                cg_b.B.setText(g85.g(i2));
                cg_b.C.setText(g85.g(i3));
            }
        }
    }

    public void K() {
        int i = this.h;
        this.h = -1;
        this.i = 0;
        this.j = 100;
        this.k = null;
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        m(i);
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        F((cg$b) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return G(viewGroup, i);
    }
}
