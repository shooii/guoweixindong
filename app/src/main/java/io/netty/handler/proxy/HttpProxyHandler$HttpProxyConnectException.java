package io.netty.handler.proxy;

import io.netty.handler.codec.http.HttpHeaders;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpProxyHandler$HttpProxyConnectException extends ProxyConnectException {
    private static final long serialVersionUID = -8824334609292146066L;
    private final HttpHeaders headers;

    public HttpProxyHandler$HttpProxyConnectException(String str, HttpHeaders httpHeaders) {
        super(str);
        this.headers = httpHeaders;
    }

    public HttpHeaders headers() {
        return this.headers;
    }
}
