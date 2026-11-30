package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class k52$b extends RecyclerView$f0 {
    public TextView u;
    public final /* synthetic */ k52 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k52$b(k52 k52Var, View view) {
        super(view);
        this.v = k52Var;
        this.u = (TextView) view.findViewById(R$id.u0);
        view.setOnClickListener(new l52(this));
    }

    public static /* synthetic */ void N(k52$b k52_b, View view) {
        k52_b.O(view);
    }

    private /* synthetic */ void O(View view) {
        int iK;
        if (k52.A(this.v) == null || (iK = k()) == -1) {
            return;
        }
        k52.A(this.v).a(iK, (k52$a) k52.z(this.v).get(iK));
    }
}
