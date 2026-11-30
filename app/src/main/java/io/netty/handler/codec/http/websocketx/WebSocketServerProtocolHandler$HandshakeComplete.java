package io.netty.handler.codec.http.websocketx;

import io.netty.handler.codec.http.HttpHeaders;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WebSocketServerProtocolHandler$HandshakeComplete {
    private final HttpHeaders requestHeaders;
    private final String requestUri;
    private final String selectedSubprotocol;

    public WebSocketServerProtocolHandler$HandshakeComplete(String str, HttpHeaders httpHeaders, String str2) {
        this.requestUri = str;
        this.requestHeaders = httpHeaders;
        this.selectedSubprotocol = str2;
    }

    public HttpHeaders requestHeaders() {
        return this.requestHeaders;
    }

    public String requestUri() {
        return this.requestUri;
    }

    public String selectedSubprotocol() {
        return this.selectedSubprotocol;
    }
}
