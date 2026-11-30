package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AlertController$b$d implements AdapterView$OnItemClickListener {
    public final /* synthetic */ AlertController$RecycleListView a;
    public final /* synthetic */ AlertController b;
    public final /* synthetic */ AlertController$b c;

    public AlertController$b$d(AlertController$b alertController$b, AlertController$RecycleListView alertController$RecycleListView, AlertController alertController) {
        this.c = alertController$b;
        this.a = alertController$RecycleListView;
        this.b = alertController;
    }

    @Override // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        boolean[] zArr = this.c.F;
        if (zArr != null) {
            zArr[i] = this.a.isItemChecked(i);
        }
        this.c.J.onClick(this.b.b, i, this.a.isItemChecked(i));
    }
}
