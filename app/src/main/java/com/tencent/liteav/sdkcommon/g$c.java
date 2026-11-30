package com.tencent.liteav.sdkcommon;

import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemSelectedListener;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class g$c implements AdapterView$OnItemSelectedListener {
    final /* synthetic */ g a;

    private g$c(g gVar) {
        this.a = gVar;
    }

    @Override // android.widget.AdapterView$OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        if (view == null) {
            return;
        }
        ((TextView) view).setTextColor(-65536);
        g gVar = this.a;
        gVar.l = gVar.e.getItem(i);
        this.a.o.a(i);
    }

    public /* synthetic */ g$c(g gVar, byte b) {
        this(gVar);
    }

    @Override // android.widget.AdapterView$OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }
}
