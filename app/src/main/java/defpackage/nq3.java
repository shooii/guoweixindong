package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.View$OnClickListener;
import androidx.appcompat.app.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class nq3 implements View$OnClickListener {
    public final /* synthetic */ a a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ nq3(a aVar, Activity activity) {
        this.a = aVar;
        this.b = activity;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        ar3.e(this.a, this.b, view);
    }
}
