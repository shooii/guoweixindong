package com.tencent.liteav.trtc;

import com.tencent.trtc.TXChorusMusicPlayer$ITXChorusPlayerListener;
import com.tencent.trtc.TXChorusMusicPlayer$TXLyricLine;
import com.tencent.trtc.TXChorusMusicPlayer$TXReferencePitch;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXChorusMusicPlayerImpl$ChorusPlayerListener {
    TXChorusMusicPlayer$ITXChorusPlayerListener a;

    private TXChorusMusicPlayerImpl$ChorusPlayerListener() {
        this.a = null;
    }

    public void onChorusError(int i, String str) {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onChorusError(TXChorusMusicPlayerImpl.access$100(i), str);
        }
    }

    public void onChorusMusicLoadProgress(String str, float f) {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onChorusMusicLoadProgress(str, f);
        }
    }

    public void onChorusMusicLoadSucceed(String str, List<TXChorusMusicPlayer$TXLyricLine> list, List<TXChorusMusicPlayer$TXReferencePitch> list2) {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onChorusMusicLoadSucceed(str, list, list2);
        }
    }

    public void onChorusPaused() {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onChorusPaused();
        }
    }

    public void onChorusRequireLoadMusic(String str) {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onChorusRequireLoadMusic(str);
        }
    }

    public void onChorusResumed() {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onChorusResumed();
        }
    }

    public void onChorusStarted() {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onChorusStarted();
        }
    }

    public void onChorusStopped(int i) {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onChorusStopped(TXChorusMusicPlayerImpl.access$200(i));
        }
    }

    public void onMusicProgressUpdated(long j, long j2) {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onMusicProgressUpdated(j, j2);
        }
    }

    public void onNetworkQualityUpdated(int i, int i2, int i3) {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onNetworkQualityUpdated(i, i2, i3);
        }
    }

    public void onVoicePitchUpdated(int i, boolean z, long j) {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onVoicePitchUpdated(i, z, j);
        }
    }

    public void onVoiceScoreUpdated(int i, int i2, int i3) {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.onVoiceScoreUpdated(i, i2, i3);
        }
    }

    public void shouldDecryptAudioData(ByteBuffer byteBuffer) {
        TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener = this.a;
        if (tXChorusMusicPlayer$ITXChorusPlayerListener != null) {
            tXChorusMusicPlayer$ITXChorusPlayerListener.shouldDecryptAudioData(byteBuffer);
        }
    }

    public /* synthetic */ TXChorusMusicPlayerImpl$ChorusPlayerListener(byte b) {
        this();
    }
}
