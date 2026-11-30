package io.netty.handler.codec.http;

import io.netty.handler.codec.DefaultHeaders$ValueValidator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttpHeaders$HeaderValueValidator implements DefaultHeaders$ValueValidator<CharSequence> {
    static final DefaultHttpHeaders$HeaderValueValidator INSTANCE = new DefaultHttpHeaders$HeaderValueValidator();

    private DefaultHttpHeaders$HeaderValueValidator() {
    }

    /* JADX INFO: renamed from: validate, reason: avoid collision after fix types in other method */
    public void validate2(CharSequence charSequence) {
        int iValidateValidHeaderValue = HttpHeaderValidationUtil.validateValidHeaderValue(charSequence);
        if (iValidateValidHeaderValue == -1) {
            return;
        }
        tw4.a("a header value contains prohibited character 0x", Integer.toHexString(charSequence.charAt(iValidateValidHeaderValue)), " at index ", iValidateValidHeaderValue, 46);
    }

    @Override // io.netty.handler.codec.DefaultHeaders$ValueValidator
    public /* bridge */ /* synthetic */ void validate(CharSequence charSequence) {
        validate2(charSequence);
    }
}
