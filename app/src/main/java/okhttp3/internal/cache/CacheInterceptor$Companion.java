package okhttp3.internal.cache;

import defpackage.ap4;
import defpackage.ts0;
import io.netty.handler.codec.http.HttpHeaders$Names;
import okhttp3.Headers;
import okhttp3.Headers$Builder;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CacheInterceptor$Companion {
    public /* synthetic */ CacheInterceptor$Companion(ts0 ts0Var) {
        this();
    }

    public static final /* synthetic */ Headers access$combine(CacheInterceptor$Companion cacheInterceptor$Companion, Headers headers, Headers headers2) {
        return cacheInterceptor$Companion.combine(headers, headers2);
    }

    public static final /* synthetic */ Response access$stripBody(CacheInterceptor$Companion cacheInterceptor$Companion, Response response) {
        return cacheInterceptor$Companion.stripBody(response);
    }

    private final Headers combine(Headers headers, Headers headers2) {
        Headers$Builder headers$Builder = new Headers$Builder();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String strName = headers.name(i);
            String strValue = headers.value(i);
            if ((!ap4.p(HttpHeaders$Names.WARNING, strName, true) || !ap4.B(strValue, "1", false, 2, null)) && (isContentSpecificHeader(strName) || !isEndToEnd(strName) || headers2.get(strName) == null)) {
                headers$Builder.addLenient$okhttp(strName, strValue);
            }
        }
        int size2 = headers2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            String strName2 = headers2.name(i2);
            if (!isContentSpecificHeader(strName2) && isEndToEnd(strName2)) {
                headers$Builder.addLenient$okhttp(strName2, headers2.value(i2));
            }
        }
        return headers$Builder.build();
    }

    private final boolean isContentSpecificHeader(String str) {
        return ap4.p("Content-Length", str, true) || ap4.p("Content-Encoding", str, true) || ap4.p("Content-Type", str, true);
    }

    private final boolean isEndToEnd(String str) {
        return (ap4.p("Connection", str, true) || ap4.p("Keep-Alive", str, true) || ap4.p("Proxy-Authenticate", str, true) || ap4.p(HttpHeaders$Names.PROXY_AUTHORIZATION, str, true) || ap4.p(HttpHeaders$Names.TE, str, true) || ap4.p("Trailers", str, true) || ap4.p(HttpHeaders$Names.TRANSFER_ENCODING, str, true) || ap4.p("Upgrade", str, true)) ? false : true;
    }

    private final Response stripBody(Response response) {
        return (response != null ? response.body() : null) != null ? response.newBuilder().body(null).build() : response;
    }

    private CacheInterceptor$Companion() {
    }
}
