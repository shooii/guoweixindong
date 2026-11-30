package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCVideoEncParam;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$VideoEncParams {
    private TRTCCloudDef$TRTCVideoEncParam a;

    public TrtcCloudJni$VideoEncParams(TRTCCloudDef$TRTCVideoEncParam tRTCCloudDef$TRTCVideoEncParam) {
        this.a = tRTCCloudDef$TRTCVideoEncParam;
    }

    public int getMinVideoBitrate() {
        return this.a.minVideoBitrate;
    }

    public int getVideoBitrate() {
        return this.a.videoBitrate;
    }

    public int getVideoFps() {
        return this.a.videoFps;
    }

    public int getVideoResolution() {
        return this.a.videoResolution;
    }

    public int getVideoResolutionMode() {
        return this.a.videoResolutionMode;
    }

    public boolean isEnableAdjustRes() {
        return this.a.enableAdjustRes;
    }
}
