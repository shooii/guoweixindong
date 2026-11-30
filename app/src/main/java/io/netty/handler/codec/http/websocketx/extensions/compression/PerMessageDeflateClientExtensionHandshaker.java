package io.netty.handler.codec.http.websocketx.extensions.compression;

import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtension;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionData;
import io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionFilterProvider;
import io.netty.util.internal.ObjectUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PerMessageDeflateClientExtensionHandshaker implements WebSocketClientExtensionHandshaker {
    private final boolean allowClientNoContext;
    private final boolean allowClientWindowSize;
    private final int compressionLevel;
    private final WebSocketExtensionFilterProvider extensionFilterProvider;
    private final boolean requestedServerNoContext;
    private final int requestedServerWindowSize;

    public PerMessageDeflateClientExtensionHandshaker(int i, boolean z, int i2, boolean z2, boolean z3, WebSocketExtensionFilterProvider webSocketExtensionFilterProvider) {
        if (i2 > 15 || i2 < 8) {
            ym5.a("requestedServerWindowSize: ", i2, " (expected: 8-15)");
            throw null;
        }
        if (i < 0 || i > 9) {
            ym5.a("compressionLevel: ", i, " (expected: 0-9)");
            throw null;
        }
        this.compressionLevel = i;
        this.allowClientWindowSize = z;
        this.requestedServerWindowSize = i2;
        this.allowClientNoContext = z2;
        this.requestedServerNoContext = z3;
        this.extensionFilterProvider = (WebSocketExtensionFilterProvider) ObjectUtil.checkNotNull(webSocketExtensionFilterProvider, "extensionFilterProvider");
    }

    public static /* synthetic */ int access$000(PerMessageDeflateClientExtensionHandshaker perMessageDeflateClientExtensionHandshaker) {
        return perMessageDeflateClientExtensionHandshaker.compressionLevel;
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker
    public WebSocketClientExtension handshakeExtension(WebSocketExtensionData webSocketExtensionData) {
        if (!"permessage-deflate".equals(webSocketExtensionData.name())) {
            return null;
        }
        Iterator<Map$Entry<String, String>> it = webSocketExtensionData.parameters().entrySet().iterator();
        boolean z = false;
        boolean z2 = true;
        int i = 15;
        int i2 = 15;
        boolean z3 = false;
        boolean z4 = false;
        while (z2 && it.hasNext()) {
            Map$Entry<String, String> next = it.next();
            if ("client_max_window_bits".equalsIgnoreCase(next.getKey())) {
                if (!this.allowClientWindowSize || (i2 = Integer.parseInt(next.getValue())) > 15 || i2 < 8) {
                    z2 = false;
                }
            } else if ("server_max_window_bits".equalsIgnoreCase(next.getKey())) {
                i = Integer.parseInt(next.getValue());
                if (i > 15 || i < 8) {
                    z2 = false;
                }
            } else if ("client_no_context_takeover".equalsIgnoreCase(next.getKey())) {
                if (this.allowClientNoContext) {
                    z4 = true;
                } else {
                    z2 = false;
                }
            } else if ("server_no_context_takeover".equalsIgnoreCase(next.getKey())) {
                z3 = true;
            } else {
                z2 = false;
            }
        }
        if ((!this.requestedServerNoContext || z3) && this.requestedServerWindowSize >= i) {
            z = z2;
        }
        if (z) {
            return new PerMessageDeflateClientExtensionHandshaker$PermessageDeflateExtension(this, z3, i, z4, i2, this.extensionFilterProvider);
        }
        return null;
    }

    @Override // io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker
    public WebSocketExtensionData newRequestData() {
        HashMap map = new HashMap(4);
        if (this.requestedServerNoContext) {
            map.put("server_no_context_takeover", null);
        }
        if (this.allowClientNoContext) {
            map.put("client_no_context_takeover", null);
        }
        int i = this.requestedServerWindowSize;
        if (i != 15) {
            map.put("server_max_window_bits", Integer.toString(i));
        }
        if (this.allowClientWindowSize) {
            map.put("client_max_window_bits", null);
        }
        return new WebSocketExtensionData("permessage-deflate", map);
    }

    public PerMessageDeflateClientExtensionHandshaker(int i, boolean z, int i2, boolean z2, boolean z3) {
        this(i, z, i2, z2, z3, WebSocketExtensionFilterProvider.DEFAULT);
    }

    public PerMessageDeflateClientExtensionHandshaker() {
        this(6, ZlibCodecFactory.isSupportingWindowSizeAndMemLevel(), 15, false, false);
    }
}
