package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class q11$b extends RecyclerView$f0 {
    public Handler A;
    public final /* synthetic */ q11 B;
    public TextView u;
    public TextView v;
    public ImageView w;
    public ImageView x;
    public View y;
    public LinearLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q11$b(q11 q11Var, View view) {
        super(view);
        this.B = q11Var;
        this.A = new Handler(Looper.getMainLooper());
        this.u = (TextView) view.findViewById(R$id.m0);
        this.v = (TextView) view.findViewById(R$id.n0);
        this.w = (ImageView) view.findViewById(R$id.l0);
        this.x = (ImageView) view.findViewById(R$id.o0);
        this.y = view.findViewById(R$id.j0);
        this.z = (LinearLayout) view.findViewById(R$id.i0);
        this.w.setVisibility(8);
        this.x.setVisibility(8);
        this.u.setVisibility(8);
        this.v.setVisibility(8);
        this.y.setVisibility(8);
        this.v.addOnLayoutChangeListener(new r11(this));
    }

    public static /* synthetic */ void N(q11$b q11_b, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        q11_b.O(view, i, i2, i3, i4, i5, i6, i7, i8);
    }

    public final /* synthetic */ void O(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (q11.A(this.B) == null || !q11.B(this.B) || k() != q11.z(this.B) || i4 - i2 == i8 - i6) {
            return;
        }
        q11.A(this.B).a();
    }
}
