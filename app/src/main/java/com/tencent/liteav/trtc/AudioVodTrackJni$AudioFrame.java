package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCCloudDef$TRTCAudioFrame;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AudioVodTrackJni$AudioFrame {
    private TRTCCloudDef$TRTCAudioFrame a;

    public AudioVodTrackJni$AudioFrame(TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame) {
        this.a = tRTCCloudDef$TRTCAudioFrame;
    }

    public int getChannel() {
        return this.a.channel;
    }

    public byte[] getData() {
        return this.a.data;
    }

    public int getSampleRate() {
        return this.a.sampleRate;
    }

    public long getTimestamp() {
        return this.a.timestamp;
    }
}
