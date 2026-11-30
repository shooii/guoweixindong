package com.iflytek.sparkchain.media;

import com.iflytek.sparkchain.media.player.SimplePlayer$PlayerListener;
import com.iflytek.sparkchain.media.player.c;
import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SimplePlayerHelper$1 implements c {
    final /* synthetic */ SimplePlayerHelper this$0;
    final /* synthetic */ SimplePlayer$PlayerListener val$listener;

    public SimplePlayerHelper$1(SimplePlayerHelper simplePlayerHelper, SimplePlayer$PlayerListener simplePlayer$PlayerListener) {
        this.this$0 = simplePlayerHelper;
        this.val$listener = simplePlayer$PlayerListener;
    }

    @Override // com.iflytek.sparkchain.media.player.c
    public void onError(SpeechError speechError) {
        this.val$listener.onError(speechError.getErrorCode());
    }

    public void onFinish() {
        this.val$listener.onCompleted();
    }

    @Override // com.iflytek.sparkchain.media.player.c
    public void onPause() {
        this.val$listener.onPause();
    }

    public void onStart() {
        this.val$listener.onStart();
    }

    @Override // com.iflytek.sparkchain.media.player.c
    public void onStop() {
        this.val$listener.onStop();
    }

    @Override // com.iflytek.sparkchain.media.player.c
    public void onResume() {
    }

    @Override // com.iflytek.sparkchain.media.player.c
    public void onPercent(int i, int i2, int i3) {
    }
}
