package io.netty.handler.codec.http;

import io.netty.handler.codec.DefaultHeaders$NameValidator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultLastHttpContent$TrailingHttpHeaders extends DefaultHttpHeaders {
    private static final DefaultHeaders$NameValidator<CharSequence> TrailerNameValidator = new DefaultLastHttpContent$TrailingHttpHeaders$1();

    public DefaultLastHttpContent$TrailingHttpHeaders(boolean z) {
        super(z, z ? TrailerNameValidator : DefaultHeaders$NameValidator.NOT_NULL);
    }
}
