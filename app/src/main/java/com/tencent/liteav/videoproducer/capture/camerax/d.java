package com.tencent.liteav.videoproducer.capture.camerax;

import defpackage.yl2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class d implements Runnable {
    private final CameraXController a;
    private final yl2 b;
    private final int c;
    private final int d;

    private d(CameraXController cameraXController, yl2 yl2Var, int i, int i2) {
        this.a = cameraXController;
        this.b = yl2Var;
        this.c = i;
        this.d = i2;
    }

    public static Runnable a(CameraXController cameraXController, yl2 yl2Var, int i, int i2) {
        return new d(cameraXController, yl2Var, i, i2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraXController.a(this.a, this.b, this.c, this.d);
    }
}
