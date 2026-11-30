package com.tencent.liteav.trtc;

import android.text.TextUtils;
import com.tencent.trtc.TRTCCloudDef$TRTCMixUser;
import com.tencent.trtc.TRTCCloudDef$TRTCTranscodingConfig;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$TranscodingConfig {
    private TRTCCloudDef$TRTCTranscodingConfig a;

    public TrtcCloudJni$TranscodingConfig(TRTCCloudDef$TRTCTranscodingConfig tRTCCloudDef$TRTCTranscodingConfig) {
        this.a = tRTCCloudDef$TRTCTranscodingConfig;
    }

    public int getAppId() {
        return this.a.appId;
    }

    public int getAudioBitrate() {
        return this.a.audioBitrate;
    }

    public int getAudioChannels() {
        return this.a.audioChannels;
    }

    public int getAudioSampleRate() {
        return this.a.audioSampleRate;
    }

    public int getBackgroundColor() {
        return this.a.backgroundColor;
    }

    public String getBackgroundImage() {
        return TextUtils.isEmpty(this.a.backgroundImage) ? "" : this.a.backgroundImage;
    }

    public int getBizId() {
        return this.a.bizId;
    }

    public TrtcCloudJni$MixUser[] getMixUsers() {
        ArrayList<TRTCCloudDef$TRTCMixUser> arrayList = this.a.mixUsers;
        if (arrayList == null) {
            return null;
        }
        TrtcCloudJni$MixUser[] trtcCloudJni$MixUserArr = new TrtcCloudJni$MixUser[arrayList.size()];
        for (int i = 0; i < this.a.mixUsers.size(); i++) {
            trtcCloudJni$MixUserArr[i] = new TrtcCloudJni$MixUser(this.a.mixUsers.get(i), (byte) 0);
        }
        return trtcCloudJni$MixUserArr;
    }

    public int getMode() {
        return this.a.mode;
    }

    public String getStreamId() {
        return TextUtils.isEmpty(this.a.streamId) ? "" : this.a.streamId;
    }

    public int getVideoBitrate() {
        return this.a.videoBitrate;
    }

    public int getVideoFramerate() {
        return this.a.videoFramerate;
    }

    public int getVideoGOP() {
        return this.a.videoGOP;
    }

    public int getVideoHeight() {
        return this.a.videoHeight;
    }

    public String getVideoSeiParams() {
        return TextUtils.isEmpty(this.a.videoSeiParams) ? "" : this.a.videoSeiParams;
    }

    public int getVideoWidth() {
        return this.a.videoWidth;
    }
}
