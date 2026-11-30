package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtension;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionFilterProvider;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeflateFrameClientExtensionHandshaker$DeflateFrameClientExtension implements WebSocketClientExtension {
    private final int compressionLevel;
    private final WebSocketExtensionFilterProvider extensionFilterProvider;

    public DeflateFrameClientExtensionHandshaker$DeflateFrameClientExtension(int i, WebSocketExtensionFilterProvider webSocketExtensionFilterProvider) {
        this.compressionLevel = i;
        this.extensionFilterProvider = webSocketExtensionFilterProvider;
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
    public WebSocketExtensionDecoder newExtensionDecoder() {
        return new PerFrameDeflateDecoder(false, this.extensionFilterProvider.decoderFilter());
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
    public WebSocketExtensionEncoder newExtensionEncoder() {
        return new PerFrameDeflateEncoder(this.compressionLevel, 15, false, this.extensionFilterProvider.encoderFilter());
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
    public int rsv() {
        return 4;
    }
}
