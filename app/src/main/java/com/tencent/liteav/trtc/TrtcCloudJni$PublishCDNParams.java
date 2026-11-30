package com.tencent.liteav.trtc;

import android.text.TextUtils;
import com.tencent.trtc.TRTCCloudDef$TRTCPublishCDNParam;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$PublishCDNParams {
    private TRTCCloudDef$TRTCPublishCDNParam a;

    public TrtcCloudJni$PublishCDNParams(TRTCCloudDef$TRTCPublishCDNParam tRTCCloudDef$TRTCPublishCDNParam) {
        this.a = tRTCCloudDef$TRTCPublishCDNParam;
    }

    public int getAppId() {
        return this.a.appId;
    }

    public int getBizId() {
        return this.a.bizId;
    }

    public String getStreamId() {
        return TextUtils.isEmpty(this.a.streamId) ? "" : this.a.streamId;
    }

    public String getUrl() {
        return TextUtils.isEmpty(this.a.url) ? "" : this.a.url;
    }
}
