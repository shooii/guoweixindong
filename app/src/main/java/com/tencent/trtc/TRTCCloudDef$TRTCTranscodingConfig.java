package com.tencent.trtc;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TRTCCloudDef$TRTCTranscodingConfig {
    public int appId;
    public int audioBitrate;
    public int audioChannels;
    public int audioCodec;
    public int audioSampleRate;
    public int backgroundColor;
    public String backgroundImage;
    public int bizId;
    public ArrayList<TRTCCloudDef$TRTCMixUser> mixUsers;
    public int mode;
    public String streamId;
    public int videoBitrate;
    public int videoFramerate;
    public int videoGOP;
    public int videoHeight;
    public String videoSeiParams;
    public int videoWidth;

    public TRTCCloudDef$TRTCTranscodingConfig(TRTCCloudDef$TRTCTranscodingConfig tRTCCloudDef$TRTCTranscodingConfig) {
        this.appId = tRTCCloudDef$TRTCTranscodingConfig.appId;
        this.bizId = tRTCCloudDef$TRTCTranscodingConfig.bizId;
        this.mode = tRTCCloudDef$TRTCTranscodingConfig.mode;
        this.videoWidth = tRTCCloudDef$TRTCTranscodingConfig.videoWidth;
        this.videoHeight = tRTCCloudDef$TRTCTranscodingConfig.videoHeight;
        this.videoBitrate = tRTCCloudDef$TRTCTranscodingConfig.videoBitrate;
        this.videoFramerate = tRTCCloudDef$TRTCTranscodingConfig.videoFramerate;
        this.videoGOP = tRTCCloudDef$TRTCTranscodingConfig.videoGOP;
        this.backgroundColor = tRTCCloudDef$TRTCTranscodingConfig.backgroundColor;
        this.backgroundImage = tRTCCloudDef$TRTCTranscodingConfig.backgroundImage;
        this.audioSampleRate = tRTCCloudDef$TRTCTranscodingConfig.audioSampleRate;
        this.audioBitrate = tRTCCloudDef$TRTCTranscodingConfig.audioBitrate;
        this.audioChannels = tRTCCloudDef$TRTCTranscodingConfig.audioChannels;
        this.audioCodec = tRTCCloudDef$TRTCTranscodingConfig.audioCodec;
        this.streamId = tRTCCloudDef$TRTCTranscodingConfig.streamId;
        this.videoSeiParams = tRTCCloudDef$TRTCTranscodingConfig.videoSeiParams;
        this.mixUsers = new ArrayList<>(tRTCCloudDef$TRTCTranscodingConfig.mixUsers);
    }

    public String toString() {
        return "appId=" + this.appId + ", bizId=" + this.bizId + ", mode=" + this.mode + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", videoBitrate=" + this.videoBitrate + ", videoFramerate=" + this.videoFramerate + ", videoGOP=" + this.videoGOP + ", backgroundColor=" + this.backgroundColor + ", backgroundImage=" + this.backgroundImage + ", audioSampleRate=" + this.audioSampleRate + ", audioBitrate=" + this.audioBitrate + ", audioChannels=" + this.audioChannels + ", audioCodec=" + this.audioCodec + ", streamId=" + this.streamId + ", videoSeiParams=" + this.videoSeiParams + ", mixUsers=" + this.mixUsers;
    }

    public TRTCCloudDef$TRTCTranscodingConfig() {
        this.mode = 0;
        this.videoWidth = 0;
        this.videoHeight = 0;
        this.videoBitrate = 0;
        this.videoFramerate = 15;
        this.videoGOP = 2;
        this.backgroundColor = 0;
        this.backgroundImage = null;
        this.audioSampleRate = 48000;
        this.audioBitrate = 64;
        this.audioChannels = 1;
        this.audioCodec = 0;
        this.streamId = null;
        this.videoSeiParams = null;
    }
}
