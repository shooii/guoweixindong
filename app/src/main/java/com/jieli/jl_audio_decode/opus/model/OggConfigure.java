package com.jieli.jl_audio_decode.opus.model;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class OggConfigure {
    private int pageFrameCount = 30;
    private int frameLen = 40;

    public int getFrameLen() {
        return this.frameLen;
    }

    public int getPageFrameCount() {
        return this.pageFrameCount;
    }

    public OggConfigure setFrameLen(int i) {
        if (i > 0) {
            this.frameLen = i;
        }
        return this;
    }

    public OggConfigure setPageFrameCount(int i) {
        if (i > 0) {
            this.pageFrameCount = i;
        }
        return this;
    }

    public String toString() {
        return "OggConfigure{pageFrameCount=" + this.pageFrameCount + ", frameLen=" + this.frameLen + '}';
    }
}
