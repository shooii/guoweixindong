package com.tencent.liteav.videoproducer.capture.camerax;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CameraXController$SurfaceReleaseListener implements yj0 {
    private final Surface mSurface;
    final /* synthetic */ CameraXController this$0;

    public CameraXController$SurfaceReleaseListener(CameraXController cameraXController, Surface surface) {
        this.this$0 = cameraXController;
        this.mSurface = surface;
    }

    public /* bridge */ /* synthetic */ void accept(Object obj) {
        accept((wt4$g) obj);
    }

    public void accept(wt4$g wt4_g) {
        this.mSurface.release();
    }
}
