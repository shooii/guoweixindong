package com.tencent.liteav.sdkcommon;

import android.view.View;
import android.view.View$OnClickListener;
import android.view.ViewGroup$LayoutParams;
import android.view.WindowManager$LayoutParams;
import android.widget.Button;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class j implements View$OnClickListener {
    private final g a;
    private final Button b;

    private j(g gVar, Button button) {
        this.a = gVar;
        this.b = button;
    }

    public static View$OnClickListener a(g gVar, Button button) {
        return new j(gVar, button);
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        g gVar = this.a;
        boolean z = gVar.m;
        WindowManager$LayoutParams windowManager$LayoutParams = gVar.b;
        if (z) {
            int i = gVar.n;
            windowManager$LayoutParams.height = i;
            int i2 = windowManager$LayoutParams.y;
            int i3 = i + i2;
            int i4 = gVar.a.heightPixels;
            if (i3 > i4) {
                windowManager$LayoutParams.height = i4 - i2;
            }
        } else {
            windowManager$LayoutParams.height = gVar.n / 2;
        }
        gVar.m = !z;
        gVar.f.updateViewLayout(gVar.g, windowManager$LayoutParams);
        ViewGroup$LayoutParams layoutParams = gVar.k.getLayoutParams();
        layoutParams.height = gVar.b();
        gVar.k.setLayoutParams(layoutParams);
        gVar.d.post(l.a(gVar));
    }
}
