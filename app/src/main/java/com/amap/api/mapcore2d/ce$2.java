package com.amap.api.mapcore2d;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ce$2 implements View$OnClickListener {
    final /* synthetic */ ce a;

    public ce$2(ce ceVar) {
        this.a = ceVar;
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        ce.e(this.a).setImageBitmap(ce.f(this.a));
        ce ceVar = this.a;
        ceVar.a(ce.c(ceVar).getZoomLevel() - 1.0f);
        float zoomLevel = ce.c(this.a).getZoomLevel();
        float minZoomLevel = ((int) ce.c(this.a).getMinZoomLevel()) + 2;
        ce ceVar2 = this.a;
        if (zoomLevel < minZoomLevel) {
            ce.b(ceVar2).setImageBitmap(ce.h(this.a));
        } else {
            ce.b(ceVar2).setImageBitmap(ce.a(this.a));
        }
        ce.g(this.a).d();
    }
}
