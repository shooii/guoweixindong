package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCSpeedTestResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$SpeedTestResult {
    private TRTCCloudDef$TRTCSpeedTestResult a = new TRTCCloudDef$TRTCSpeedTestResult();

    public static /* synthetic */ TRTCCloudDef$TRTCSpeedTestResult a(TrtcCloudJni$SpeedTestResult trtcCloudJni$SpeedTestResult) {
        return trtcCloudJni$SpeedTestResult.a;
    }

    public static TrtcCloudJni$SpeedTestResult createSpeedTestResult(boolean z, String str, String str2, int i, float f, float f2, int i2, int i3, int i4, int i5, int i6) {
        TrtcCloudJni$SpeedTestResult trtcCloudJni$SpeedTestResult = new TrtcCloudJni$SpeedTestResult();
        TRTCCloudDef$TRTCSpeedTestResult tRTCCloudDef$TRTCSpeedTestResult = trtcCloudJni$SpeedTestResult.a;
        tRTCCloudDef$TRTCSpeedTestResult.success = z;
        tRTCCloudDef$TRTCSpeedTestResult.errMsg = str;
        tRTCCloudDef$TRTCSpeedTestResult.ip = str2;
        tRTCCloudDef$TRTCSpeedTestResult.quality = i;
        tRTCCloudDef$TRTCSpeedTestResult.upLostRate = f;
        tRTCCloudDef$TRTCSpeedTestResult.downLostRate = f2;
        tRTCCloudDef$TRTCSpeedTestResult.rtt = i2;
        tRTCCloudDef$TRTCSpeedTestResult.availableUpBandwidth = i3;
        tRTCCloudDef$TRTCSpeedTestResult.availableDownBandwidth = i4;
        tRTCCloudDef$TRTCSpeedTestResult.upJitter = i5;
        tRTCCloudDef$TRTCSpeedTestResult.downJitter = i6;
        return trtcCloudJni$SpeedTestResult;
    }
}
