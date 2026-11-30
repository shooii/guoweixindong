package okhttp3;

import defpackage.ap4;
import defpackage.b;
import defpackage.cp4;
import defpackage.ep4;
import defpackage.if0;
import defpackage.nc2;
import defpackage.py3;
import defpackage.ra0;
import defpackage.s75;
import defpackage.u42;
import defpackage.v44;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpUrl$Builder {
    public static final HttpUrl$Builder$Companion Companion = new HttpUrl$Builder$Companion(null);
    public static final String INVALID_HOST = "Invalid URL host";
    private String encodedFragment;
    private final List<String> encodedPathSegments;
    private List<String> encodedQueryNamesAndValues;
    private String host;
    private String scheme;
    private String encodedUsername = "";
    private String encodedPassword = "";
    private int port = -1;

    public HttpUrl$Builder() {
        ArrayList arrayList = new ArrayList();
        this.encodedPathSegments = arrayList;
        arrayList.add("");
    }

    private final HttpUrl$Builder addPathSegments(String str, boolean z) {
        int i = 0;
        while (true) {
            int iDelimiterOffset = Util.delimiterOffset(str, "/\\", i, str.length());
            this.push(str, i, iDelimiterOffset, iDelimiterOffset < str.length(), z);
            i = iDelimiterOffset + 1;
            if (i > str.length()) {
                return this;
            }
            this = this;
            str = str;
            z = z;
        }
    }

    private final int effectivePort() {
        int i = this.port;
        if (i != -1) {
            return i;
        }
        HttpUrl$Companion httpUrl$Companion = HttpUrl.Companion;
        String str = this.scheme;
        str.getClass();
        return httpUrl$Companion.defaultPort(str);
    }

    private final boolean isDot(String str) {
        return nc2.a(str, ".") || ap4.p(str, "%2e", true);
    }

    private final boolean isDotDot(String str) {
        return nc2.a(str, "..") || ap4.p(str, "%2e.", true) || ap4.p(str, ".%2e", true) || ap4.p(str, "%2e%2e", true);
    }

    private final void pop() {
        List<String> list = this.encodedPathSegments;
        if (list.remove(list.size() - 1).length() != 0 || this.encodedPathSegments.isEmpty()) {
            this.encodedPathSegments.add("");
        } else {
            List<String> list2 = this.encodedPathSegments;
            list2.set(list2.size() - 1, "");
        }
    }

    private final void push(String str, int i, int i2, boolean z, boolean z2) {
        String strCanonicalize$okhttp$default = HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i, i2, HttpUrl.PATH_SEGMENT_ENCODE_SET, z2, false, false, false, null, 240, null);
        if (isDot(strCanonicalize$okhttp$default)) {
            return;
        }
        if (isDotDot(strCanonicalize$okhttp$default)) {
            pop();
            return;
        }
        List<String> list = this.encodedPathSegments;
        int length = list.get(list.size() - 1).length();
        List<String> list2 = this.encodedPathSegments;
        if (length == 0) {
            list2.set(list2.size() - 1, strCanonicalize$okhttp$default);
        } else {
            list2.add(strCanonicalize$okhttp$default);
        }
        if (z) {
            this.encodedPathSegments.add("");
        }
    }

    private final void removeAllCanonicalQueryParameters(String str) {
        List<String> list = this.encodedQueryNamesAndValues;
        list.getClass();
        int size = list.size() - 2;
        int iC = py3.c(size, 0, -2);
        if (iC > size) {
            return;
        }
        while (true) {
            List<String> list2 = this.encodedQueryNamesAndValues;
            list2.getClass();
            if (nc2.a(str, list2.get(size))) {
                List<String> list3 = this.encodedQueryNamesAndValues;
                list3.getClass();
                list3.remove(size + 1);
                List<String> list4 = this.encodedQueryNamesAndValues;
                list4.getClass();
                list4.remove(size);
                List<String> list5 = this.encodedQueryNamesAndValues;
                list5.getClass();
                if (list5.isEmpty()) {
                    this.encodedQueryNamesAndValues = null;
                    return;
                }
            }
            if (size == iC) {
                return;
            } else {
                size -= 2;
            }
        }
    }

    private final void resolvePath(String str, int i, int i2) {
        if (i == i2) {
            return;
        }
        char cCharAt = str.charAt(i);
        if (cCharAt == '/' || cCharAt == '\\') {
            this.encodedPathSegments.clear();
            this.encodedPathSegments.add("");
            i++;
        } else {
            List<String> list = this.encodedPathSegments;
            list.set(list.size() - 1, "");
        }
        int i3 = i;
        while (i3 < i2) {
            int iDelimiterOffset = Util.delimiterOffset(str, "/\\", i3, i2);
            boolean z = iDelimiterOffset < i2;
            this = this;
            str = str;
            this.push(str, i3, iDelimiterOffset, z, true);
            i3 = z ? iDelimiterOffset + 1 : iDelimiterOffset;
        }
    }

    public final HttpUrl$Builder addEncodedPathSegment(String str) {
        str.getClass();
        push(str, 0, str.length(), false, true);
        return this;
    }

    public final HttpUrl$Builder addEncodedPathSegments(String str) {
        str.getClass();
        return addPathSegments(str, true);
    }

    public final HttpUrl$Builder addEncodedQueryParameter(String str, String str2) {
        str.getClass();
        List arrayList = this.encodedQueryNamesAndValues;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.encodedQueryNamesAndValues = arrayList;
        }
        arrayList.getClass();
        HttpUrl$Companion httpUrl$Companion = HttpUrl.Companion;
        arrayList.add(HttpUrl$Companion.canonicalize$okhttp$default(httpUrl$Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null));
        List<String> list = this.encodedQueryNamesAndValues;
        list.getClass();
        list.add(str2 != null ? HttpUrl$Companion.canonicalize$okhttp$default(httpUrl$Companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null) : null);
        return this;
    }

    public final HttpUrl$Builder addPathSegment(String str) {
        str.getClass();
        push(str, 0, str.length(), false, false);
        return this;
    }

    public final HttpUrl$Builder addQueryParameter(String str, String str2) {
        str.getClass();
        List arrayList = this.encodedQueryNamesAndValues;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.encodedQueryNamesAndValues = arrayList;
        }
        arrayList.getClass();
        HttpUrl$Companion httpUrl$Companion = HttpUrl.Companion;
        arrayList.add(HttpUrl$Companion.canonicalize$okhttp$default(httpUrl$Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null));
        List<String> list = this.encodedQueryNamesAndValues;
        list.getClass();
        list.add(str2 != null ? HttpUrl$Companion.canonicalize$okhttp$default(httpUrl$Companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null) : null);
        return this;
    }

    public final HttpUrl build() {
        ArrayList arrayList;
        String str = this.scheme;
        if (str == null) {
            uk5.a("scheme == null");
            return null;
        }
        HttpUrl$Companion httpUrl$Companion = HttpUrl.Companion;
        String strPercentDecode$okhttp$default = HttpUrl$Companion.percentDecode$okhttp$default(httpUrl$Companion, this.encodedUsername, 0, 0, false, 7, null);
        String strPercentDecode$okhttp$default2 = HttpUrl$Companion.percentDecode$okhttp$default(httpUrl$Companion, this.encodedPassword, 0, 0, false, 7, null);
        String str2 = this.host;
        if (str2 == null) {
            uk5.a("host == null");
            return null;
        }
        int iEffectivePort = effectivePort();
        List<String> list = this.encodedPathSegments;
        ArrayList arrayList2 = new ArrayList(if0.u(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(HttpUrl$Companion.percentDecode$okhttp$default(HttpUrl.Companion, (String) it.next(), 0, 0, false, 7, null));
        }
        List<String> list2 = this.encodedQueryNamesAndValues;
        if (list2 != null) {
            List<String> list3 = list2;
            arrayList = new ArrayList(if0.u(list3, 10));
            for (String str3 : list3) {
                arrayList.add(str3 != null ? HttpUrl$Companion.percentDecode$okhttp$default(HttpUrl.Companion, str3, 0, 0, true, 3, null) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.encodedFragment;
        return new HttpUrl(str, strPercentDecode$okhttp$default, strPercentDecode$okhttp$default2, str2, iEffectivePort, arrayList2, arrayList, str4 != null ? HttpUrl$Companion.percentDecode$okhttp$default(HttpUrl.Companion, str4, 0, 0, false, 7, null) : null, toString());
    }

    public final HttpUrl$Builder encodedFragment(String str) {
        this.encodedFragment = str != null ? HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, "", true, false, false, true, null, 179, null) : null;
        return this;
    }

    public final HttpUrl$Builder encodedPassword(String str) {
        str.getClass();
        this.encodedPassword = HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
        return this;
    }

    public final HttpUrl$Builder encodedPath(String str) {
        str.getClass();
        if (ap4.B(str, "/", false, 2, null)) {
            resolvePath(str, 0, str.length());
            return this;
        }
        ra0.a("unexpected encodedPath: ", str);
        return null;
    }

    public final HttpUrl$Builder encodedQuery(String str) {
        HttpUrl$Companion httpUrl$Companion;
        String strCanonicalize$okhttp$default;
        this.encodedQueryNamesAndValues = (str == null || (strCanonicalize$okhttp$default = HttpUrl$Companion.canonicalize$okhttp$default((httpUrl$Companion = HttpUrl.Companion), str, 0, 0, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 211, null)) == null) ? null : httpUrl$Companion.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default);
        return this;
    }

    public final HttpUrl$Builder encodedUsername(String str) {
        str.getClass();
        this.encodedUsername = HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
        return this;
    }

    public final HttpUrl$Builder fragment(String str) {
        this.encodedFragment = str != null ? HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, "", false, false, false, true, null, 187, null) : null;
        return this;
    }

    public final String getEncodedFragment$okhttp() {
        return this.encodedFragment;
    }

    public final String getEncodedPassword$okhttp() {
        return this.encodedPassword;
    }

    public final List<String> getEncodedPathSegments$okhttp() {
        return this.encodedPathSegments;
    }

    public final List<String> getEncodedQueryNamesAndValues$okhttp() {
        return this.encodedQueryNamesAndValues;
    }

    public final String getEncodedUsername$okhttp() {
        return this.encodedUsername;
    }

    public final String getHost$okhttp() {
        return this.host;
    }

    public final int getPort$okhttp() {
        return this.port;
    }

    public final String getScheme$okhttp() {
        return this.scheme;
    }

    public final HttpUrl$Builder host(String str) {
        str.getClass();
        String canonicalHost = HostnamesKt.toCanonicalHost(HttpUrl$Companion.percentDecode$okhttp$default(HttpUrl.Companion, str, 0, 0, false, 7, null));
        if (canonicalHost != null) {
            this.host = canonicalHost;
            return this;
        }
        b.a("unexpected host: ", str);
        return null;
    }

    public final HttpUrl$Builder parse$okhttp(HttpUrl httpUrl, String str) {
        String str2;
        int iDelimiterOffset;
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        String str3 = str;
        str3.getClass();
        HttpUrl$Builder httpUrl$Builder = null;
        int iIndexOfFirstNonAsciiWhitespace$default = Util.indexOfFirstNonAsciiWhitespace$default(str3, 0, 0, 3, null);
        int iIndexOfLastNonAsciiWhitespace$default = Util.indexOfLastNonAsciiWhitespace$default(str3, iIndexOfFirstNonAsciiWhitespace$default, 0, 2, null);
        HttpUrl$Builder$Companion httpUrl$Builder$Companion = Companion;
        int iAccess$schemeDelimiterOffset = HttpUrl$Builder$Companion.access$schemeDelimiterOffset(httpUrl$Builder$Companion, str3, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
        boolean z2 = true;
        int i6 = -1;
        if (iAccess$schemeDelimiterOffset != -1) {
            if (ap4.y(str3, "https:", iIndexOfFirstNonAsciiWhitespace$default, true)) {
                this.scheme = "https";
                iIndexOfFirstNonAsciiWhitespace$default += 6;
            } else {
                if (!ap4.y(str3, "http:", iIndexOfFirstNonAsciiWhitespace$default, true)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str3.substring(0, iAccess$schemeDelimiterOffset) + '\'');
                }
                this.scheme = "http";
                iIndexOfFirstNonAsciiWhitespace$default += 5;
            }
        } else {
            if (httpUrl == null) {
                if (str3.length() > 6) {
                    str2 = ep4.t0(str3, 6) + "...";
                } else {
                    str2 = str3;
                }
                xm5.a("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(str2));
                return null;
            }
            this.scheme = httpUrl.scheme();
        }
        int iAccess$slashCount = HttpUrl$Builder$Companion.access$slashCount(httpUrl$Builder$Companion, str3, iIndexOfFirstNonAsciiWhitespace$default, iIndexOfLastNonAsciiWhitespace$default);
        int i7 = 63;
        int i8 = 35;
        if (iAccess$slashCount >= 2 || httpUrl == null || !nc2.a(httpUrl.scheme(), this.scheme)) {
            int i9 = iIndexOfFirstNonAsciiWhitespace$default + iAccess$slashCount;
            boolean z3 = false;
            boolean z4 = false;
            while (true) {
                iDelimiterOffset = Util.delimiterOffset(str3, "@/\\?#", i9, iIndexOfLastNonAsciiWhitespace$default);
                int iCharAt = iDelimiterOffset != iIndexOfLastNonAsciiWhitespace$default ? str3.charAt(iDelimiterOffset) : i6;
                if (iCharAt == i6 || iCharAt == i8 || iCharAt == 47 || iCharAt == 92 || iCharAt == i7) {
                    break;
                }
                if (iCharAt == 64) {
                    if (z3) {
                        z = z2;
                        i2 = i6;
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.encodedPassword);
                        sb.append("%40");
                        str3 = str;
                        i3 = iDelimiterOffset;
                        sb.append(HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str3, i9, iDelimiterOffset, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                        this.encodedPassword = sb.toString();
                    } else {
                        int iDelimiterOffset2 = Util.delimiterOffset(str3, ':', i9, iDelimiterOffset);
                        HttpUrl$Companion httpUrl$Companion = HttpUrl.Companion;
                        i2 = i6;
                        z = z2;
                        String strCanonicalize$okhttp$default = HttpUrl$Companion.canonicalize$okhttp$default(httpUrl$Companion, str3, i9, iDelimiterOffset2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                        if (z4) {
                            strCanonicalize$okhttp$default = this.encodedUsername + "%40" + strCanonicalize$okhttp$default;
                        }
                        this.encodedUsername = strCanonicalize$okhttp$default;
                        if (iDelimiterOffset2 != iDelimiterOffset) {
                            i4 = iDelimiterOffset;
                            this.encodedPassword = HttpUrl$Companion.canonicalize$okhttp$default(httpUrl$Companion, str, iDelimiterOffset2 + 1, i4, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            z3 = z;
                        } else {
                            i4 = iDelimiterOffset;
                        }
                        str3 = str;
                        i3 = i4;
                        z4 = z;
                    }
                    i9 = i3 + 1;
                    i6 = i2;
                    z2 = z;
                    iIndexOfLastNonAsciiWhitespace$default = iIndexOfLastNonAsciiWhitespace$default;
                    httpUrl$Builder = httpUrl$Builder;
                    i7 = 63;
                    i8 = 35;
                }
            }
            HttpUrl$Builder httpUrl$Builder2 = httpUrl$Builder;
            i = iIndexOfLastNonAsciiWhitespace$default;
            int i10 = i6;
            HttpUrl$Builder$Companion httpUrl$Builder$Companion2 = Companion;
            int iAccess$portColonOffset = HttpUrl$Builder$Companion.access$portColonOffset(httpUrl$Builder$Companion2, str3, i9, iDelimiterOffset);
            int i11 = iAccess$portColonOffset + 1;
            if (i11 < iDelimiterOffset) {
                this.host = HostnamesKt.toCanonicalHost(HttpUrl$Companion.percentDecode$okhttp$default(HttpUrl.Companion, str3, i9, iAccess$portColonOffset, false, 4, null));
                int iAccess$parsePort = HttpUrl$Builder$Companion.access$parsePort(httpUrl$Builder$Companion2, str3, i11, iDelimiterOffset);
                this.port = iAccess$parsePort;
                if (iAccess$parsePort == i10) {
                    u42.a("Invalid URL port: \"", str3.substring(i11, iDelimiterOffset), 34);
                    return httpUrl$Builder2;
                }
            } else {
                HttpUrl$Companion httpUrl$Companion2 = HttpUrl.Companion;
                this.host = HostnamesKt.toCanonicalHost(HttpUrl$Companion.percentDecode$okhttp$default(httpUrl$Companion2, str3, i9, iAccess$portColonOffset, false, 4, null));
                String str4 = this.scheme;
                str4.getClass();
                this.port = httpUrl$Companion2.defaultPort(str4);
            }
            if (this.host == null) {
                u42.a("Invalid URL host: \"", str3.substring(i9, iAccess$portColonOffset), 34);
                return httpUrl$Builder2;
            }
            iIndexOfFirstNonAsciiWhitespace$default = iDelimiterOffset;
        } else {
            this.encodedUsername = httpUrl.encodedUsername();
            this.encodedPassword = httpUrl.encodedPassword();
            this.host = httpUrl.host();
            this.port = httpUrl.port();
            this.encodedPathSegments.clear();
            this.encodedPathSegments.addAll(httpUrl.encodedPathSegments());
            if (iIndexOfFirstNonAsciiWhitespace$default == iIndexOfLastNonAsciiWhitespace$default || str3.charAt(iIndexOfFirstNonAsciiWhitespace$default) == '#') {
                encodedQuery(httpUrl.encodedQuery());
            }
            i = iIndexOfLastNonAsciiWhitespace$default;
        }
        int i12 = i;
        int iDelimiterOffset3 = Util.delimiterOffset(str3, "?#", iIndexOfFirstNonAsciiWhitespace$default, i12);
        resolvePath(str3, iIndexOfFirstNonAsciiWhitespace$default, iDelimiterOffset3);
        if (iDelimiterOffset3 >= i12 || str3.charAt(iDelimiterOffset3) != '?') {
            c = '#';
            i5 = iDelimiterOffset3;
        } else {
            c = '#';
            int iDelimiterOffset4 = Util.delimiterOffset(str3, '#', iDelimiterOffset3, i12);
            HttpUrl$Companion httpUrl$Companion3 = HttpUrl.Companion;
            this.encodedQueryNamesAndValues = httpUrl$Companion3.toQueryNamesAndValues$okhttp(HttpUrl$Companion.canonicalize$okhttp$default(httpUrl$Companion3, str3, iDelimiterOffset3 + 1, iDelimiterOffset4, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 208, null));
            i5 = iDelimiterOffset4;
        }
        if (i5 < i12 && str3.charAt(i5) == c) {
            this.encodedFragment = HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str3, i5 + 1, i12, "", true, false, false, true, null, 176, null);
        }
        return this;
    }

    public final HttpUrl$Builder password(String str) {
        str.getClass();
        this.encodedPassword = HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
        return this;
    }

    public final HttpUrl$Builder port(int i) {
        if (1 > i || i >= 65536) {
            s75.a("unexpected port: ", i);
            return null;
        }
        this.port = i;
        return this;
    }

    public final HttpUrl$Builder query(String str) {
        HttpUrl$Companion httpUrl$Companion;
        String strCanonicalize$okhttp$default;
        this.encodedQueryNamesAndValues = (str == null || (strCanonicalize$okhttp$default = HttpUrl$Companion.canonicalize$okhttp$default((httpUrl$Companion = HttpUrl.Companion), str, 0, 0, HttpUrl.QUERY_ENCODE_SET, false, false, true, false, null, 219, null)) == null) ? null : httpUrl$Companion.toQueryNamesAndValues$okhttp(strCanonicalize$okhttp$default);
        return this;
    }

    public final HttpUrl$Builder reencodeForUri$okhttp() {
        String str = this.host;
        this.host = str != null ? new v44("[\"<>^`{|}]").replace(str, "") : null;
        int size = this.encodedPathSegments.size();
        for (int i = 0; i < size; i++) {
            List<String> list = this.encodedPathSegments;
            list.set(i, HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, list.get(i), 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, true, true, false, false, null, 227, null));
        }
        List<String> list2 = this.encodedQueryNamesAndValues;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = list2.get(i2);
                list2.set(i2, str2 != null ? HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET_URI, true, true, true, false, null, 195, null) : null);
            }
        }
        String str3 = this.encodedFragment;
        this.encodedFragment = str3 != null ? HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str3, 0, 0, HttpUrl.FRAGMENT_ENCODE_SET_URI, true, true, false, true, null, 163, null) : null;
        return this;
    }

    public final HttpUrl$Builder removeAllEncodedQueryParameters(String str) {
        str.getClass();
        if (this.encodedQueryNamesAndValues == null) {
            return this;
        }
        removeAllCanonicalQueryParameters(HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null));
        return this;
    }

    public final HttpUrl$Builder removeAllQueryParameters(String str) {
        str.getClass();
        if (this.encodedQueryNamesAndValues == null) {
            return this;
        }
        removeAllCanonicalQueryParameters(HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, 219, null));
        return this;
    }

    public final HttpUrl$Builder removePathSegment(int i) {
        this.encodedPathSegments.remove(i);
        if (this.encodedPathSegments.isEmpty()) {
            this.encodedPathSegments.add("");
        }
        return this;
    }

    public final HttpUrl$Builder scheme(String str) {
        str.getClass();
        if (ap4.p(str, "http", true)) {
            this.scheme = "http";
            return this;
        }
        if (ap4.p(str, "https", true)) {
            this.scheme = "https";
            return this;
        }
        b.a("unexpected scheme: ", str);
        return null;
    }

    public final void setEncodedFragment$okhttp(String str) {
        this.encodedFragment = str;
    }

    public final void setEncodedPassword$okhttp(String str) {
        str.getClass();
        this.encodedPassword = str;
    }

    public final HttpUrl$Builder setEncodedPathSegment(int i, String str) {
        str.getClass();
        String strCanonicalize$okhttp$default = HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, true, false, false, false, null, 243, null);
        this.encodedPathSegments.set(i, strCanonicalize$okhttp$default);
        if (!isDot(strCanonicalize$okhttp$default) && !isDotDot(strCanonicalize$okhttp$default)) {
            return this;
        }
        ra0.a("unexpected path segment: ", str);
        return null;
    }

    public final void setEncodedQueryNamesAndValues$okhttp(List<String> list) {
        this.encodedQueryNamesAndValues = list;
    }

    public final HttpUrl$Builder setEncodedQueryParameter(String str, String str2) {
        str.getClass();
        removeAllEncodedQueryParameters(str);
        addEncodedQueryParameter(str, str2);
        return this;
    }

    public final void setEncodedUsername$okhttp(String str) {
        str.getClass();
        this.encodedUsername = str;
    }

    public final void setHost$okhttp(String str) {
        this.host = str;
    }

    public final HttpUrl$Builder setPathSegment(int i, String str) {
        str.getClass();
        String strCanonicalize$okhttp$default = HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, false, false, false, false, null, 251, null);
        if (isDot(strCanonicalize$okhttp$default) || isDotDot(strCanonicalize$okhttp$default)) {
            ra0.a("unexpected path segment: ", str);
            return null;
        }
        this.encodedPathSegments.set(i, strCanonicalize$okhttp$default);
        return this;
    }

    public final void setPort$okhttp(int i) {
        this.port = i;
    }

    public final HttpUrl$Builder setQueryParameter(String str, String str2) {
        str.getClass();
        removeAllQueryParameters(str);
        addQueryParameter(str, str2);
        return this;
    }

    public final void setScheme$okhttp(String str) {
        this.scheme = str;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.scheme;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.encodedUsername.length() > 0 || this.encodedPassword.length() > 0) {
            sb.append(this.encodedUsername);
            if (this.encodedPassword.length() > 0) {
                sb.append(':');
                sb.append(this.encodedPassword);
            }
            sb.append('@');
        }
        String str2 = this.host;
        if (str2 != null) {
            str2.getClass();
            if (cp4.F(str2, ':', false, 2, null)) {
                sb.append('[');
                sb.append(this.host);
                sb.append(']');
            } else {
                sb.append(this.host);
            }
        }
        if (this.port != -1 || this.scheme != null) {
            int iEffectivePort = effectivePort();
            String str3 = this.scheme;
            if (str3 != null) {
                HttpUrl$Companion httpUrl$Companion = HttpUrl.Companion;
                str3.getClass();
                if (iEffectivePort != httpUrl$Companion.defaultPort(str3)) {
                    sb.append(':');
                    sb.append(iEffectivePort);
                }
            } else {
                sb.append(':');
                sb.append(iEffectivePort);
            }
        }
        HttpUrl$Companion httpUrl$Companion2 = HttpUrl.Companion;
        httpUrl$Companion2.toPathString$okhttp(this.encodedPathSegments, sb);
        if (this.encodedQueryNamesAndValues != null) {
            sb.append('?');
            List<String> list = this.encodedQueryNamesAndValues;
            list.getClass();
            httpUrl$Companion2.toQueryString$okhttp(list, sb);
        }
        if (this.encodedFragment != null) {
            sb.append('#');
            sb.append(this.encodedFragment);
        }
        return sb.toString();
    }

    public final HttpUrl$Builder username(String str) {
        str.getClass();
        this.encodedUsername = HttpUrl$Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
        return this;
    }

    public final HttpUrl$Builder addPathSegments(String str) {
        str.getClass();
        return addPathSegments(str, false);
    }
}
