package defpackage;

import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemSelectedListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wl2$b implements AdapterView$OnItemSelectedListener {
    public final /* synthetic */ wl2 a;

    public wl2$b(wl2 wl2Var) {
        this.a = wl2Var;
    }

    @Override // android.widget.AdapterView$OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        j41 j41Var;
        if (i == -1 || (j41Var = this.a.c) == null) {
            return;
        }
        j41Var.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView$OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
