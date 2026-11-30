package io.netty.handler.codec.http;

import io.netty.util.AsciiString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpHeaderValidationUtil {
    private static final long TOKEN_CHARS_HIGH;
    private static final long TOKEN_CHARS_LOW;

    static {
        HttpHeaderValidationUtil$BitSet128 httpHeaderValidationUtil$BitSet128Bits = new HttpHeaderValidationUtil$BitSet128(null).range('0', '9').range('a', 'z').range('A', 'Z').bits('-', '.', '_', '~').bits('!', '#', '$', '%', '&', '\'', '*', '+', '^', '`', '|');
        TOKEN_CHARS_HIGH = httpHeaderValidationUtil$BitSet128Bits.high();
        TOKEN_CHARS_LOW = httpHeaderValidationUtil$BitSet128Bits.low();
    }

    private HttpHeaderValidationUtil() {
    }

    public static boolean isConnectionHeader(CharSequence charSequence, boolean z) {
        int length = charSequence.length();
        if (length == 2) {
            if (z) {
                return false;
            }
            return AsciiString.contentEqualsIgnoreCase(charSequence, HttpHeaderNames.TE);
        }
        if (length == 7) {
            return AsciiString.contentEqualsIgnoreCase(charSequence, HttpHeaderNames.UPGRADE);
        }
        if (length == 10) {
            return AsciiString.contentEqualsIgnoreCase(charSequence, HttpHeaderNames.CONNECTION) || AsciiString.contentEqualsIgnoreCase(charSequence, HttpHeaderNames.KEEP_ALIVE);
        }
        if (length == 16) {
            return AsciiString.contentEqualsIgnoreCase(charSequence, HttpHeaderNames.PROXY_CONNECTION);
        }
        if (length != 17) {
            return false;
        }
        return AsciiString.contentEqualsIgnoreCase(charSequence, HttpHeaderNames.TRANSFER_ENCODING);
    }

    public static boolean isTeNotTrailers(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence.length() == 2 && AsciiString.contentEqualsIgnoreCase(charSequence, HttpHeaderNames.TE) && !AsciiString.contentEqualsIgnoreCase(charSequence2, HttpHeaderValues.TRAILERS);
    }

    private static int validateAsciiStringToken(AsciiString asciiString) {
        byte[] bArrArray = asciiString.array();
        int iArrayOffset = asciiString.arrayOffset() + asciiString.length();
        for (int iArrayOffset2 = asciiString.arrayOffset(); iArrayOffset2 < iArrayOffset; iArrayOffset2++) {
            if (!HttpHeaderValidationUtil$BitSet128.contains(bArrArray[iArrayOffset2], TOKEN_CHARS_HIGH, TOKEN_CHARS_LOW)) {
                return iArrayOffset2 - asciiString.arrayOffset();
            }
        }
        return -1;
    }

    private static int validateCharSequenceToken(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!HttpHeaderValidationUtil$BitSet128.contains((byte) charSequence.charAt(i), TOKEN_CHARS_HIGH, TOKEN_CHARS_LOW)) {
                return i;
            }
        }
        return -1;
    }

    public static int validateToken(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? validateAsciiStringToken((AsciiString) charSequence) : validateCharSequenceToken(charSequence);
    }

    public static int validateValidHeaderValue(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return -1;
        }
        return charSequence instanceof AsciiString ? verifyValidHeaderValueAsciiString((AsciiString) charSequence) : verifyValidHeaderValueCharSequence(charSequence);
    }

    private static int verifyValidHeaderValueAsciiString(AsciiString asciiString) {
        byte[] bArrArray = asciiString.array();
        int iArrayOffset = asciiString.arrayOffset();
        int i = bArrArray[iArrayOffset] & 255;
        if (i < 33 || i == 127) {
            return 0;
        }
        int length = asciiString.length();
        for (int i2 = iArrayOffset + 1; i2 < length; i2++) {
            int i3 = bArrArray[i2] & 255;
            if ((i3 < 32 && i3 != 9) || i3 == 127) {
                return i2 - iArrayOffset;
            }
        }
        return -1;
    }

    private static int verifyValidHeaderValueCharSequence(CharSequence charSequence) {
        char cCharAt = charSequence.charAt(0);
        if (cCharAt < '!' || cCharAt == 127) {
            return 0;
        }
        int length = charSequence.length();
        for (int i = 1; i < length; i++) {
            char cCharAt2 = charSequence.charAt(i);
            if ((cCharAt2 < ' ' && cCharAt2 != '\t') || cCharAt2 == 127) {
                return i;
            }
        }
        return -1;
    }
}
