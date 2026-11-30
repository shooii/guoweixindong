package com.iflytek.sparkchain.media.player;

import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface c {
    void onError(SpeechError speechError);

    void onPause();

    void onPercent(int i, int i2, int i3);

    void onResume();

    void onStop();
}
