package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class vd1$b extends RecyclerView$f0 {
    public final /* synthetic */ vd1 A;
    public ImageView u;
    public LinearLayout v;
    public TextView w;
    public TextView x;
    public float[] y;
    public Handler z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd1$b(vd1 vd1Var, View view) {
        super(view);
        this.A = vd1Var;
        this.y = new float[2];
        this.z = new Handler(Looper.getMainLooper());
        this.u = (ImageView) view.findViewById(R$id.h0);
        this.v = (LinearLayout) view.findViewById(R$id.k0);
        this.w = (TextView) view.findViewById(R$id.m0);
        this.x = (TextView) view.findViewById(R$id.p0);
        this.u.setOnClickListener(new wd1(this));
        view.setOnClickListener(new xd1(this));
        view.setOnLongClickListener(new yd1(this));
        this.x.addOnLayoutChangeListener(new zd1(this));
    }

    public static /* synthetic */ void N(vd1$b vd1_b, View view) {
        vd1_b.T(view);
    }

    public static /* synthetic */ void O(vd1$b vd1_b, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        vd1_b.V(view, i, i2, i3, i4, i5, i6, i7, i8);
    }

    public static /* synthetic */ void P(vd1$b vd1_b, View view) {
        vd1_b.S(view);
    }

    public static /* synthetic */ boolean Q(vd1$b vd1_b, View view) {
        return vd1_b.U(view);
    }

    private /* synthetic */ void S(View view) {
        R();
    }

    private /* synthetic */ void T(View view) {
        R();
    }

    public final void R() {
        int iK = k();
        if (iK != -1) {
            FaceDialogueModel faceDialogueModel = (FaceDialogueModel) vd1.C(this.A).get(iK);
            boolean zContains = vd1.z(this.A).contains(faceDialogueModel);
            vd1 vd1Var = this.A;
            if (zContains) {
                vd1.z(vd1Var).remove(faceDialogueModel);
            } else {
                vd1.z(vd1Var).add(faceDialogueModel);
            }
            this.A.l();
        }
    }

    public final /* synthetic */ boolean U(View view) {
        int iK;
        if (vd1.D(this.A) == null || (iK = k()) == -1) {
            return false;
        }
        FaceDialogueModel faceDialogueModel = (FaceDialogueModel) vd1.C(this.A).get(iK);
        vd1.z(this.A).add(faceDialogueModel);
        vd1.D(this.A).a(view, this.y, faceDialogueModel);
        return false;
    }

    public final /* synthetic */ void V(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int iK;
        if (vd1.B(this.A) == null || (iK = k()) == -1 || iK != vd1.A(this.A) || i4 - i2 == i8 - i6) {
            return;
        }
        vd1.B(this.A).a();
    }
}
