package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ab2$b extends RecyclerView$f0 {
    public TextView u;
    public TextView v;
    public TextView w;
    public Handler x;
    public final /* synthetic */ ab2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab2$b(ab2 ab2Var, View view) {
        super(view);
        this.y = ab2Var;
        this.x = new Handler(Looper.getMainLooper());
        this.u = (TextView) view.findViewById(R$id.E7);
        this.v = (TextView) view.findViewById(R$id.A7);
        TextView textView = (TextView) view.findViewById(R$id.G7);
        this.w = textView;
        textView.addOnLayoutChangeListener(new bb2(this));
    }

    public static /* synthetic */ void N(ab2$b ab2_b, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ab2_b.O(view, i, i2, i3, i4, i5, i6, i7, i8);
    }

    private /* synthetic */ void O(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (ab2.A(this.y) == null || k() != ab2.z(this.y) || i4 - i2 == i8 - i6) {
            return;
        }
        ab2.A(this.y).a();
    }
}
