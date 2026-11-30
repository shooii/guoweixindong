package defpackage;

import android.view.View;
import android.view.View$OnLayoutChangeListener;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xt1$a implements View$OnLayoutChangeListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ iu1 b;
    public final /* synthetic */ xt1 c;

    public xt1$a(xt1 xt1Var, FrameLayout frameLayout, iu1 iu1Var) {
        this.c = xt1Var;
        this.a = frameLayout;
        this.b = iu1Var;
    }

    @Override // android.view.View$OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.a.getParent() != null) {
            this.a.removeOnLayoutChangeListener(this);
            this.c.O(this.b);
        }
    }
}
