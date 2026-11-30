package com.tencent.liteav.audio;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXAudioEffectManagerImpl$AudioBgmParams {
    private TXAudioEffectManager$AudioMusicParam mParams;

    public TXAudioEffectManagerImpl$AudioBgmParams(TXAudioEffectManager$AudioMusicParam tXAudioEffectManager$AudioMusicParam) {
        this.mParams = tXAudioEffectManager$AudioMusicParam;
    }

    public long getEndTimeMS() {
        return this.mParams.endTimeMS;
    }

    public int getLoopCount() {
        return this.mParams.loopCount;
    }

    public String getPath() {
        return this.mParams.path;
    }

    public long getStartTimeMS() {
        return this.mParams.startTimeMS;
    }

    public boolean isPublish() {
        return this.mParams.publish;
    }
}
