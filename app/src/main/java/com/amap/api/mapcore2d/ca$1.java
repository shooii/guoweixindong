package com.amap.api.mapcore2d;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ca$1 extends Handler {
    final /* synthetic */ ca a;

    public ca$1(ca caVar) {
        this.a = caVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message == null || ca.a(this.a) == null) {
            return;
        }
        try {
            int i = message.what;
            if (i == 0) {
                ca.a(this.a).showZoomControlsEnabled(ca.b(this.a));
                return;
            }
            if (i == 1) {
                ca.a(this.a).showScaleEnabled(ca.c(this.a));
            } else if (i == 2) {
                ca.a(this.a).showCompassEnabled(ca.d(this.a));
            } else {
                if (i != 3) {
                    return;
                }
                ca.a(this.a).showMyLocationButtonEnabled(ca.e(this.a));
            }
        } catch (Throwable th) {
            cm.a(th, "UiSettingsDelegateImp", "handle_handleMessage");
        }
    }
}
