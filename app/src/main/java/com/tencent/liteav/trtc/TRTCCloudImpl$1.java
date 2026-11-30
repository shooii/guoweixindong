package com.tencent.liteav.trtc;

import com.tencent.liteav.audio.TXAudioEffectManager$TXMusicPlayObserver;
import com.tencent.trtc.TRTCCloudListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TRTCCloudImpl$1 implements TXAudioEffectManager$TXMusicPlayObserver {
    final /* synthetic */ int a;
    final /* synthetic */ TRTCCloudImpl b;

    public TRTCCloudImpl$1(TRTCCloudImpl tRTCCloudImpl, int i) {
        this.b = tRTCCloudImpl;
        this.a = i;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager$TXMusicPlayObserver
    public final void onComplete(int i, int i2) {
        TRTCCloudListener tRTCCloudListenerA = TRTCCloudImpl.a(this.b);
        if (tRTCCloudListenerA != null) {
            tRTCCloudListenerA.onAudioEffectFinished(this.a, i2);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager$TXMusicPlayObserver
    public final void onStart(int i, int i2) {
        TRTCCloudListener tRTCCloudListenerA = TRTCCloudImpl.a(this.b);
        if (tRTCCloudListenerA == null || i2 >= 0) {
            return;
        }
        tRTCCloudListenerA.onAudioEffectFinished(this.a, i2);
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager$TXMusicPlayObserver
    public final void onPlayProgress(int i, long j, long j2) {
    }
}
