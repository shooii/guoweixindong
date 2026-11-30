package io.netty.handler.codec.http;

import defpackage.b;
import io.netty.handler.codec.DefaultHeaders$NameValidator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultLastHttpContent$TrailingHttpHeaders$1 implements DefaultHeaders$NameValidator<CharSequence> {
    /* JADX INFO: renamed from: validateName, reason: avoid collision after fix types in other method */
    public void validateName2(CharSequence charSequence) {
        DefaultHttpHeaders.HttpNameValidator.validateName(charSequence);
        if (HttpHeaderNames.CONTENT_LENGTH.contentEqualsIgnoreCase(charSequence) || HttpHeaderNames.TRANSFER_ENCODING.contentEqualsIgnoreCase(charSequence) || HttpHeaderNames.TRAILER.contentEqualsIgnoreCase(charSequence)) {
            b.a("prohibited trailing header: ", charSequence);
        }
    }

    @Override // io.netty.handler.codec.DefaultHeaders$NameValidator
    public /* bridge */ /* synthetic */ void validateName(CharSequence charSequence) {
        validateName2(charSequence);
    }
}
