package com.tencent.trtc.txcopyrightedmedia;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface TXCopyrightedMedia$ITXSongScore {
    int calculateTotalScore();

    void destroy();

    void finish();

    TXCopyrightedMedia$TXSongScoreNoteItem[] getAllGrove();

    void prepare();

    void process(byte[] bArr, int i, float f);

    void setKeyShift(int i);

    void setSongScoreCallback(TXCopyrightedMedia$ITXSongScoreCallback tXCopyrightedMedia$ITXSongScoreCallback);
}
