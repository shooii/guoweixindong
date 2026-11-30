package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCPublishCdnUrl;
import com.tencent.trtc.TRTCCloudDef$TRTCPublishTarget;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$PublishTarget {
    private TRTCCloudDef$TRTCPublishTarget a;

    public TrtcCloudJni$PublishTarget(TRTCCloudDef$TRTCPublishTarget tRTCCloudDef$TRTCPublishTarget) {
        this.a = tRTCCloudDef$TRTCPublishTarget;
    }

    public int getMode() {
        return this.a.mode;
    }

    public TrtcCloudJni$PublishCdnUrl[] getPublishCdnUrls() {
        ArrayList<TRTCCloudDef$TRTCPublishCdnUrl> arrayList = this.a.cdnUrlList;
        if (arrayList == null) {
            return null;
        }
        TrtcCloudJni$PublishCdnUrl[] trtcCloudJni$PublishCdnUrlArr = new TrtcCloudJni$PublishCdnUrl[arrayList.size()];
        for (int i = 0; i < this.a.cdnUrlList.size(); i++) {
            trtcCloudJni$PublishCdnUrlArr[i] = new TrtcCloudJni$PublishCdnUrl(this.a.cdnUrlList.get(i));
        }
        return trtcCloudJni$PublishCdnUrlArr;
    }

    public TrtcCloudJni$TRTCUser getTRTCUser() {
        return new TrtcCloudJni$TRTCUser(this.a.mixStreamIdentity);
    }
}
