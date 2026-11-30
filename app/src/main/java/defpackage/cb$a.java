package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.AppCategoryModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class cb$a extends RecyclerView$f0 {
    public TextView u;
    public ImageView v;
    public LinearLayout w;
    public final /* synthetic */ cb x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb$a(cb cbVar, View view) {
        super(view);
        this.x = cbVar;
        this.w = (LinearLayout) view.findViewById(R$id.G2);
        this.u = (TextView) view.findViewById(R$id.t6);
        this.v = (ImageView) view.findViewById(R$id.Q0);
        view.setOnClickListener(new bb(this));
    }

    public static /* synthetic */ void N(cb$a cb_a, View view) {
        cb_a.O(view);
    }

    private /* synthetic */ void O(View view) {
        int iK;
        if (cb.A(this.x) == null || (iK = k()) == -1) {
            return;
        }
        cb.A(this.x).a(iK, (AppCategoryModel) cb.z(this.x).get(iK));
    }
}
