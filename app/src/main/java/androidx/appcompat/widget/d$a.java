package androidx.appcompat.widget;

import android.R$id;
import android.view.View;
import android.view.View$OnClickListener;
import android.view.Window$Callback;
import defpackage.o2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$a implements View$OnClickListener {
    public final o2 a;
    public final /* synthetic */ d b;

    public d$a(d dVar) {
        this.b = dVar;
        this.a = new o2(dVar.a.getContext(), 0, R$id.home, 0, 0, dVar.i);
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        d dVar = this.b;
        Window$Callback window$Callback = dVar.l;
        if (window$Callback == null || !dVar.m) {
            return;
        }
        window$Callback.onMenuItemSelected(0, this.a);
    }
}
