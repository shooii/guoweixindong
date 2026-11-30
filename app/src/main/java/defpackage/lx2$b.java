package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.MessageInfoModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class lx2$b extends RecyclerView$f0 {
    public TextView u;
    public TextView v;
    public TextView w;
    public View x;
    public final /* synthetic */ lx2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx2$b(lx2 lx2Var, View view) {
        super(view);
        this.y = lx2Var;
        this.u = (TextView) view.findViewById(R$id.F7);
        this.v = (TextView) view.findViewById(R$id.E7);
        this.w = (TextView) view.findViewById(R$id.q7);
        this.x = view.findViewById(R$id.s9);
        view.setOnClickListener(new mx2(this));
    }

    public static /* synthetic */ void N(lx2$b lx2_b, View view) {
        lx2_b.O(view);
    }

    private /* synthetic */ void O(View view) {
        int iK = k();
        if (iK != -1) {
            MessageInfoModel messageInfoModel = (MessageInfoModel) lx2.z(this.y).get(iK);
            if (lx2.A(this.y) != null) {
                lx2.A(this.y).a(iK, messageInfoModel);
            }
        }
    }
}
