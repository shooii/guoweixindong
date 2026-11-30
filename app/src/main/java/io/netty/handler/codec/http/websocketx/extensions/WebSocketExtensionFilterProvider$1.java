package io.netty.handler.codec.http.websocketx.extensions;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketExtensionFilterProvider$1 implements WebSocketExtensionFilterProvider {
    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionFilterProvider
    public WebSocketExtensionFilter decoderFilter() {
        return WebSocketExtensionFilter.NEVER_SKIP;
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionFilterProvider
    public WebSocketExtensionFilter encoderFilter() {
        return WebSocketExtensionFilter.NEVER_SKIP;
    }
}
