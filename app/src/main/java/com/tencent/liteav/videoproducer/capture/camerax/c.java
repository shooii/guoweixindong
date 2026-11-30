package com.tencent.liteav.videoproducer.capture.camerax;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class c implements Runnable {
    private final CameraXController a;
    private final CountDownLatch b;

    private c(CameraXController cameraXController, CountDownLatch countDownLatch) {
        this.a = cameraXController;
        this.b = countDownLatch;
    }

    public static Runnable a(CameraXController cameraXController, CountDownLatch countDownLatch) {
        return new c(cameraXController, countDownLatch);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraXController.a(this.a, this.b);
    }
}
