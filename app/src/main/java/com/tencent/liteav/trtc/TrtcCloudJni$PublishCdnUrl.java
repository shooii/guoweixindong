package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCPublishCdnUrl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$PublishCdnUrl {
    private TRTCCloudDef$TRTCPublishCdnUrl a;

    public TrtcCloudJni$PublishCdnUrl(TRTCCloudDef$TRTCPublishCdnUrl tRTCCloudDef$TRTCPublishCdnUrl) {
        this.a = tRTCCloudDef$TRTCPublishCdnUrl;
    }

    public boolean getIsInternalLine() {
        return this.a.isInternalLine;
    }

    public String getRtmpUrl() {
        String str = this.a.rtmpUrl;
        return str != null ? str : "";
    }
}
