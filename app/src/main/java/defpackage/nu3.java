package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import androidx.media3.ui.c$k;
import androidx.media3.ui.c$l;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class nu3 implements View$OnClickListener {
    public final /* synthetic */ c$l a;
    public final /* synthetic */ fu3 b;
    public final /* synthetic */ d25 c;
    public final /* synthetic */ c$k d;

    public /* synthetic */ nu3(c$l c_l, fu3 fu3Var, d25 d25Var, c$k c_k) {
        this.a = c_l;
        this.b = fu3Var;
        this.c = d25Var;
        this.d = c_k;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        c$l.z(this.a, this.b, this.c, this.d, view);
    }
}
