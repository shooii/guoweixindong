package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtension;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionFilterProvider;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PerMessageDeflateClientExtensionHandshaker$PermessageDeflateExtension implements WebSocketClientExtension {
    private final boolean clientNoContext;
    private final int clientWindowSize;
    private final WebSocketExtensionFilterProvider extensionFilterProvider;
    private final boolean serverNoContext;
    private final int serverWindowSize;
    final /* synthetic */ PerMessageDeflateClientExtensionHandshaker this$0;

    public PerMessageDeflateClientExtensionHandshaker$PermessageDeflateExtension(PerMessageDeflateClientExtensionHandshaker perMessageDeflateClientExtensionHandshaker, boolean z, int i, boolean z2, int i2, WebSocketExtensionFilterProvider webSocketExtensionFilterProvider) {
        this.this$0 = perMessageDeflateClientExtensionHandshaker;
        this.serverNoContext = z;
        this.serverWindowSize = i;
        this.clientNoContext = z2;
        this.clientWindowSize = i2;
        this.extensionFilterProvider = webSocketExtensionFilterProvider;
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
    public WebSocketExtensionDecoder newExtensionDecoder() {
        return new PerMessageDeflateDecoder(this.serverNoContext, this.extensionFilterProvider.decoderFilter());
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
    public WebSocketExtensionEncoder newExtensionEncoder() {
        return new PerMessageDeflateEncoder(PerMessageDeflateClientExtensionHandshaker.access$000(this.this$0), this.clientWindowSize, this.clientNoContext, this.extensionFilterProvider.encoderFilter());
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
    public int rsv() {
        return 4;
    }
}
