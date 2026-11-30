package com.tencent.trtc.txcopyrightedmedia;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface TXCopyrightedMedia$ITXSongScoreCallback {
    void onMIDIGroveAndHint(String str, boolean z, float f, float f2, int i);

    void onMIDISCoreUpdate(String str, int i, int i2, int i3);

    void onMIDIScoreError(String str, int i, String str2);

    void onMIDIScoreFinish(String str, int[] iArr, int i);

    void onMIDIScorePrepared(String str);
}
