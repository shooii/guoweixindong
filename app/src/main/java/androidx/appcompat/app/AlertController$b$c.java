package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AlertController$b$c implements AdapterView$OnItemClickListener {
    public final /* synthetic */ AlertController a;
    public final /* synthetic */ AlertController$b b;

    public AlertController$b$c(AlertController$b alertController$b, AlertController alertController) {
        this.b = alertController$b;
        this.a = alertController;
    }

    @Override // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.b.x.onClick(this.a.b, i);
        if (this.b.H) {
            return;
        }
        this.a.b.dismiss();
    }
}
