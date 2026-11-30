package io.netty.handler.codec.http.cookie;

import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ClientCookieDecoder extends CookieDecoder {
    public static final ClientCookieDecoder STRICT = new ClientCookieDecoder(true);
    public static final ClientCookieDecoder LAX = new ClientCookieDecoder(false);

    private ClientCookieDecoder(boolean z) {
        super(z);
    }

    public Cookie decode(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        ClientCookieDecoder clientCookieDecoder;
        String str2;
        int length = ((String) ObjectUtil.checkNotNull(str, "header")).length();
        if (length == 0) {
            return null;
        }
        ClientCookieDecoder$CookieBuilder clientCookieDecoder$CookieBuilder = null;
        int i5 = 0;
        while (i5 != length) {
            char cCharAt = str.charAt(i5);
            if (cCharAt == ',') {
                break;
            }
            if (cCharAt == '\t' || cCharAt == '\n' || cCharAt == 11 || cCharAt == '\f' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == ';') {
                i5++;
                this = this;
                str = str;
            } else {
                int i6 = i5;
                while (true) {
                    char cCharAt2 = str.charAt(i6);
                    i = -1;
                    if (cCharAt2 == ';') {
                        i2 = i6;
                        i3 = i2;
                    } else {
                        if (cCharAt2 == '=') {
                            int i7 = i6 + 1;
                            if (i7 != length) {
                                int iIndexOf = str.indexOf(59, i7);
                                if (iIndexOf <= 0) {
                                    iIndexOf = length;
                                }
                                i3 = iIndexOf;
                                i4 = i7;
                                i2 = i6;
                                i = i3;
                                break;
                            }
                            i4 = 0;
                            i2 = i6;
                            i3 = i7;
                            i = 0;
                            break;
                        }
                        i6++;
                        if (i6 == length) {
                            i2 = length;
                            i3 = i6;
                        } else {
                            i5 = i5;
                            this = this;
                            str = str;
                        }
                    }
                    i4 = -1;
                    break;
                }
                if (i > 0 && str.charAt(i - 1) == ',') {
                    i--;
                }
                if (clientCookieDecoder$CookieBuilder == null) {
                    ClientCookieDecoder clientCookieDecoder2 = this;
                    String str3 = str;
                    DefaultCookie defaultCookieInitCookie = clientCookieDecoder2.initCookie(str3, i5, i2, i4, i);
                    clientCookieDecoder = clientCookieDecoder2;
                    str2 = str3;
                    if (defaultCookieInitCookie == null) {
                        return null;
                    }
                    clientCookieDecoder$CookieBuilder = new ClientCookieDecoder$CookieBuilder(defaultCookieInitCookie, str2);
                } else {
                    String str4 = str;
                    clientCookieDecoder = this;
                    int i8 = i5;
                    str2 = str4;
                    clientCookieDecoder$CookieBuilder.appendAttribute(i8, i2, i4, i);
                }
                this = clientCookieDecoder;
                str = str2;
                i5 = i3;
            }
        }
        if (clientCookieDecoder$CookieBuilder != null) {
            return clientCookieDecoder$CookieBuilder.cookie();
        }
        return null;
    }
}
