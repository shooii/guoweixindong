package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.DeviceGuideModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class oz0$b extends RecyclerView$f0 {
    public TextView u;
    public TextView v;
    public TextView w;
    public ImageView x;
    public final /* synthetic */ oz0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz0$b(oz0 oz0Var, View view) {
        super(view);
        this.y = oz0Var;
        this.u = (TextView) view.findViewById(R$id.R8);
        this.v = (TextView) view.findViewById(R$id.Q6);
        this.x = (ImageView) view.findViewById(R$id.q1);
        TextView textView = (TextView) view.findViewById(R$id.m7);
        this.w = textView;
        textView.setOnClickListener(new pz0(this));
    }

    public static /* synthetic */ void N(oz0$b oz0_b, View view) {
        oz0_b.O(view);
    }

    private /* synthetic */ void O(View view) {
        int iK;
        if (oz0.z(this.y) == null || (iK = k()) == -1) {
            return;
        }
        oz0.z(this.y).a(iK, (DeviceGuideModel) this.y.e.get(iK));
    }
}
