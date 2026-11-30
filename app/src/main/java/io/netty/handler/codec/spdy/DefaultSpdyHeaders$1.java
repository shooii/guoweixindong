package io.netty.handler.codec.spdy;

import io.netty.handler.codec.DefaultHeaders$NameValidator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultSpdyHeaders$1 implements DefaultHeaders$NameValidator<CharSequence> {
    @Override // io.netty.handler.codec.DefaultHeaders$NameValidator
    public /* bridge */ /* synthetic */ void validateName(CharSequence charSequence) {
        validateName2(charSequence);
    }

    /* JADX INFO: renamed from: validateName, reason: avoid collision after fix types in other method */
    public void validateName2(CharSequence charSequence) {
        SpdyCodecUtil.validateHeaderName(charSequence);
    }
}
