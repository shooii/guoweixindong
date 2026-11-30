package io.netty.handler.codec.http;

import defpackage.j34;
import io.netty.handler.codec.DefaultHeaders$NameValidator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttpHeaders$1 implements DefaultHeaders$NameValidator<CharSequence> {
    /* JADX INFO: renamed from: validateName, reason: avoid collision after fix types in other method */
    public void validateName2(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            j34.a("empty headers are not allowed [", charSequence, 93);
            return;
        }
        int iValidateToken = HttpHeaderValidationUtil.validateToken(charSequence);
        if (iValidateToken == -1) {
            return;
        }
        throw new IllegalArgumentException("a header name can only contain \"token\" characters, but found invalid character 0x" + Integer.toHexString(charSequence.charAt(iValidateToken)) + " at index " + iValidateToken + " of header '" + ((Object) charSequence) + "'.");
    }

    @Override // io.netty.handler.codec.DefaultHeaders$NameValidator
    public /* bridge */ /* synthetic */ void validateName(CharSequence charSequence) {
        validateName2(charSequence);
    }
}
