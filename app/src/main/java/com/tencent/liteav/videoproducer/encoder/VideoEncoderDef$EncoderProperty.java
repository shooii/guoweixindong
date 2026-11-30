package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videobase.common.CodecType;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class VideoEncoderDef$EncoderProperty {
    public VideoEncoderDef$a a;
    public VideoEncoderDef$ReferenceStrategy b;
    public CodecType c;

    public int getCodecType() {
        return this.c.mValue;
    }

    public int getEncoderType() {
        return this.a.value;
    }

    public int getReferenceStrategy() {
        return this.b.mValue;
    }
}
