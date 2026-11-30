package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class rl0 implements AdapterView$OnItemClickListener {
    public final /* synthetic */ ry4 a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ rl0(ry4 ry4Var, Activity activity) {
        this.a = ry4Var;
        this.b = activity;
    }

    @Override // android.widget.AdapterView$OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        sl0.a(this.a, this.b, adapterView, view, i, j);
    }
}
