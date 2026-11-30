package com.tencent.liteav.audio;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface TXAudioEffectManager {
    void enableVoiceEarMonitor(boolean z);

    long getMusicCurrentPosInMS(int i);

    long getMusicDurationInMS(String str);

    int getMusicTrackCount(int i);

    void pausePlayMusic(int i);

    boolean preloadMusic(TXAudioEffectManager$AudioMusicParam tXAudioEffectManager$AudioMusicParam);

    void resumePlayMusic(int i);

    void seekMusicToPosInMS(int i, int i2);

    void setAllMusicVolume(int i);

    void setMusicObserver(int i, TXAudioEffectManager$TXMusicPlayObserver tXAudioEffectManager$TXMusicPlayObserver);

    void setMusicPitch(int i, float f);

    void setMusicPlayoutVolume(int i, int i2);

    void setMusicPublishVolume(int i, int i2);

    void setMusicScratchSpeedRate(int i, float f);

    void setMusicSpeedRate(int i, float f);

    void setMusicTrack(int i, int i2);

    void setPreloadObserver(TXAudioEffectManager$TXMusicPreloadObserver tXAudioEffectManager$TXMusicPreloadObserver);

    void setVoiceCaptureVolume(int i);

    void setVoiceChangerType(TXAudioEffectManager$TXVoiceChangerType tXAudioEffectManager$TXVoiceChangerType);

    void setVoiceEarMonitorVolume(int i);

    void setVoicePitch(double d);

    void setVoiceReverbType(TXAudioEffectManager$TXVoiceReverbType tXAudioEffectManager$TXVoiceReverbType);

    boolean startPlayMusic(TXAudioEffectManager$AudioMusicParam tXAudioEffectManager$AudioMusicParam);

    void stopPlayMusic(int i);
}
