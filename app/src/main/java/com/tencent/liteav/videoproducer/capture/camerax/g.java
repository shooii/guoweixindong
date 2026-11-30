package com.tencent.liteav.videoproducer.capture.camerax;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class g implements Runnable {
    private final CameraXController$CameraStateObserver a;
    private final int b;

    private g(CameraXController$CameraStateObserver cameraXController$CameraStateObserver, int i) {
        this.a = cameraXController$CameraStateObserver;
        this.b = i;
    }

    public static Runnable a(CameraXController$CameraStateObserver cameraXController$CameraStateObserver, int i) {
        return new g(cameraXController$CameraStateObserver, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraXController$CameraStateObserver.lambda$onChanged$0(this.a, this.b);
    }
}
