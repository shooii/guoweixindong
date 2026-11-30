package com.tencent.liteav.videoconsumer.renderer;

import android.view.View;
import android.view.View$OnLayoutChangeListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e$2 implements View$OnLayoutChangeListener {
    final /* synthetic */ e a;

    public e$2(e eVar) {
        this.a = eVar;
    }

    @Override // android.view.View$OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (e.f(this.a)) {
            if (e.g(this.a).width == view.getWidth() && e.g(this.a).height == view.getHeight()) {
                return;
            }
            e.h(this.a);
        }
    }
}
