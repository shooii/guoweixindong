package defpackage;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hm0$b extends DataSetObserver {
    public final /* synthetic */ hm0 a;

    public hm0$b(hm0 hm0Var) {
        this.a = hm0Var;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        hm0 hm0Var = this.a;
        hm0Var.a = true;
        hm0Var.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        hm0 hm0Var = this.a;
        hm0Var.a = false;
        hm0Var.notifyDataSetInvalidated();
    }
}
