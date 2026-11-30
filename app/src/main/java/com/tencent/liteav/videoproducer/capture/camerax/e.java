package com.tencent.liteav.videoproducer.capture.camerax;

import defpackage.yl2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class e implements Runnable {
    private final CameraXController a;
    private final String b;
    private final yl2 c;
    private final String d;

    private e(CameraXController cameraXController, String str, yl2 yl2Var, String str2) {
        this.a = cameraXController;
        this.b = str;
        this.c = yl2Var;
        this.d = str2;
    }

    public static Runnable a(CameraXController cameraXController, String str, yl2 yl2Var, String str2) {
        return new e(cameraXController, str, yl2Var, str2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CameraXController.a(this.a, this.b, this.c, this.d);
    }
}
