package defpackage;

import android.transition.TransitionManager;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ph1$a extends RecyclerView$f0 {
    public ImageView A;
    public final /* synthetic */ ph1 B;
    public TextView u;
    public TextView v;
    public TextView w;
    public LinearLayout x;
    public LinearLayout y;
    public LinearLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph1$a(ph1 ph1Var, View view) {
        super(view);
        this.B = ph1Var;
        this.x = (LinearLayout) view.findViewById(R$id.J3);
        this.y = (LinearLayout) view.findViewById(R$id.F3);
        this.z = (LinearLayout) view.findViewById(R$id.G3);
        this.u = (TextView) view.findViewById(R$id.v7);
        this.v = (TextView) view.findViewById(R$id.F7);
        this.w = (TextView) view.findViewById(R$id.q7);
        this.A = (ImageView) view.findViewById(R$id.v1);
        TransitionManager.beginDelayedTransition(this.y);
        this.x.setOnClickListener(new oh1(this));
    }

    public static /* synthetic */ void N(ph1$a ph1_a, View view) {
        ph1_a.O(view);
    }

    private /* synthetic */ void O(View view) {
        if (k() != -1) {
            int visibility = this.z.getVisibility();
            ph1 ph1Var = this.B;
            if (visibility == 8) {
                ph1.z(ph1Var, k());
            } else {
                ph1.z(ph1Var, -1);
            }
            this.B.l();
        }
    }
}
