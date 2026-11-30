package com.tencent.liteav.videoproducer.encoder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum VideoEncoderDef$EncoderComplexity {
    UNKNOWN(65535),
    HYPER_FAST(0),
    ULTRA_FAST(1),
    SUPER_FAST(2),
    VERY_FAST(3),
    FAST(4);

    final int mValue;

    VideoEncoderDef$EncoderComplexity(int i) {
        this.mValue = i;
    }

    public static VideoEncoderDef$EncoderComplexity a(int i) {
        for (VideoEncoderDef$EncoderComplexity videoEncoderDef$EncoderComplexity : values()) {
            if (videoEncoderDef$EncoderComplexity.mValue == i) {
                return videoEncoderDef$EncoderComplexity;
            }
        }
        return UNKNOWN;
    }
}
