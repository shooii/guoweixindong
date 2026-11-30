package com.tencent.rtmp.ui;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class b implements Runnable {
    private final TXCloudVideoView a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;

    private b(TXCloudVideoView tXCloudVideoView, int i, int i2, int i3, int i4) {
        this.a = tXCloudVideoView;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public static Runnable a(TXCloudVideoView tXCloudVideoView, int i, int i2, int i3, int i4) {
        return new b(tXCloudVideoView, i, i2, i3, i4);
    }

    @Override // java.lang.Runnable
    public final void run() {
        TXCloudVideoView.lambda$setBackgroundColorForInternalView$0(this.a, this.b, this.c, this.d, this.e);
    }
}
