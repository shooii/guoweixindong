package defpackage;

import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemLongClickListener;
import net.bitdynamic.bitdynamicapp.view.CallTranslateActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class hx implements AdapterView$OnItemLongClickListener {
    public final /* synthetic */ CallTranslateActivity a;

    public /* synthetic */ hx(CallTranslateActivity callTranslateActivity) {
        this.a = callTranslateActivity;
    }

    @Override // android.widget.AdapterView$OnItemLongClickListener
    public final boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        return CallTranslateActivity.L0(this.a, adapterView, view, i, j);
    }
}
