package com.tencent.liteav.videoproducer2.capture;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class g implements Runnable {
    private final NativeScreenCaptureListener a;
    private final boolean b;
    private final boolean c;

    private g(NativeScreenCaptureListener nativeScreenCaptureListener, boolean z, boolean z2) {
        this.a = nativeScreenCaptureListener;
        this.b = z;
        this.c = z2;
    }

    public static Runnable a(NativeScreenCaptureListener nativeScreenCaptureListener, boolean z, boolean z2) {
        return new g(nativeScreenCaptureListener, z, z2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeScreenCaptureListener.lambda$onStartFinish$1(this.a, this.b, this.c);
    }
}
