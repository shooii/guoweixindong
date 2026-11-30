package io.netty.handler.codec.http2;

import io.netty.handler.codec.DefaultHeaders$NameValidator;
import io.netty.util.AsciiString;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2Headers$2 implements DefaultHeaders$NameValidator<CharSequence> {
    /* JADX INFO: renamed from: validateName, reason: avoid collision after fix types in other method */
    public void validateName2(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            PlatformDependent.throwException(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "empty headers are not allowed [%s]", charSequence));
        }
        if (charSequence instanceof AsciiString) {
            try {
                if (((AsciiString) charSequence).forEachByte(DefaultHttp2Headers.access$000()) != -1) {
                    PlatformDependent.throwException(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "invalid header name [%s]", charSequence));
                }
            } catch (Http2Exception e) {
                PlatformDependent.throwException(e);
                return;
            } catch (Throwable th) {
                PlatformDependent.throwException(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, th, "unexpected error. invalid header name [%s]", charSequence));
                return;
            }
        } else {
            for (int i = 0; i < charSequence.length(); i++) {
                if (AsciiString.isUpperCase(charSequence.charAt(i))) {
                    PlatformDependent.throwException(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "invalid header name [%s]", charSequence));
                }
            }
        }
        if (Http2Headers$PseudoHeaderName.hasPseudoHeaderFormat(charSequence) && Http2Headers$PseudoHeaderName.getPseudoHeader(charSequence) == null) {
            PlatformDependent.throwException(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Invalid HTTP/2 pseudo-header '%s' encountered.", charSequence));
        }
    }

    @Override // io.netty.handler.codec.DefaultHeaders$NameValidator
    public /* bridge */ /* synthetic */ void validateName(CharSequence charSequence) {
        validateName2(charSequence);
    }
}
