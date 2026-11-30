package com.tencent.liteav.videoproducer.encoder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum VideoEncoderDef$EncoderProfile {
    PROFILE_BASELINE(1),
    PROFILE_MAIN(2),
    PROFILE_HIGH(3),
    PROFILE_BASELINERPS(11),
    PROFILE_MAINRPS(12),
    PROFILE_HIGHRPS(13);

    private static final VideoEncoderDef$EncoderProfile[] g = values();
    int mValue;

    VideoEncoderDef$EncoderProfile(int i) {
        this.mValue = i;
    }

    public static VideoEncoderDef$EncoderProfile a(int i) {
        for (VideoEncoderDef$EncoderProfile videoEncoderDef$EncoderProfile : g) {
            if (i == videoEncoderDef$EncoderProfile.mValue) {
                return videoEncoderDef$EncoderProfile;
            }
        }
        return PROFILE_BASELINE;
    }
}
