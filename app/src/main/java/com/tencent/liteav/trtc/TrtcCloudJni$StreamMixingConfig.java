package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCStreamMixingConfig;
import com.tencent.trtc.TRTCCloudDef$TRTCUser;
import com.tencent.trtc.TRTCCloudDef$TRTCVideoLayout;
import com.tencent.trtc.TRTCCloudDef$TRTCWatermark;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$StreamMixingConfig {
    private TRTCCloudDef$TRTCStreamMixingConfig a;

    public TrtcCloudJni$StreamMixingConfig(TRTCCloudDef$TRTCStreamMixingConfig tRTCCloudDef$TRTCStreamMixingConfig) {
        this.a = tRTCCloudDef$TRTCStreamMixingConfig;
    }

    public TrtcCloudJni$TRTCUser[] getAudioMixUserList() {
        ArrayList<TRTCCloudDef$TRTCUser> arrayList = this.a.audioMixUserList;
        if (arrayList == null) {
            return null;
        }
        TrtcCloudJni$TRTCUser[] trtcCloudJni$TRTCUserArr = new TrtcCloudJni$TRTCUser[arrayList.size()];
        for (int i = 0; i < this.a.audioMixUserList.size(); i++) {
            trtcCloudJni$TRTCUserArr[i] = new TrtcCloudJni$TRTCUser(this.a.audioMixUserList.get(i));
        }
        return trtcCloudJni$TRTCUserArr;
    }

    public int getBackgroundColor() {
        return this.a.backgroundColor;
    }

    public String getBackgroundImage() {
        String str = this.a.backgroundImage;
        return str != null ? str : "";
    }

    public TrtcCloudJni$VideoLayout[] getVideoLayoutList() {
        ArrayList<TRTCCloudDef$TRTCVideoLayout> arrayList = this.a.videoLayoutList;
        if (arrayList == null) {
            return null;
        }
        TrtcCloudJni$VideoLayout[] trtcCloudJni$VideoLayoutArr = new TrtcCloudJni$VideoLayout[arrayList.size()];
        for (int i = 0; i < this.a.videoLayoutList.size(); i++) {
            trtcCloudJni$VideoLayoutArr[i] = new TrtcCloudJni$VideoLayout(this.a.videoLayoutList.get(i));
        }
        return trtcCloudJni$VideoLayoutArr;
    }

    public TrtcCloudJni$Watermark[] getWatermarkList() {
        ArrayList<TRTCCloudDef$TRTCWatermark> arrayList = this.a.watermarkList;
        if (arrayList == null) {
            return null;
        }
        TrtcCloudJni$Watermark[] trtcCloudJni$WatermarkArr = new TrtcCloudJni$Watermark[arrayList.size()];
        for (int i = 0; i < this.a.watermarkList.size(); i++) {
            trtcCloudJni$WatermarkArr[i] = new TrtcCloudJni$Watermark(this.a.watermarkList.get(i));
        }
        return trtcCloudJni$WatermarkArr;
    }
}
