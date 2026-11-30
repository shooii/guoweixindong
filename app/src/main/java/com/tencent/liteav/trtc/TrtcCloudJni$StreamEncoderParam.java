package com.tencent.liteav.trtc;

import android.text.TextUtils;
import com.tencent.trtc.TRTCCloudDef$TRTCStreamEncoderParam;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$StreamEncoderParam {
    private TRTCCloudDef$TRTCStreamEncoderParam a;

    public TrtcCloudJni$StreamEncoderParam(TRTCCloudDef$TRTCStreamEncoderParam tRTCCloudDef$TRTCStreamEncoderParam) {
        this.a = tRTCCloudDef$TRTCStreamEncoderParam;
    }

    public int getAudioEncodedChannelNum() {
        return this.a.audioEncodedChannelNum;
    }

    public int getAudioEncodedCodecType() {
        return this.a.audioEncodedCodecType;
    }

    public int getAudioEncodedKbps() {
        return this.a.audioEncodedKbps;
    }

    public int getAudioEncodedSampleRate() {
        return this.a.audioEncodedSampleRate;
    }

    public int getVideoEncodedCodecType() {
        return this.a.videoEncodedCodecType;
    }

    public int getVideoEncodedFPS() {
        return this.a.videoEncodedFPS;
    }

    public int getVideoEncodedGOP() {
        return this.a.videoEncodedGOP;
    }

    public int getVideoEncodedHeight() {
        return this.a.videoEncodedHeight;
    }

    public int getVideoEncodedKbps() {
        return this.a.videoEncodedKbps;
    }

    public int getVideoEncodedWidth() {
        return this.a.videoEncodedWidth;
    }

    public String getVideoSeiParams() {
        return TextUtils.isEmpty(this.a.videoSeiParams) ? "" : this.a.videoSeiParams;
    }
}
