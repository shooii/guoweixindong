package com.tencent.trtc.txcopyrightedmedia;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXCopyrightedMediaImpl$TXSongScoreImpl implements TXCopyrightedMedia$ITXSongScore {
    private long mNativeTXCopyrightedSongScore;
    final /* synthetic */ TXCopyrightedMediaImpl this$0;

    public TXCopyrightedMediaImpl$TXSongScoreImpl(TXCopyrightedMediaImpl tXCopyrightedMediaImpl, String str, int i, int i2, String str2, String str3, String str4) {
        this.this$0 = tXCopyrightedMediaImpl;
        this.mNativeTXCopyrightedSongScore = 0L;
        this.mNativeTXCopyrightedSongScore = TXCopyrightedMediaImpl.access$100(TXCopyrightedMediaImpl.access$000(tXCopyrightedMediaImpl), this, str, i, i2, str2, str3, str4);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia$ITXSongScore
    public int calculateTotalScore() {
        return TXCopyrightedMediaImpl.access$800(this.mNativeTXCopyrightedSongScore);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia$ITXSongScore
    public void destroy() {
        TXCopyrightedMediaImpl.access$500(this.mNativeTXCopyrightedSongScore);
        this.mNativeTXCopyrightedSongScore = 0L;
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia$ITXSongScore
    public void finish() {
        TXCopyrightedMediaImpl.access$400(this.mNativeTXCopyrightedSongScore);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia$ITXSongScore
    public TXCopyrightedMedia$TXSongScoreNoteItem[] getAllGrove() {
        return TXCopyrightedMediaImpl.access$900(this.mNativeTXCopyrightedSongScore);
    }

    public void onMIDIGroveAndHint(String str, boolean z, float f, float f2, int i, Object obj) {
        ((TXCopyrightedMedia$ITXSongScoreCallback) obj).onMIDIGroveAndHint(str, z, f, f2, i);
    }

    public void onMIDISCoreUpdate(String str, int i, int i2, int i3, Object obj) {
        ((TXCopyrightedMedia$ITXSongScoreCallback) obj).onMIDISCoreUpdate(str, i, i2, i3);
    }

    public void onMIDIScoreError(String str, int i, String str2, Object obj) {
        ((TXCopyrightedMedia$ITXSongScoreCallback) obj).onMIDIScoreError(str, i, str2);
    }

    public void onMIDIScoreFinish(String str, int[] iArr, int i, Object obj) {
        ((TXCopyrightedMedia$ITXSongScoreCallback) obj).onMIDIScoreFinish(str, iArr, i);
    }

    public void onMIDIScorePrepared(String str, Object obj) {
        ((TXCopyrightedMedia$ITXSongScoreCallback) obj).onMIDIScorePrepared(str);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia$ITXSongScore
    public void prepare() {
        TXCopyrightedMediaImpl.access$300(this.mNativeTXCopyrightedSongScore);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia$ITXSongScore
    public void process(byte[] bArr, int i, float f) {
        TXCopyrightedMediaImpl.access$600(this.mNativeTXCopyrightedSongScore, bArr, i, f);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia$ITXSongScore
    public void setKeyShift(int i) {
        TXCopyrightedMediaImpl.access$700(this.mNativeTXCopyrightedSongScore, i);
    }

    @Override // com.tencent.trtc.txcopyrightedmedia.TXCopyrightedMedia$ITXSongScore
    public void setSongScoreCallback(TXCopyrightedMedia$ITXSongScoreCallback tXCopyrightedMedia$ITXSongScoreCallback) {
        TXCopyrightedMediaImpl.access$200(this.mNativeTXCopyrightedSongScore, tXCopyrightedMedia$ITXSongScoreCallback);
    }
}
