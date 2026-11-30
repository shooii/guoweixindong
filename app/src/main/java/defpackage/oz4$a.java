package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class oz4$a extends RecyclerView$f0 {
    public TextView u;
    public TextView v;
    public ImageView w;
    public final /* synthetic */ oz4 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz4$a(oz4 oz4Var, View view) {
        super(view);
        this.x = oz4Var;
        this.u = (TextView) view.findViewById(R$id.H0);
        this.v = (TextView) view.findViewById(R$id.G0);
        this.w = (ImageView) view.findViewById(R$id.F0);
        view.setOnClickListener(new nz4(this));
    }

    public static /* synthetic */ void N(oz4$a oz4_a, View view) {
        oz4_a.O(view);
    }

    private /* synthetic */ void O(View view) {
        int iK = k();
        int iA = oz4.A(this.x);
        oz4 oz4Var = this.x;
        if (iA != iK) {
            oz4.C(oz4Var, iK);
            int iIntValue = ((Integer) oz4.B(this.x).get(oz4.A(this.x))).intValue();
            xg4.f().W(Integer.valueOf(oz4.A(this.x)));
            xg4.f().T(Integer.valueOf(iIntValue * 60000));
        } else {
            oz4.C(oz4Var, -1);
            xg4.f().W(null);
            xg4.f().T(null);
        }
        this.x.l();
    }
}
