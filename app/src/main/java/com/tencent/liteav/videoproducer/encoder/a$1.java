package com.tencent.liteav.videoproducer.encoder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class a$1 {
    static final /* synthetic */ int[] a;
    static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[VideoEncoderDef$EncoderProfile.values().length];
        b = iArr;
        try {
            iArr[VideoEncoderDef$EncoderProfile.PROFILE_MAIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[VideoEncoderDef$EncoderProfile.PROFILE_HIGH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[VideoEncoderDef$EncoderProfile.PROFILE_BASELINE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[VideoEncoderDef$BitrateMode.values().length];
        a = iArr2;
        try {
            iArr2[VideoEncoderDef$BitrateMode.CBR.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[VideoEncoderDef$BitrateMode.VBR.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[VideoEncoderDef$BitrateMode.CQ.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
