package okhttp3;

import defpackage.cp4;
import defpackage.l34;
import defpackage.nc2;
import defpackage.or2;
import defpackage.ts0;
import defpackage.z92;
import java.io.EOFException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.Util;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpUrl$Companion {
    public /* synthetic */ HttpUrl$Companion(ts0 ts0Var) {
        this();
    }

    public static /* synthetic */ String canonicalize$okhttp$default(HttpUrl$Companion httpUrl$Companion, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        if ((i3 & 32) != 0) {
            z3 = false;
        }
        if ((i3 & 64) != 0) {
            z4 = false;
        }
        if ((i3 & 128) != 0) {
            charset = null;
        }
        return httpUrl$Companion.canonicalize$okhttp(str, i, i2, str2, z, z2, z3, z4, charset);
    }

    private final boolean isPercentEncoded(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && Util.parseHexDigit(str.charAt(i + 1)) != -1 && Util.parseHexDigit(str.charAt(i3)) != -1;
    }

    public static /* synthetic */ String percentDecode$okhttp$default(HttpUrl$Companion httpUrl$Companion, String str, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return httpUrl$Companion.percentDecode$okhttp(str, i, i2, z);
    }

    private final void writeCanonicalized(Buffer buffer, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) throws EOFException {
        int iCharCount = i;
        Buffer buffer2 = null;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    buffer.writeUtf8(z ? or2.ANY_NON_NULL_MARKER : "%2B");
                } else {
                    if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || z4)) {
                        if (!cp4.F(str2, (char) iCodePointAt, false, 2, null) && (iCodePointAt != 37 || (z && (!z2 || isPercentEncoded(str, iCharCount, i2))))) {
                            buffer.writeUtf8CodePoint(iCodePointAt);
                        }
                    }
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    if (charset == null || nc2.a(charset, StandardCharsets.UTF_8)) {
                        buffer2.writeUtf8CodePoint(iCodePointAt);
                    } else {
                        buffer2.writeString(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                    }
                    while (!buffer2.exhausted()) {
                        byte b = buffer2.readByte();
                        buffer.writeByte(37);
                        buffer.writeByte((int) HttpUrl.access$getHEX_DIGITS$cp()[((b & 255) >> 4) & 15]);
                        buffer.writeByte((int) HttpUrl.access$getHEX_DIGITS$cp()[b & 15]);
                    }
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    private final void writePercentDecoded(Buffer buffer, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int hexDigit = Util.parseHexDigit(str.charAt(i + 1));
                int hexDigit2 = Util.parseHexDigit(str.charAt(i3));
                if (hexDigit == -1 || hexDigit2 == -1) {
                    buffer.writeUtf8CodePoint(iCodePointAt);
                    i += Character.charCount(iCodePointAt);
                } else {
                    buffer.writeByte((hexDigit << 4) + hexDigit2);
                    i = i3 + Character.charCount(iCodePointAt);
                }
            } else if (iCodePointAt == 43 && z) {
                buffer.writeByte(32);
                i++;
            } else {
                buffer.writeUtf8CodePoint(iCodePointAt);
                i += Character.charCount(iCodePointAt);
            }
        }
    }

    /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
    public final HttpUrl m185deprecated_get(String str) {
        str.getClass();
        return get(str);
    }

    /* JADX INFO: renamed from: -deprecated_parse, reason: not valid java name */
    public final HttpUrl m188deprecated_parse(String str) {
        str.getClass();
        return parse(str);
    }

    public final String canonicalize$okhttp(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) throws EOFException {
        str.getClass();
        str2.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || cp4.F(str2, (char) iCodePointAt, false, 2, null) || ((iCodePointAt == 37 && (!z || (z2 && !isPercentEncoded(str, iCharCount, i2)))) || (iCodePointAt == 43 && z3)))) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i, iCharCount);
                writeCanonicalized(buffer, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return buffer.readUtf8();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i, i2);
    }

    public final int defaultPort(String str) {
        str.getClass();
        if (nc2.a(str, "http")) {
            return 80;
        }
        return nc2.a(str, "https") ? 443 : -1;
    }

    public final HttpUrl get(String str) {
        str.getClass();
        return new HttpUrl$Builder().parse$okhttp(null, str).build();
    }

    public final HttpUrl parse(String str) {
        str.getClass();
        try {
            return get(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final String percentDecode$okhttp(String str, int i, int i2, boolean z) {
        str.getClass();
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i, i3);
                writePercentDecoded(buffer, str, i3, i2, z);
                return buffer.readUtf8();
            }
        }
        return str.substring(i, i2);
    }

    public final void toPathString$okhttp(List<String> list, StringBuilder sb) {
        list.getClass();
        sb.getClass();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public final List<String> toQueryNamesAndValues$okhttp(String str) {
        str.getClass();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            String str2 = str;
            int iO = cp4.O(str2, '&', i, false, 4, null);
            if (iO == -1) {
                iO = str2.length();
            }
            int iO2 = cp4.O(str2, '=', i, false, 4, null);
            if (iO2 == -1 || iO2 > iO) {
                arrayList.add(str2.substring(i, iO));
                arrayList.add(null);
            } else {
                arrayList.add(str2.substring(i, iO2));
                arrayList.add(str2.substring(iO2 + 1, iO));
            }
            i = iO + 1;
            str = str2;
        }
        return arrayList;
    }

    public final void toQueryString$okhttp(List<String> list, StringBuilder sb) {
        list.getClass();
        sb.getClass();
        z92 z92VarF = l34.f(l34.g(0, list.size()), 2);
        int iA = z92VarF.a();
        int iC = z92VarF.c();
        int iD = z92VarF.d();
        if ((iD <= 0 || iA > iC) && (iD >= 0 || iC > iA)) {
            return;
        }
        while (true) {
            String str = list.get(iA);
            String str2 = list.get(iA + 1);
            if (iA > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (iA == iC) {
                return;
            } else {
                iA += iD;
            }
        }
    }

    private HttpUrl$Companion() {
    }

    /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
    public final HttpUrl m187deprecated_get(URL url) {
        url.getClass();
        return get(url);
    }

    /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
    public final HttpUrl m186deprecated_get(URI uri) {
        uri.getClass();
        return get(uri);
    }

    public final HttpUrl get(URL url) {
        url.getClass();
        String string = url.toString();
        string.getClass();
        return parse(string);
    }

    public final HttpUrl get(URI uri) {
        uri.getClass();
        String string = uri.toString();
        string.getClass();
        return parse(string);
    }
}
