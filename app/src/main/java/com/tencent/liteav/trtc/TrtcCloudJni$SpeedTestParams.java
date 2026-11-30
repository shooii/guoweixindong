package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCSpeedTestParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$SpeedTestParams {
    private final TRTCCloudDef$TRTCSpeedTestParams a;
    private final boolean b;

    public TrtcCloudJni$SpeedTestParams(int i, String str, String str2) {
        TRTCCloudDef$TRTCSpeedTestParams tRTCCloudDef$TRTCSpeedTestParams = new TRTCCloudDef$TRTCSpeedTestParams();
        this.a = tRTCCloudDef$TRTCSpeedTestParams;
        tRTCCloudDef$TRTCSpeedTestParams.sdkAppId = i;
        tRTCCloudDef$TRTCSpeedTestParams.userId = str;
        tRTCCloudDef$TRTCSpeedTestParams.userSig = str2;
        tRTCCloudDef$TRTCSpeedTestParams.scene = 1;
        this.b = true;
    }

    public int getExpectedDownBandwidth() {
        return this.a.expectedDownBandwidth;
    }

    public int getExpectedUpBandwidth() {
        return this.a.expectedUpBandwidth;
    }

    public boolean getIsCalledFromDeprecatedApi() {
        return this.b;
    }

    public int getSDKAppId() {
        return this.a.sdkAppId;
    }

    public int getScene() {
        return this.a.scene;
    }

    public String getUserId() {
        return this.a.userId;
    }

    public String getUserSig() {
        return this.a.userSig;
    }

    public TrtcCloudJni$SpeedTestParams(TRTCCloudDef$TRTCSpeedTestParams tRTCCloudDef$TRTCSpeedTestParams) {
        this.a = tRTCCloudDef$TRTCSpeedTestParams;
        this.b = false;
    }
}
