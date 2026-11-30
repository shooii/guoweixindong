package defpackage;

import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lc$h$a implements AdapterView$OnItemClickListener {
    public final /* synthetic */ lc a;
    public final /* synthetic */ lc$h b;

    public lc$h$a(lc$h lc_h, lc lcVar) {
        this.b = lc_h;
        this.a = lcVar;
    }

    @Override // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.b.K.setSelection(i);
        if (this.b.K.getOnItemClickListener() != null) {
            lc$h lc_h = this.b;
            lc_h.K.performItemClick(view, i, lc_h.H.getItemId(i));
        }
        this.b.dismiss();
    }
}
