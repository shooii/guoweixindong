package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.DialRecentModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class k11$a extends RecyclerView$f0 {
    public TextView u;
    public TextView v;
    public final /* synthetic */ k11 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k11$a(k11 k11Var, View view) {
        super(view);
        this.w = k11Var;
        this.u = (TextView) view.findViewById(R$id.B7);
        this.v = (TextView) view.findViewById(R$id.C7);
        view.setOnClickListener(new j11(this));
    }

    public static /* synthetic */ void N(k11$a k11_a, View view) {
        k11_a.O(view);
    }

    private /* synthetic */ void O(View view) {
        int iK;
        if (k11.A(this.w) == null || (iK = k()) == -1) {
            return;
        }
        k11.A(this.w).a(iK, (DialRecentModel) k11.z(this.w).get(iK));
    }
}
