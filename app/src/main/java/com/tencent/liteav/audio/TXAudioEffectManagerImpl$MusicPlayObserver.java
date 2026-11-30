package com.tencent.liteav.audio;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXAudioEffectManagerImpl$MusicPlayObserver {
    private final HashMap<Long, TXAudioEffectManager$TXMusicPlayObserver> mObserverMap = new HashMap<>();

    public void addObserver(long j, TXAudioEffectManager$TXMusicPlayObserver tXAudioEffectManager$TXMusicPlayObserver) {
        if (tXAudioEffectManager$TXMusicPlayObserver == null) {
            return;
        }
        synchronized (this) {
            this.mObserverMap.put(Long.valueOf(j), tXAudioEffectManager$TXMusicPlayObserver);
        }
    }

    public void onComplete(long j, int i) {
        TXAudioEffectManager$TXMusicPlayObserver tXAudioEffectManager$TXMusicPlayObserver;
        synchronized (this) {
            tXAudioEffectManager$TXMusicPlayObserver = this.mObserverMap.get(Long.valueOf(j));
        }
        if (tXAudioEffectManager$TXMusicPlayObserver != null) {
            tXAudioEffectManager$TXMusicPlayObserver.onComplete((int) j, i);
        }
    }

    public void onPlayProgress(long j, long j2, long j3) {
        TXAudioEffectManager$TXMusicPlayObserver tXAudioEffectManager$TXMusicPlayObserver;
        synchronized (this) {
            tXAudioEffectManager$TXMusicPlayObserver = this.mObserverMap.get(Long.valueOf(j));
        }
        if (tXAudioEffectManager$TXMusicPlayObserver != null) {
            tXAudioEffectManager$TXMusicPlayObserver.onPlayProgress((int) j, j2, j3);
        }
    }

    public void onStart(long j, int i) {
        TXAudioEffectManager$TXMusicPlayObserver tXAudioEffectManager$TXMusicPlayObserver;
        synchronized (this) {
            tXAudioEffectManager$TXMusicPlayObserver = this.mObserverMap.get(Long.valueOf(j));
        }
        if (tXAudioEffectManager$TXMusicPlayObserver != null) {
            tXAudioEffectManager$TXMusicPlayObserver.onStart((int) j, i);
        }
    }

    public void removeObserver(long j) {
        synchronized (this) {
            this.mObserverMap.remove(Long.valueOf(j));
        }
    }
}
