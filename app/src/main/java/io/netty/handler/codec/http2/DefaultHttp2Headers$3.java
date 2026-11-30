package io.netty.handler.codec.http2;

import io.netty.handler.codec.DefaultHeaders$ValueValidator;
import io.netty.handler.codec.http.HttpHeaderValidationUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2Headers$3 implements DefaultHeaders$ValueValidator<CharSequence> {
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
