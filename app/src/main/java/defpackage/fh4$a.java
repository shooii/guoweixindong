package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.SherpaModelInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class fh4$a extends RecyclerView$f0 {
    public TextView u;
    public TextView v;
    public final /* synthetic */ fh4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh4$a(fh4 fh4Var, View view) {
        super(view);
        this.w = fh4Var;
        this.u = (TextView) view.findViewById(R$id.w0);
        this.v = (TextView) view.findViewById(R$id.v0);
        view.setOnClickListener(new eh4(this));
    }

    public static /* synthetic */ void N(fh4$a fh4_a, View view) {
        fh4_a.O(view);
    }

    private /* synthetic */ void O(View view) {
        int iK;
        if (fh4.A(this.w) == null || (iK = k()) == -1) {
            return;
        }
        fh4.A(this.w).a(iK, (SherpaModelInfo) fh4.z(this.w).get(iK));
    }
}
