package com.tencent.liteav.videoproducer.capture.b;

import android.hardware.camera2.CaptureRequest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class d implements Runnable {
    private final a$4 a;
    private final CaptureRequest b;

    private d(a$4 a_4, CaptureRequest captureRequest) {
        this.a = a_4;
        this.b = captureRequest;
    }

    public static Runnable a(a$4 a_4, CaptureRequest captureRequest) {
        return new d(a_4, captureRequest);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a$4.a(this.a, this.b);
    }
}
