package com.tencent.liteav.videoproducer.capture.b;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class c implements Runnable {
    private final a$4 a;
    private final TotalCaptureResult b;
    private final CaptureRequest c;

    private c(a$4 a_4, TotalCaptureResult totalCaptureResult, CaptureRequest captureRequest) {
        this.a = a_4;
        this.b = totalCaptureResult;
        this.c = captureRequest;
    }

    public static Runnable a(a$4 a_4, TotalCaptureResult totalCaptureResult, CaptureRequest captureRequest) {
        return new c(a_4, totalCaptureResult, captureRequest);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a$4.a(this.a, this.b, this.c);
    }
}
