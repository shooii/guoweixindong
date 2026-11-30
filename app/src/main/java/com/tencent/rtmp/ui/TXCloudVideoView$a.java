package com.tencent.rtmp.ui;

import android.graphics.Point;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXCloudVideoView$a implements Runnable {
    final Point a;
    int b;
    int c;
    final /* synthetic */ TXCloudVideoView d;

    private TXCloudVideoView$a(TXCloudVideoView tXCloudVideoView) {
        this.d = tXCloudVideoView;
        this.a = new Point();
        this.b = 0;
        this.c = 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (TXCloudVideoView.access$100(this.d) != null) {
            AndroidViewEventListener androidViewEventListenerAccess$100 = TXCloudVideoView.access$100(this.d);
            Point point = this.a;
            androidViewEventListenerAccess$100.onTap(point.x, point.y, this.b, this.c);
        }
    }

    public /* synthetic */ TXCloudVideoView$a(TXCloudVideoView tXCloudVideoView, byte b) {
        this(tXCloudVideoView);
    }
}
