package com.tencent.liteav.videoproducer.encoder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum VideoEncoderDef$ReferenceStrategy {
    FIX_GOP(0),
    RPS(1),
    SVC(2),
    UNLIMITED_GOP(3);

    private static final VideoEncoderDef$ReferenceStrategy[] e = values();
    int mValue;

    VideoEncoderDef$ReferenceStrategy(int i) {
        this.mValue = i;
    }

    public static VideoEncoderDef$ReferenceStrategy a(int i) {
        for (VideoEncoderDef$ReferenceStrategy videoEncoderDef$ReferenceStrategy : e) {
            if (i == videoEncoderDef$ReferenceStrategy.mValue) {
                return videoEncoderDef$ReferenceStrategy;
            }
        }
        return FIX_GOP;
    }
}
