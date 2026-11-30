package com.amap.api.mapcore2d;

import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$1 extends TimerTask {
    final /* synthetic */ b a;

    public b$1(b bVar) {
        this.a = bVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            this.a.k.sendEmptyMessage(19);
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "TimerTask run");
        }
    }
}
