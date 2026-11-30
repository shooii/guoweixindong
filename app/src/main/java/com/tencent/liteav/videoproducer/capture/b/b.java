package com.tencent.liteav.videoproducer.capture.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class b implements Runnable {
    private final a a;
    private final int b;

    private b(a aVar, int i) {
        this.a = aVar;
        this.b = i;
    }

    public static Runnable a(a aVar, int i) {
        return new b(aVar, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b);
    }
}
