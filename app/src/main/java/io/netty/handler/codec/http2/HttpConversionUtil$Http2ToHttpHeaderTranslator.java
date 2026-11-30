package io.netty.handler.codec.http2;

import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.util.AsciiString;
import io.netty.util.internal.InternalThreadLocalMap;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpConversionUtil$Http2ToHttpHeaderTranslator {
    private static final CharSequenceMap<AsciiString> REQUEST_HEADER_TRANSLATIONS;
    private static final CharSequenceMap<AsciiString> RESPONSE_HEADER_TRANSLATIONS;
    private final HttpHeaders output;
    private final int streamId;
    private final CharSequenceMap<AsciiString> translations;

    static {
        CharSequenceMap<AsciiString> charSequenceMap = new CharSequenceMap<>();
        REQUEST_HEADER_TRANSLATIONS = charSequenceMap;
        CharSequenceMap<AsciiString> charSequenceMap2 = new CharSequenceMap<>();
        RESPONSE_HEADER_TRANSLATIONS = charSequenceMap2;
        charSequenceMap2.add(Http2Headers$PseudoHeaderName.AUTHORITY.value(), HttpHeaderNames.HOST);
        charSequenceMap2.add(Http2Headers$PseudoHeaderName.SCHEME.value(), HttpConversionUtil$ExtensionHeaderNames.SCHEME.text());
        charSequenceMap.add(charSequenceMap2);
        charSequenceMap2.add(Http2Headers$PseudoHeaderName.PATH.value(), HttpConversionUtil$ExtensionHeaderNames.PATH.text());
    }

    public HttpConversionUtil$Http2ToHttpHeaderTranslator(int i, HttpHeaders httpHeaders, boolean z) {
        this.streamId = i;
        this.output = httpHeaders;
        this.translations = z ? REQUEST_HEADER_TRANSLATIONS : RESPONSE_HEADER_TRANSLATIONS;
    }

    public void translateHeaders(Iterable<Map$Entry<CharSequence, CharSequence>> iterable) throws Http2Exception {
        StringBuilder sbStringBuilder = null;
        for (Map$Entry<CharSequence, CharSequence> map$Entry : iterable) {
            CharSequence key = map$Entry.getKey();
            CharSequence value = map$Entry.getValue();
            AsciiString asciiString = this.translations.get(key);
            if (asciiString != null) {
                this.output.add(asciiString, AsciiString.of(value));
            } else if (Http2Headers$PseudoHeaderName.isPseudoHeader(key)) {
                continue;
            } else {
                if (key.length() == 0 || key.charAt(0) == ':') {
                    throw Http2Exception.streamError(this.streamId, Http2Error.PROTOCOL_ERROR, "Invalid HTTP/2 header '%s' encountered in translation to HTTP/1.x", key);
                }
                if (HttpHeaderNames.COOKIE.equals(key)) {
                    if (sbStringBuilder == null) {
                        sbStringBuilder = InternalThreadLocalMap.get().stringBuilder();
                    } else if (sbStringBuilder.length() > 0) {
                        sbStringBuilder.append("; ");
                    }
                    sbStringBuilder.append(value);
                } else {
                    this.output.add(key, value);
                }
            }
        }
        if (sbStringBuilder != null) {
            this.output.add(HttpHeaderNames.COOKIE, sbStringBuilder.toString());
        }
    }
}
