package com.tencent.live2;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class V2TXLiveDef$V2TXLiveTranscodingConfig {
    public int audioBitrate;
    public int audioChannels;
    public int audioSampleRate;
    public int backgroundColor;
    public String backgroundImage;
    public ArrayList<V2TXLiveDef$V2TXLiveMixStream> mixStreams;
    public String outputStreamId;
    public int videoBitrate;
    public int videoFramerate;
    public int videoGOP;
    public int videoHeight;
    public int videoWidth;

    public V2TXLiveDef$V2TXLiveTranscodingConfig(V2TXLiveDef$V2TXLiveTranscodingConfig v2TXLiveDef$V2TXLiveTranscodingConfig) {
        this.videoWidth = v2TXLiveDef$V2TXLiveTranscodingConfig.videoWidth;
        this.videoHeight = v2TXLiveDef$V2TXLiveTranscodingConfig.videoHeight;
        this.videoBitrate = v2TXLiveDef$V2TXLiveTranscodingConfig.videoBitrate;
        this.videoFramerate = v2TXLiveDef$V2TXLiveTranscodingConfig.videoFramerate;
        this.videoGOP = v2TXLiveDef$V2TXLiveTranscodingConfig.videoGOP;
        this.backgroundColor = v2TXLiveDef$V2TXLiveTranscodingConfig.backgroundColor;
        this.backgroundImage = v2TXLiveDef$V2TXLiveTranscodingConfig.backgroundImage;
        this.audioSampleRate = v2TXLiveDef$V2TXLiveTranscodingConfig.audioSampleRate;
        this.audioBitrate = v2TXLiveDef$V2TXLiveTranscodingConfig.audioBitrate;
        this.audioChannels = v2TXLiveDef$V2TXLiveTranscodingConfig.audioChannels;
        this.outputStreamId = v2TXLiveDef$V2TXLiveTranscodingConfig.outputStreamId;
        this.mixStreams = new ArrayList<>(v2TXLiveDef$V2TXLiveTranscodingConfig.mixStreams);
    }

    public final String toString() {
        return "[videoWidth=" + this.videoWidth + "][videoHeight=" + this.videoHeight + "][videoBitrate=" + this.videoBitrate + "][videoFramerate=" + this.videoFramerate + "][videoGOP=" + this.videoGOP + "][backgroundColor=" + this.backgroundColor + "][backgroundImage='" + this.backgroundImage + "'][audioSampleRate=" + this.audioSampleRate + "][audioBitrate=" + this.audioBitrate + "][audioChannels=" + this.audioChannels + "][mixStreams=" + this.mixStreams + "][outputStreamId='" + this.outputStreamId + "']";
    }

    public V2TXLiveDef$V2TXLiveTranscodingConfig() {
        this.videoWidth = 0;
        this.videoHeight = 0;
        this.videoBitrate = 0;
        this.videoFramerate = 15;
        this.videoGOP = 2;
        this.backgroundColor = 0;
        this.audioSampleRate = 48000;
        this.audioBitrate = 64;
        this.audioChannels = 1;
        this.outputStreamId = null;
    }
}
