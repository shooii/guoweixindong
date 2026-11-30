package okhttp3;

import defpackage.ap4;
import defpackage.cp4;
import defpackage.hf0;
import defpackage.nc2;
import defpackage.ts0;
import defpackage.v44;
import io.netty.handler.codec.http.HttpHeaders$Names;
import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Cookie$Companion {
    public /* synthetic */ Cookie$Companion(ts0 ts0Var) {
        this();
    }

    public static final /* synthetic */ boolean access$domainMatch(Cookie$Companion cookie$Companion, String str, String str2) {
        return cookie$Companion.domainMatch(str, str2);
    }

    public static final /* synthetic */ boolean access$pathMatch(Cookie$Companion cookie$Companion, HttpUrl httpUrl, String str) {
        return cookie$Companion.pathMatch(httpUrl, str);
    }

    private final int dateCharacterOffset(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    private final boolean domainMatch(String str, String str2) {
        if (nc2.a(str, str2)) {
            return true;
        }
        return ap4.o(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !Util.canParseAsIpAddress(str);
    }

    private final String parseDomain(String str) {
        if (ap4.o(str, ".", false, 2, null)) {
            xm5.a("Failed requirement.");
            return null;
        }
        String canonicalHost = HostnamesKt.toCanonicalHost(cp4.d0(str, "."));
        if (canonicalHost != null) {
            return canonicalHost;
        }
        ce4.a();
        return null;
    }

    private final long parseExpires(String str, int i, int i2) {
        int iDateCharacterOffset = dateCharacterOffset(str, i, i2, false);
        Matcher matcher = Cookie.access$getTIME_PATTERN$cp().matcher(str);
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int iP = -1;
        int i6 = -1;
        int i7 = -1;
        while (iDateCharacterOffset < i2) {
            int iDateCharacterOffset2 = dateCharacterOffset(str, iDateCharacterOffset + 1, i2, true);
            matcher.region(iDateCharacterOffset, iDateCharacterOffset2);
            if (i4 == -1 && matcher.usePattern(Cookie.access$getTIME_PATTERN$cp()).matches()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                i4 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                i6 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                strGroup3.getClass();
                i7 = Integer.parseInt(strGroup3);
            } else if (i5 == -1 && matcher.usePattern(Cookie.access$getDAY_OF_MONTH_PATTERN$cp()).matches()) {
                String strGroup4 = matcher.group(1);
                strGroup4.getClass();
                i5 = Integer.parseInt(strGroup4);
            } else if (iP == -1 && matcher.usePattern(Cookie.access$getMONTH_PATTERN$cp()).matches()) {
                String strGroup5 = matcher.group(1);
                strGroup5.getClass();
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = strGroup5.toLowerCase(locale);
                lowerCase.getClass();
                String strPattern = Cookie.access$getMONTH_PATTERN$cp().pattern();
                strPattern.getClass();
                iP = cp4.P(strPattern, lowerCase, 0, false, 6, null) / 4;
            } else if (i3 == -1 && matcher.usePattern(Cookie.access$getYEAR_PATTERN$cp()).matches()) {
                String strGroup6 = matcher.group(1);
                strGroup6.getClass();
                i3 = Integer.parseInt(strGroup6);
            }
            iDateCharacterOffset = dateCharacterOffset(str, iDateCharacterOffset2 + 1, i2, false);
        }
        if (70 <= i3 && i3 < 100) {
            i3 += 1900;
        }
        if (i3 >= 0 && i3 < 70) {
            i3 += 2000;
        }
        if (i3 < 1601) {
            xm5.a("Failed requirement.");
            return 0L;
        }
        if (iP == -1) {
            xm5.a("Failed requirement.");
            return 0L;
        }
        if (1 > i5 || i5 >= 32) {
            xm5.a("Failed requirement.");
            return 0L;
        }
        if (i4 < 0 || i4 >= 24) {
            xm5.a("Failed requirement.");
            return 0L;
        }
        if (i6 < 0 || i6 >= 60) {
            xm5.a("Failed requirement.");
            return 0L;
        }
        if (i7 < 0 || i7 >= 60) {
            xm5.a("Failed requirement.");
            return 0L;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.UTC);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i3);
        gregorianCalendar.set(2, iP - 1);
        gregorianCalendar.set(5, i5);
        gregorianCalendar.set(11, i4);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    private final long parseMaxAge(String str) {
        try {
            long j = Long.parseLong(str);
            if (j <= 0) {
                return Long.MIN_VALUE;
            }
            return j;
        } catch (NumberFormatException e) {
            if (new v44("-?\\d+").matches(str)) {
                return ap4.B(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    private final boolean pathMatch(HttpUrl httpUrl, String str) {
        String strEncodedPath = httpUrl.encodedPath();
        if (nc2.a(strEncodedPath, str)) {
            return true;
        }
        return ap4.B(strEncodedPath, str, false, 2, null) && (ap4.o(str, "/", false, 2, null) || strEncodedPath.charAt(str.length()) == '/');
    }

    public final Cookie parse(HttpUrl httpUrl, String str) {
        httpUrl.getClass();
        str.getClass();
        return parse$okhttp(System.currentTimeMillis(), httpUrl, str);
    }

    public final Cookie parse$okhttp(long j, HttpUrl httpUrl, String str) {
        long j2;
        httpUrl.getClass();
        str.getClass();
        int iDelimiterOffset$default = Util.delimiterOffset$default(str, ';', 0, 0, 6, (Object) null);
        int iDelimiterOffset$default2 = Util.delimiterOffset$default(str, '=', 0, iDelimiterOffset$default, 2, (Object) null);
        Cookie cookie = null;
        if (iDelimiterOffset$default2 == iDelimiterOffset$default) {
            return null;
        }
        String strTrimSubstring$default = Util.trimSubstring$default(str, 0, iDelimiterOffset$default2, 1, null);
        if (strTrimSubstring$default.length() == 0 || Util.indexOfControlOrNonAscii(strTrimSubstring$default) != -1) {
            return null;
        }
        String strTrimSubstring = Util.trimSubstring(str, iDelimiterOffset$default2 + 1, iDelimiterOffset$default);
        if (Util.indexOfControlOrNonAscii(strTrimSubstring) != -1) {
            return null;
        }
        int i = iDelimiterOffset$default + 1;
        int length = str.length();
        String strSubstring = null;
        String domain = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = true;
        long maxAge = -1;
        long expires = DatesKt.MAX_DATE;
        while (i < length) {
            int iDelimiterOffset = Util.delimiterOffset(str, ';', i, length);
            int iDelimiterOffset2 = Util.delimiterOffset(str, '=', i, iDelimiterOffset);
            String strTrimSubstring2 = Util.trimSubstring(str, i, iDelimiterOffset2);
            String strTrimSubstring3 = iDelimiterOffset2 < iDelimiterOffset ? Util.trimSubstring(str, iDelimiterOffset2 + 1, iDelimiterOffset) : "";
            Cookie cookie2 = cookie;
            if (ap4.p(strTrimSubstring2, "expires", true)) {
                try {
                    expires = parseExpires(strTrimSubstring3, 0, strTrimSubstring3.length());
                    z2 = true;
                } catch (NumberFormatException | IllegalArgumentException unused) {
                }
            } else if (ap4.p(strTrimSubstring2, "max-age", true)) {
                maxAge = parseMaxAge(strTrimSubstring3);
                z2 = true;
            } else if (ap4.p(strTrimSubstring2, "domain", true)) {
                domain = parseDomain(strTrimSubstring3);
                z4 = false;
            } else if (ap4.p(strTrimSubstring2, "path", true)) {
                strSubstring = strTrimSubstring3;
            } else if (ap4.p(strTrimSubstring2, "secure", true)) {
                z3 = true;
            } else if (ap4.p(strTrimSubstring2, "httponly", true)) {
                z = true;
            }
            i = iDelimiterOffset + 1;
            cookie = cookie2;
        }
        Cookie cookie3 = cookie;
        if (maxAge == Long.MIN_VALUE) {
            j2 = Long.MIN_VALUE;
        } else if (maxAge != -1) {
            long j3 = j + (maxAge <= 9223372036854775L ? maxAge * 1000 : Long.MAX_VALUE);
            j2 = (j3 < j || j3 > DatesKt.MAX_DATE) ? 253402300799999L : j3;
        } else {
            j2 = expires;
        }
        String strHost = httpUrl.host();
        if (domain == null) {
            domain = strHost;
        } else if (!domainMatch(strHost, domain)) {
            return cookie3;
        }
        if (strHost.length() != domain.length() && PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(domain) == null) {
            return cookie3;
        }
        if (strSubstring == null || !ap4.B(strSubstring, "/", false, 2, cookie3)) {
            String strEncodedPath = httpUrl.encodedPath();
            int iU = cp4.U(strEncodedPath, '/', 0, false, 6, null);
            strSubstring = iU != 0 ? strEncodedPath.substring(0, iU) : "/";
        }
        return new Cookie(strTrimSubstring$default, strTrimSubstring, j2, domain, strSubstring, z3, z, z2, z4, null);
    }

    public final List<Cookie> parseAll(HttpUrl httpUrl, Headers headers) {
        httpUrl.getClass();
        headers.getClass();
        List<String> listValues = headers.values(HttpHeaders$Names.SET_COOKIE);
        int size = listValues.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Cookie cookie = parse(httpUrl, listValues.get(i));
            if (cookie != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cookie);
            }
        }
        if (arrayList == null) {
            return hf0.k();
        }
        List<Cookie> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    private Cookie$Companion() {
    }
}
