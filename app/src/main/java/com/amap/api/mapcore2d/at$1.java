package com.amap.api.mapcore2d;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class at$1 implements Runnable {
    final /* synthetic */ at a;

    public at$1(at atVar) {
        this.a = atVar;
    }

    @Override // java.lang.Runnable
    public synchronized void run() {
        try {
            Collections.sort(at.a(this.a), this.a.b);
            Collections.sort(at.b(this.a), this.a.b);
            this.a.postInvalidate();
        } catch (Throwable th) {
            try {
                Cdo.c(th, "MapOverlayImageView", "changeOverlayIndex");
            } catch (Throwable unused) {
            }
        }
    }
}
