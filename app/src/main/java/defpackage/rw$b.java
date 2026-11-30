package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class rw$b extends RecyclerView$f0 {
    public TextView A;
    public final /* synthetic */ rw B;
    public LinearLayout u;
    public LinearLayout v;
    public LinearLayout w;
    public TextView x;
    public TextView y;
    public TextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw$b(rw rwVar, View view) {
        super(view);
        this.B = rwVar;
        this.u = (LinearLayout) view.findViewById(R$id.G3);
        this.v = (LinearLayout) view.findViewById(R$id.H3);
        this.w = (LinearLayout) view.findViewById(R$id.W2);
        this.x = (TextView) view.findViewById(R$id.a0);
        this.y = (TextView) view.findViewById(R$id.X);
        this.z = (TextView) view.findViewById(R$id.Z);
        this.A = (TextView) view.findViewById(R$id.Y);
        this.v.setOnClickListener(new sw(this));
    }

    public static /* synthetic */ void N(rw$b rw_b, View view) {
        rw_b.O(view);
    }

    private /* synthetic */ void O(View view) {
        int iK;
        if (rw.A(this.B) == null || (iK = k()) == -1) {
            return;
        }
        this.u.animate().translationX(0.0f).setDuration(100L).start();
        rw.A(this.B).a(iK, (InterpretationModel) rw.z(this.B).get(iK));
    }
}
