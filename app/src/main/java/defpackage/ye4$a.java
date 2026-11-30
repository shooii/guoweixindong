package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ye4$a extends RecyclerView$f0 {
    public TextView u;
    public final /* synthetic */ ye4 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye4$a(ye4 ye4Var, View view) {
        super(view);
        this.v = ye4Var;
        this.u = (TextView) view.findViewById(R$id.z7);
        view.setOnClickListener(new xe4(this));
    }

    public static /* synthetic */ void N(ye4$a ye4_a, View view) {
        ye4_a.O(view);
    }

    private /* synthetic */ void O(View view) {
        ye4.A(this.v, ((cj2) ye4.z(this.v).get(k())).getSpeechCode());
        this.v.l();
    }
}
