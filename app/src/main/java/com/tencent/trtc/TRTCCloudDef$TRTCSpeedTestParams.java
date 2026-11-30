package com.tencent.trtc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TRTCCloudDef$TRTCSpeedTestParams {
    public int expectedDownBandwidth;
    public int expectedUpBandwidth;
    public int scene;
    public int sdkAppId;
    public String userId;
    public String userSig;

    public String toString() {
        return "sdkAppId:" + this.sdkAppId + " userId:" + this.userId + " expectedUpBandwidth:" + this.expectedDownBandwidth + " expectedDownBandwidth:" + this.expectedDownBandwidth + " scene:" + this.scene;
    }
}
