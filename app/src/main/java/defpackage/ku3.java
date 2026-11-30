package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import androidx.media3.ui.c$e;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ku3 implements View$OnClickListener {
    public final /* synthetic */ c$e a;
    public final /* synthetic */ int b;

    public /* synthetic */ ku3(c$e c_e, int i) {
        this.a = c_e;
        this.b = i;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        c$e.z(this.a, this.b, view);
    }
}
