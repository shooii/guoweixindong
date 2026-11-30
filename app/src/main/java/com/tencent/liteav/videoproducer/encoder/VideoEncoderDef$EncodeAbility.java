package com.tencent.liteav.videoproducer.encoder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class VideoEncoderDef$EncodeAbility {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    public boolean isSupportHwHEVC() {
        return this.d;
    }

    public boolean isSupportRPS() {
        return this.a;
    }

    public boolean isSupportSVC() {
        return this.b;
    }

    public boolean isSupportSwHEVC() {
        return this.c;
    }
}
