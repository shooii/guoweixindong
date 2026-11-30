package com.tencent.liteav.videoproducer.encoder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum VideoEncoderDef$BitrateMode {
    UNKNOWN(-1),
    CBR(0),
    VBR(1),
    CQ(2);

    private static final VideoEncoderDef$BitrateMode[] e = values();
    int mValue;

    VideoEncoderDef$BitrateMode(int i) {
        this.mValue = i;
    }

    public static VideoEncoderDef$BitrateMode a(int i) {
        for (VideoEncoderDef$BitrateMode videoEncoderDef$BitrateMode : e) {
            if (i == videoEncoderDef$BitrateMode.mValue) {
                return videoEncoderDef$BitrateMode;
            }
        }
        return VBR;
    }
}
