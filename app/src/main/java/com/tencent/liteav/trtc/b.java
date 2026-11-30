package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCScreenShareParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class b implements Runnable {
    private final TrtcCloudJni a;
    private final TRTCCloudDef$TRTCScreenShareParams b;

    private b(TrtcCloudJni trtcCloudJni, TRTCCloudDef$TRTCScreenShareParams tRTCCloudDef$TRTCScreenShareParams) {
        this.a = trtcCloudJni;
        this.b = tRTCCloudDef$TRTCScreenShareParams;
    }

    public static Runnable a(TrtcCloudJni trtcCloudJni, TRTCCloudDef$TRTCScreenShareParams tRTCCloudDef$TRTCScreenShareParams) {
        return new b(trtcCloudJni, tRTCCloudDef$TRTCScreenShareParams);
    }

    @Override // java.lang.Runnable
    public final void run() {
        TrtcCloudJni.lambda$startScreenCapture$1(this.a, this.b);
    }
}
