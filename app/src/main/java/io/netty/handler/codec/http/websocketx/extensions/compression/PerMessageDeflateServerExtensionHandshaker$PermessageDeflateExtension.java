package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionDecoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionEncoder;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionFilterProvider;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtension;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PerMessageDeflateServerExtensionHandshaker$PermessageDeflateExtension implements WebSocketServerExtension {
    private final boolean clientNoContext;
    private final int clientWindowSize;
    private final int compressionLevel;
    private final WebSocketExtensionFilterProvider extensionFilterProvider;
    private final boolean serverNoContext;
    private final int serverWindowSize;

    public PerMessageDeflateServerExtensionHandshaker$PermessageDeflateExtension(int i, boolean z, int i2, boolean z2, int i3, WebSocketExtensionFilterProvider webSocketExtensionFilterProvider) {
        this.compressionLevel = i;
        this.serverNoContext = z;
        this.serverWindowSize = i2;
        this.clientNoContext = z2;
        this.clientWindowSize = i3;
        this.extensionFilterProvider = webSocketExtensionFilterProvider;
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
    public WebSocketExtensionDecoder newExtensionDecoder() {
        return new PerMessageDeflateDecoder(this.clientNoContext, this.extensionFilterProvider.decoderFilter());
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
    public WebSocketExtensionEncoder newExtensionEncoder() {
        return new PerMessageDeflateEncoder(this.compressionLevel, this.serverWindowSize, this.serverNoContext, this.extensionFilterProvider.encoderFilter());
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtension
    public WebSocketExtensionData newReponseData() {
        HashMap map = new HashMap(4);
        if (this.serverNoContext) {
            map.put("server_no_context_takeover", null);
        }
        if (this.clientNoContext) {
            map.put("client_no_context_takeover", null);
        }
        int i = this.serverWindowSize;
        if (i != 15) {
            map.put("server_max_window_bits", Integer.toString(i));
        }
        int i2 = this.clientWindowSize;
        if (i2 != 15) {
            map.put("client_max_window_bits", Integer.toString(i2));
        }
        return new WebSocketExtensionData("permessage-deflate", map);
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketExtension
    public int rsv() {
        return 4;
    }
}
