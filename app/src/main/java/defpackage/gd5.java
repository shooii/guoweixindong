package defpackage;

import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class gd5 implements AdapterView$OnItemClickListener {
    public final /* synthetic */ id5 a;

    public /* synthetic */ gd5(id5 id5Var) {
        this.a = id5Var;
    }

    @Override // android.widget.AdapterView$OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        id5.O1(this.a, adapterView, view, i, j);
    }
}
