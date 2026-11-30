package io.netty.handler.codec.http2;

import io.netty.util.AsciiString;
import okhttp3.internal.http2.Header;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum Http2Headers$PseudoHeaderName {
    METHOD(Header.TARGET_METHOD_UTF8, true),
    SCHEME(Header.TARGET_SCHEME_UTF8, true),
    AUTHORITY(Header.TARGET_AUTHORITY_UTF8, true),
    PATH(Header.TARGET_PATH_UTF8, true),
    STATUS(Header.RESPONSE_STATUS_UTF8, false),
    PROTOCOL(":protocol", true);

    private static final CharSequenceMap<Http2Headers$PseudoHeaderName> PSEUDO_HEADERS = new CharSequenceMap<>();
    private static final char PSEUDO_HEADER_PREFIX = ':';
    private static final byte PSEUDO_HEADER_PREFIX_BYTE = 58;
    private final boolean requestOnly;
    private final AsciiString value;

    static {
        for (Http2Headers$PseudoHeaderName http2Headers$PseudoHeaderName : values()) {
            PSEUDO_HEADERS.add(http2Headers$PseudoHeaderName.value(), http2Headers$PseudoHeaderName);
        }
    }

    Http2Headers$PseudoHeaderName(String str, boolean z) {
        this.value = AsciiString.cached(str);
        this.requestOnly = z;
    }

    public static Http2Headers$PseudoHeaderName getPseudoHeader(CharSequence charSequence) {
        return PSEUDO_HEADERS.get(charSequence);
    }

    public static boolean hasPseudoHeaderFormat(CharSequence charSequence) {
        if (!(charSequence instanceof AsciiString)) {
            return charSequence.length() > 0 && charSequence.charAt(0) == ':';
        }
        AsciiString asciiString = (AsciiString) charSequence;
        return asciiString.length() > 0 && asciiString.byteAt(0) == 58;
    }

    public static boolean isPseudoHeader(CharSequence charSequence) {
        return PSEUDO_HEADERS.contains(charSequence);
    }

    public boolean isRequestOnly() {
        return this.requestOnly;
    }

    public AsciiString value() {
        return this.value;
    }
}
