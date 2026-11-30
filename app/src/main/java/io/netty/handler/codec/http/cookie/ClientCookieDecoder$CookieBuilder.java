package io.netty.handler.codec.http.cookie;

import io.netty.handler.codec.DateFormatter;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ClientCookieDecoder$CookieBuilder {
    private final DefaultCookie cookie;
    private String domain;
    private int expiresEnd;
    private int expiresStart;
    private final String header;
    private boolean httpOnly;
    private long maxAge = Long.MIN_VALUE;
    private String path;
    private CookieHeaderNames$SameSite sameSite;
    private boolean secure;

    public ClientCookieDecoder$CookieBuilder(DefaultCookie defaultCookie, String str) {
        this.cookie = defaultCookie;
        this.header = str;
    }

    private String computeValue(int i, int i2) {
        if (isValueDefined(i, i2)) {
            return this.header.substring(i, i2);
        }
        return null;
    }

    private static boolean isValueDefined(int i, int i2) {
        return (i == -1 || i == i2) ? false : true;
    }

    private long mergeMaxAgeAndExpires() {
        Date httpDate;
        long j = this.maxAge;
        if (j != Long.MIN_VALUE) {
            return j;
        }
        if (!isValueDefined(this.expiresStart, this.expiresEnd) || (httpDate = DateFormatter.parseHttpDate(this.header, this.expiresStart, this.expiresEnd)) == null) {
            return Long.MIN_VALUE;
        }
        long time = httpDate.getTime() - System.currentTimeMillis();
        return (time / 1000) + ((long) (time % 1000 != 0 ? 1 : 0));
    }

    private void parse4(int i, int i2, int i3) {
        if (this.header.regionMatches(true, i, CookieHeaderNames.PATH, 0, 4)) {
            this.path = computeValue(i2, i3);
        }
    }

    private void parse6(int i, int i2, int i3) {
        if (this.header.regionMatches(true, i, CookieHeaderNames.DOMAIN, 0, 5)) {
            this.domain = computeValue(i2, i3);
        } else if (this.header.regionMatches(true, i, CookieHeaderNames.SECURE, 0, 5)) {
            this.secure = true;
        }
    }

    private void parse7(int i, int i2, int i3) {
        if (this.header.regionMatches(true, i, "Expires", 0, 7)) {
            this.expiresStart = i2;
            this.expiresEnd = i3;
        } else if (this.header.regionMatches(true, i, CookieHeaderNames.MAX_AGE, 0, 7)) {
            setMaxAge(computeValue(i2, i3));
        }
    }

    private void parse8(int i, int i2, int i3) {
        if (this.header.regionMatches(true, i, CookieHeaderNames.HTTPONLY, 0, 8)) {
            this.httpOnly = true;
        } else if (this.header.regionMatches(true, i, CookieHeaderNames.SAMESITE, 0, 8)) {
            this.sameSite = CookieHeaderNames$SameSite.of(computeValue(i2, i3));
        }
    }

    private void setMaxAge(String str) {
        try {
            this.maxAge = Math.max(Long.parseLong(str), 0L);
        } catch (NumberFormatException unused) {
        }
    }

    public void appendAttribute(int i, int i2, int i3, int i4) {
        int i5 = i2 - i;
        if (i5 == 4) {
            parse4(i, i3, i4);
            return;
        }
        if (i5 == 6) {
            parse6(i, i3, i4);
        } else if (i5 == 7) {
            parse7(i, i3, i4);
        } else if (i5 == 8) {
            parse8(i, i3, i4);
        }
    }

    public Cookie cookie() {
        this.cookie.setDomain(this.domain);
        this.cookie.setPath(this.path);
        this.cookie.setMaxAge(mergeMaxAgeAndExpires());
        this.cookie.setSecure(this.secure);
        this.cookie.setHttpOnly(this.httpOnly);
        this.cookie.setSameSite(this.sameSite);
        return this.cookie;
    }
}
