package com.tencent.liteav.videoproducer2.capture;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class i implements Runnable {
    private final NativeScreenCaptureListener a;

    private i(NativeScreenCaptureListener nativeScreenCaptureListener) {
        this.a = nativeScreenCaptureListener;
    }

    public static Runnable a(NativeScreenCaptureListener nativeScreenCaptureListener) {
        return new i(nativeScreenCaptureListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeScreenCaptureListener.access$lambda$1(this.a);
    }
}
