package com.amap.api.mapcore2d;

import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$2 extends Handler {
    String a = "onTouchHandler";
    final /* synthetic */ b b;

    public b$2(b bVar) {
        this.b = bVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        try {
            if (b.a(this.b) != null) {
                b.a(this.b).onTouch((MotionEvent) message.obj);
            }
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", this.a);
        }
    }
}
