package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import androidx.appcompat.app.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class qq3 implements View$OnClickListener {
    public final /* synthetic */ a a;
    public final /* synthetic */ View$OnClickListener b;

    public /* synthetic */ qq3(a aVar, View$OnClickListener view$OnClickListener) {
        this.a = aVar;
        this.b = view$OnClickListener;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        ar3.b(this.a, this.b, view);
    }
}
