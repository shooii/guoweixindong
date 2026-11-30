package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.WarrantyInfoModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class pe5$b extends RecyclerView$f0 {
    public TextView u;
    public TextView v;
    public TextView w;
    public TextView x;
    public final /* synthetic */ pe5 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe5$b(pe5 pe5Var, View view) {
        super(view);
        this.y = pe5Var;
        this.u = (TextView) view.findViewById(R$id.F7);
        this.v = (TextView) view.findViewById(R$id.y7);
        this.w = (TextView) view.findViewById(R$id.D7);
        this.x = (TextView) view.findViewById(R$id.H7);
        view.setOnClickListener(new qe5(this));
    }

    public static /* synthetic */ void N(pe5$b pe5_b, View view) {
        pe5_b.O(view);
    }

    private /* synthetic */ void O(View view) {
        int iK;
        if (pe5.A(this.y) == null || (iK = k()) == -1) {
            return;
        }
        WarrantyInfoModel warrantyInfoModel = (WarrantyInfoModel) pe5.z(this.y).get(iK);
        if (warrantyInfoModel.getStatus() == 3 || warrantyInfoModel.getStatus() == 0) {
            pe5.A(this.y).a(iK, warrantyInfoModel);
        }
    }
}
