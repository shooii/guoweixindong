package okhttp3.internal.http;

import defpackage.nc2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpMethod {
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    public static final boolean permitsRequestBody(String str) {
        str.getClass();
        return (nc2.a(str, "GET") || nc2.a(str, "HEAD")) ? false : true;
    }

    public static final boolean requiresRequestBody(String str) {
        str.getClass();
        return nc2.a(str, "POST") || nc2.a(str, "PUT") || nc2.a(str, "PATCH") || nc2.a(str, "PROPPATCH") || nc2.a(str, "REPORT");
    }

    public final boolean invalidatesCache(String str) {
        str.getClass();
        return nc2.a(str, "POST") || nc2.a(str, "PATCH") || nc2.a(str, "PUT") || nc2.a(str, "DELETE") || nc2.a(str, "MOVE");
    }

    public final boolean redirectsToGet(String str) {
        str.getClass();
        return !nc2.a(str, "PROPFIND");
    }

    public final boolean redirectsWithBody(String str) {
        str.getClass();
        return nc2.a(str, "PROPFIND");
    }
}
