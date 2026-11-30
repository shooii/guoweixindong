package com.tencent.liteav.audio;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXAudioEffectManagerImpl$MusicPreloadObserver {
    private TXAudioEffectManager$TXMusicPreloadObserver mObserver;

    public void onLoadError(long j, int i) {
        TXAudioEffectManager$TXMusicPreloadObserver tXAudioEffectManager$TXMusicPreloadObserver = this.mObserver;
        if (tXAudioEffectManager$TXMusicPreloadObserver != null) {
            tXAudioEffectManager$TXMusicPreloadObserver.onLoadError((int) j, i);
        }
    }

    public void onLoadProgress(long j, int i) {
        TXAudioEffectManager$TXMusicPreloadObserver tXAudioEffectManager$TXMusicPreloadObserver = this.mObserver;
        if (tXAudioEffectManager$TXMusicPreloadObserver != null) {
            tXAudioEffectManager$TXMusicPreloadObserver.onLoadProgress((int) j, i);
        }
    }

    public void setObserver(TXAudioEffectManager$TXMusicPreloadObserver tXAudioEffectManager$TXMusicPreloadObserver) {
        this.mObserver = tXAudioEffectManager$TXMusicPreloadObserver;
    }
}
