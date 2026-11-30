package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.View$OnClickListener;
import androidx.appcompat.app.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class x85 implements View$OnClickListener {
    public final /* synthetic */ a95 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ a d;

    public /* synthetic */ x85(a95 a95Var, Activity activity, boolean z, a aVar) {
        this.a = a95Var;
        this.b = activity;
        this.c = z;
        this.d = aVar;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        a95.b(this.a, this.b, this.c, this.d, view);
    }
}
