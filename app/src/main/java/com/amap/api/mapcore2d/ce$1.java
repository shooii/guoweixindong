package com.amap.api.mapcore2d;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ce$1 implements View$OnClickListener {
    final /* synthetic */ ce a;

    public ce$1(ce ceVar) {
        this.a = ceVar;
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        ce.b(this.a).setImageBitmap(ce.a(this.a));
        float zoomLevel = ce.c(this.a).getZoomLevel();
        float maxZoomLevel = ((int) ce.c(this.a).getMaxZoomLevel()) - 2;
        ce ceVar = this.a;
        if (zoomLevel > maxZoomLevel) {
            ce.e(ceVar).setImageBitmap(ce.d(this.a));
        } else {
            ce.e(ceVar).setImageBitmap(ce.f(this.a));
        }
        ce ceVar2 = this.a;
        ceVar2.a(ce.c(ceVar2).getZoomLevel() + 1.0f);
        ce.g(this.a).c();
    }
}
