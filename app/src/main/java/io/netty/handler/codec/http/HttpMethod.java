package io.netty.handler.codec.http;

import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpMethod implements Comparable<HttpMethod> {
    public static final HttpMethod CONNECT;
    public static final HttpMethod DELETE;
    public static final HttpMethod GET;
    public static final HttpMethod HEAD;
    public static final HttpMethod OPTIONS;
    public static final HttpMethod PATCH;
    public static final HttpMethod POST;
    public static final HttpMethod PUT;
    public static final HttpMethod TRACE;
    private static final HttpMethod$EnumNameMap<HttpMethod> methodMap;
    private final AsciiString name;

    static {
        HttpMethod httpMethod = new HttpMethod("OPTIONS");
        OPTIONS = httpMethod;
        HttpMethod httpMethod2 = new HttpMethod("GET");
        GET = httpMethod2;
        HttpMethod httpMethod3 = new HttpMethod("HEAD");
        HEAD = httpMethod3;
        HttpMethod httpMethod4 = new HttpMethod("POST");
        POST = httpMethod4;
        HttpMethod httpMethod5 = new HttpMethod("PUT");
        PUT = httpMethod5;
        HttpMethod httpMethod6 = new HttpMethod("PATCH");
        PATCH = httpMethod6;
        HttpMethod httpMethod7 = new HttpMethod("DELETE");
        DELETE = httpMethod7;
        HttpMethod httpMethod8 = new HttpMethod("TRACE");
        TRACE = httpMethod8;
        HttpMethod httpMethod9 = new HttpMethod("CONNECT");
        CONNECT = httpMethod9;
        methodMap = new HttpMethod$EnumNameMap<>(new HttpMethod$EnumNameMap$Node(httpMethod.toString(), httpMethod), new HttpMethod$EnumNameMap$Node(httpMethod2.toString(), httpMethod2), new HttpMethod$EnumNameMap$Node(httpMethod3.toString(), httpMethod3), new HttpMethod$EnumNameMap$Node(httpMethod4.toString(), httpMethod4), new HttpMethod$EnumNameMap$Node(httpMethod5.toString(), httpMethod5), new HttpMethod$EnumNameMap$Node(httpMethod6.toString(), httpMethod6), new HttpMethod$EnumNameMap$Node(httpMethod7.toString(), httpMethod7), new HttpMethod$EnumNameMap$Node(httpMethod8.toString(), httpMethod8), new HttpMethod$EnumNameMap$Node(httpMethod9.toString(), httpMethod9));
    }

    public HttpMethod(String str) {
        String strCheckNonEmptyAfterTrim = ObjectUtil.checkNonEmptyAfterTrim(str, "name");
        for (int i = 0; i < strCheckNonEmptyAfterTrim.length(); i++) {
            char cCharAt = strCheckNonEmptyAfterTrim.charAt(i);
            if (Character.isISOControl(cCharAt) || Character.isWhitespace(cCharAt)) {
                xm5.a("invalid character in name");
                throw null;
            }
        }
        this.name = AsciiString.cached(strCheckNonEmptyAfterTrim);
    }

    public static HttpMethod valueOf(String str) {
        HttpMethod httpMethod = GET;
        if (str == httpMethod.name()) {
            return httpMethod;
        }
        HttpMethod httpMethod2 = POST;
        if (str == httpMethod2.name()) {
            return httpMethod2;
        }
        HttpMethod httpMethod3 = methodMap.get(str);
        return httpMethod3 != null ? httpMethod3 : new HttpMethod(str);
    }

    public AsciiString asciiName() {
        return this.name;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(HttpMethod httpMethod) {
        if (httpMethod == this) {
            return 0;
        }
        return name().compareTo(httpMethod.name());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HttpMethod) {
            return name().equals(((HttpMethod) obj).name());
        }
        return false;
    }

    public int hashCode() {
        return name().hashCode();
    }

    public String name() {
        return this.name.toString();
    }

    public String toString() {
        return this.name.toString();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(HttpMethod httpMethod) {
        return compareTo2(httpMethod);
    }
}
