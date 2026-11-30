package com.tencent.rtmp.ui;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class a implements Runnable {
    private final TXCloudVideoView a;

    private a(TXCloudVideoView tXCloudVideoView) {
        this.a = tXCloudVideoView;
    }

    public static Runnable a(TXCloudVideoView tXCloudVideoView) {
        return new a(tXCloudVideoView);
    }

    @Override // java.lang.Runnable
    public final void run() {
        TXCloudVideoView.access$lambda$0(this.a);
    }
}
