package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.LevelUsageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class qw2$a extends RecyclerView$f0 {
    public ImageView u;
    public TextView v;
    public TextView w;
    public TextView x;
    public TextView y;
    public final /* synthetic */ qw2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw2$a(qw2 qw2Var, View view) {
        super(view);
        this.z = qw2Var;
        this.u = (ImageView) view.findViewById(R$id.Z1);
        this.v = (TextView) view.findViewById(R$id.W7);
        this.w = (TextView) view.findViewById(R$id.H6);
        this.x = (TextView) view.findViewById(R$id.i9);
        this.y = (TextView) view.findViewById(R$id.P8);
        this.u.setOnClickListener(new pw2(this));
    }

    public static /* synthetic */ void N(qw2$a qw2_a, View view) {
        qw2_a.O(view);
    }

    private /* synthetic */ void O(View view) {
        LevelUsageModel levelUsageModel;
        int iK = k();
        if (iK == -1 || qw2.A(this.z).size() <= iK || (levelUsageModel = (LevelUsageModel) qw2.A(this.z).get(iK)) == null) {
            return;
        }
        qw2.D(qw2.z(this.z), this.u, levelUsageModel);
    }
}
