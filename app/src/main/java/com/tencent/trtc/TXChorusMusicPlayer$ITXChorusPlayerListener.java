package com.tencent.trtc;

import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface TXChorusMusicPlayer$ITXChorusPlayerListener {
    void onChorusError(TXChorusMusicPlayer$TXChorusError tXChorusMusicPlayer$TXChorusError, String str);

    void onChorusMusicLoadProgress(String str, float f);

    void onChorusMusicLoadSucceed(String str, List<TXChorusMusicPlayer$TXLyricLine> list, List<TXChorusMusicPlayer$TXReferencePitch> list2);

    void onChorusPaused();

    void onChorusRequireLoadMusic(String str);

    void onChorusResumed();

    void onChorusStarted();

    void onChorusStopped(TXChorusMusicPlayer$TXChorusStopReason tXChorusMusicPlayer$TXChorusStopReason);

    void onMusicProgressUpdated(long j, long j2);

    void onNetworkQualityUpdated(int i, int i2, int i3);

    void onVoicePitchUpdated(int i, boolean z, long j);

    void onVoiceScoreUpdated(int i, int i2, int i3);

    void shouldDecryptAudioData(ByteBuffer byteBuffer);
}
