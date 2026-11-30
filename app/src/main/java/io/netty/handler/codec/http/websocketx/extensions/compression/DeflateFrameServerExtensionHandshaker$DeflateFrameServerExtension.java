package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionFilterProvider;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtension;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeflateFrameServerExtensionHandshaker$DeflateFrameServerExtension implements WebSocketServerExtension {
    private final int compressionLevel;
    private final WebSocketExtensionFilterProvider extensionFilterProvider;
    private final String extensionName;

    public DeflateFrameServerExtensionHandshaker$DeflateFrameServerExtension(int i, String str, WebSocketExtensionFilterProvider webSocketExtensionFilterProvider) {
        this.extensionName = str;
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

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtension
    public WebSocketExtensionData newReponseData() {
        return new WebSocketExtensionData(this.extensionName, Collections.EMPTY_MAP);
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
    public int rsv() {
        return 4;
    }
}
