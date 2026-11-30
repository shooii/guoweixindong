package com.iflytek.sparkchain.media.player;

import com.iflytek.sparkchain.core.media.player.PcmPlayer$PcmPlayerListener;
import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$c implements c {
    final /* synthetic */ PcmPlayer$PcmPlayerListener a;
    final /* synthetic */ b b;

    public b$c(b bVar, PcmPlayer$PcmPlayerListener pcmPlayer$PcmPlayerListener) {
        this.b = bVar;
        this.a = pcmPlayer$PcmPlayerListener;
    }

    @Override // com.iflytek.sparkchain.media.player.c
    public void onError(SpeechError speechError) {
        this.a.onError((com.iflytek.sparkchain.core.media.speech.SpeechError) speechError);
    }

    @Override // com.iflytek.sparkchain.media.player.c
    public void onPause() {
        this.a.onPaused();
    }

    @Override // com.iflytek.sparkchain.media.player.c
    public void onPercent(int i, int i2, int i3) {
        this.a.onPercent(i, i2, i3);
    }

    @Override // com.iflytek.sparkchain.media.player.c
    public void onResume() {
        this.a.onResume();
    }

    @Override // com.iflytek.sparkchain.media.player.c
    public void onStop() {
        this.a.onStoped();
    }
}
