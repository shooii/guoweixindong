package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class bj2$a extends RecyclerView$f0 {
    public TextView u;
    public TextView v;
    public final /* synthetic */ bj2 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj2$a(bj2 bj2Var, View view) {
        super(view);
        this.w = bj2Var;
        this.u = (TextView) view.findViewById(R$id.w0);
        this.v = (TextView) view.findViewById(R$id.v0);
        view.setOnClickListener(new aj2(this));
    }

    public static /* synthetic */ void N(bj2$a bj2_a, View view) {
        bj2_a.O(view);
    }

    private /* synthetic */ void O(View view) {
        int iK;
        if (bj2.A(this.w) == null || (iK = k()) == -1) {
            return;
        }
        bj2.A(this.w).a(iK, (cj2) bj2.z(this.w).get(iK));
    }
}
