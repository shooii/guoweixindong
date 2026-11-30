package com.tencent.liteav.sdkcommon;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class k implements View$OnClickListener {
    private final g a;

    private k(g gVar) {
        this.a = gVar;
    }

    public static View$OnClickListener a(g gVar) {
        return new k(gVar);
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        this.a.a(false);
    }
}
