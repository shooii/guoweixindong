package com.tencent.liteav.videoproducer2.capture;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class b implements Runnable {
    private final NativeCameraCaptureListener a;
    private final int b;

    private b(NativeCameraCaptureListener nativeCameraCaptureListener, int i) {
        this.a = nativeCameraCaptureListener;
        this.b = i;
    }

    public static Runnable a(NativeCameraCaptureListener nativeCameraCaptureListener, int i) {
        return new b(nativeCameraCaptureListener, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeCameraCaptureListener.lambda$onCameraError$1(this.a, this.b);
    }
}
