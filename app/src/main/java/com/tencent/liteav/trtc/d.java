package com.tencent.liteav.trtc;

import android.graphics.Bitmap;
import com.tencent.trtc.TRTCCloudListener$TRTCSnapshotListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class d implements Runnable {
    private final TRTCCloudListener$TRTCSnapshotListener a;
    private final Bitmap b;

    private d(TRTCCloudListener$TRTCSnapshotListener tRTCCloudListener$TRTCSnapshotListener, Bitmap bitmap) {
        this.a = tRTCCloudListener$TRTCSnapshotListener;
        this.b = bitmap;
    }

    public static Runnable a(TRTCCloudListener$TRTCSnapshotListener tRTCCloudListener$TRTCSnapshotListener, Bitmap bitmap) {
        return new d(tRTCCloudListener$TRTCSnapshotListener, bitmap);
    }

    @Override // java.lang.Runnable
    public final void run() {
        TrtcCloudJni.lambda$onSnapshotComplete$2(this.a, this.b);
    }
}
