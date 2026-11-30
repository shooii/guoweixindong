package okhttp3;

import defpackage.ap4;
import defpackage.lr2;
import defpackage.zu;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Request$Builder {
    private RequestBody body;
    private Headers$Builder headers;
    private String method;
    private Map<Class<?>, Object> tags;
    private HttpUrl url;

    public Request$Builder(Request request) {
        request.getClass();
        this.tags = new LinkedHashMap();
        this.url = request.url();
        this.method = request.method();
        this.body = request.body();
        this.tags = request.getTags$okhttp().isEmpty() ? new LinkedHashMap<>() : lr2.r(request.getTags$okhttp());
        this.headers = request.headers().newBuilder();
    }

    public static /* synthetic */ Request$Builder delete$default(Request$Builder request$Builder, RequestBody requestBody, int i, Object obj) {
        if (obj != null) {
            zu.a("Super calls with default arguments not supported in this target, function: delete");
            return null;
        }
        if ((i & 1) != 0) {
            requestBody = Util.EMPTY_REQUEST;
        }
        return request$Builder.delete(requestBody);
    }

    public Request$Builder addHeader(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.headers.add(str, str2);
        return this;
    }

    public Request build() {
        HttpUrl httpUrl = this.url;
        if (httpUrl != null) {
            return new Request(httpUrl, this.method, this.headers.build(), this.body, Util.toImmutableMap(this.tags));
        }
        uk5.a("url == null");
        return null;
    }

    public Request$Builder cacheControl(CacheControl cacheControl) {
        cacheControl.getClass();
        String string = cacheControl.toString();
        return string.length() == 0 ? removeHeader("Cache-Control") : header("Cache-Control", string);
    }

    public final Request$Builder delete() {
        return delete$default(this, null, 1, null);
    }

    public Request$Builder get() {
        return method("GET", null);
    }

    public final RequestBody getBody$okhttp() {
        return this.body;
    }

    public final Headers$Builder getHeaders$okhttp() {
        return this.headers;
    }

    public final String getMethod$okhttp() {
        return this.method;
    }

    public final Map<Class<?>, Object> getTags$okhttp() {
        return this.tags;
    }

    public final HttpUrl getUrl$okhttp() {
        return this.url;
    }

    public Request$Builder head() {
        return method("HEAD", null);
    }

    public Request$Builder header(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.headers.set(str, str2);
        return this;
    }

    public Request$Builder headers(Headers headers) {
        headers.getClass();
        this.headers = headers.newBuilder();
        return this;
    }

    public Request$Builder method(String str, RequestBody requestBody) {
        str.getClass();
        if (str.length() <= 0) {
            xm5.a("method.isEmpty() == true");
            return null;
        }
        if (requestBody == null) {
            if (HttpMethod.requiresRequestBody(str)) {
                throw new IllegalArgumentException(("method " + str + " must have a request body.").toString());
            }
        } else if (!HttpMethod.permitsRequestBody(str)) {
            throw new IllegalArgumentException(("method " + str + " must not have a request body.").toString());
        }
        this.method = str;
        this.body = requestBody;
        return this;
    }

    public Request$Builder patch(RequestBody requestBody) {
        requestBody.getClass();
        return method("PATCH", requestBody);
    }

    public Request$Builder post(RequestBody requestBody) {
        requestBody.getClass();
        return method("POST", requestBody);
    }

    public Request$Builder put(RequestBody requestBody) {
        requestBody.getClass();
        return method("PUT", requestBody);
    }

    public Request$Builder removeHeader(String str) {
        str.getClass();
        this.headers.removeAll(str);
        return this;
    }

    public final void setBody$okhttp(RequestBody requestBody) {
        this.body = requestBody;
    }

    public final void setHeaders$okhttp(Headers$Builder headers$Builder) {
        headers$Builder.getClass();
        this.headers = headers$Builder;
    }

    public final void setMethod$okhttp(String str) {
        str.getClass();
        this.method = str;
    }

    public final void setTags$okhttp(Map<Class<?>, Object> map) {
        map.getClass();
        this.tags = map;
    }

    public final void setUrl$okhttp(HttpUrl httpUrl) {
        this.url = httpUrl;
    }

    public <T> Request$Builder tag(Class<? super T> cls, T t) {
        cls.getClass();
        Map<Class<?>, Object> map = this.tags;
        if (t == null) {
            map.remove(cls);
            return this;
        }
        if (map.isEmpty()) {
            this.tags = new LinkedHashMap();
        }
        Map<Class<?>, Object> map2 = this.tags;
        T tCast = cls.cast(t);
        tCast.getClass();
        map2.put(cls, tCast);
        return this;
    }

    public Request$Builder url(String str) {
        str.getClass();
        if (ap4.z(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (ap4.z(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        return url(HttpUrl.Companion.get(str));
    }

    public Request$Builder delete(RequestBody requestBody) {
        return method("DELETE", requestBody);
    }

    public Request$Builder tag(Object obj) {
        return tag(Object.class, obj);
    }

    public Request$Builder url(HttpUrl httpUrl) {
        httpUrl.getClass();
        this.url = httpUrl;
        return this;
    }

    public Request$Builder url(URL url) {
        url.getClass();
        HttpUrl$Companion httpUrl$Companion = HttpUrl.Companion;
        String string = url.toString();
        string.getClass();
        return url(httpUrl$Companion.get(string));
    }

    public Request$Builder() {
        this.tags = new LinkedHashMap();
        this.method = "GET";
        this.headers = new Headers$Builder();
    }
}
