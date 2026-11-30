package io.netty.handler.codec.http.websocketx;

import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WebSocketServerProtocolConfig$Builder {
    private boolean checkStartsWith;
    private WebSocketDecoderConfig decoderConfig;
    private WebSocketDecoderConfig$Builder decoderConfigBuilder;
    private boolean dropPongFrames;
    private long forceCloseTimeoutMillis;
    private boolean handleCloseFrames;
    private long handshakeTimeoutMillis;
    private WebSocketCloseStatus sendCloseFrame;
    private String subprotocols;
    private String websocketPath;

    private WebSocketServerProtocolConfig$Builder(WebSocketServerProtocolConfig webSocketServerProtocolConfig) {
        this(((WebSocketServerProtocolConfig) ObjectUtil.checkNotNull(webSocketServerProtocolConfig, "serverConfig")).websocketPath(), webSocketServerProtocolConfig.subprotocols(), webSocketServerProtocolConfig.checkStartsWith(), webSocketServerProtocolConfig.handshakeTimeoutMillis(), webSocketServerProtocolConfig.forceCloseTimeoutMillis(), webSocketServerProtocolConfig.handleCloseFrames(), webSocketServerProtocolConfig.sendCloseFrame(), webSocketServerProtocolConfig.dropPongFrames(), webSocketServerProtocolConfig.decoderConfig());
    }

    private WebSocketDecoderConfig$Builder decoderConfigBuilder() {
        WebSocketDecoderConfig$Builder webSocketDecoderConfig$Builder = this.decoderConfigBuilder;
        if (webSocketDecoderConfig$Builder != null) {
            return webSocketDecoderConfig$Builder;
        }
        WebSocketDecoderConfig$Builder builder = this.decoderConfig.toBuilder();
        this.decoderConfigBuilder = builder;
        return builder;
    }

    public WebSocketServerProtocolConfig$Builder allowExtensions(boolean z) {
        decoderConfigBuilder().allowExtensions(z);
        return this;
    }

    public WebSocketServerProtocolConfig$Builder allowMaskMismatch(boolean z) {
        decoderConfigBuilder().allowMaskMismatch(z);
        return this;
    }

    public WebSocketServerProtocolConfig build() {
        String str = this.websocketPath;
        String str2 = this.subprotocols;
        boolean z = this.checkStartsWith;
        long j = this.handshakeTimeoutMillis;
        long j2 = this.forceCloseTimeoutMillis;
        boolean z2 = this.handleCloseFrames;
        WebSocketCloseStatus webSocketCloseStatus = this.sendCloseFrame;
        boolean z3 = this.dropPongFrames;
        WebSocketDecoderConfig$Builder webSocketDecoderConfig$Builder = this.decoderConfigBuilder;
        return new WebSocketServerProtocolConfig(str, str2, z, j, j2, z2, webSocketCloseStatus, z3, webSocketDecoderConfig$Builder == null ? this.decoderConfig : webSocketDecoderConfig$Builder.build(), null);
    }

    public WebSocketServerProtocolConfig$Builder checkStartsWith(boolean z) {
        this.checkStartsWith = z;
        return this;
    }

    public WebSocketServerProtocolConfig$Builder closeOnProtocolViolation(boolean z) {
        decoderConfigBuilder().closeOnProtocolViolation(z);
        return this;
    }

    public WebSocketServerProtocolConfig$Builder decoderConfig(WebSocketDecoderConfig webSocketDecoderConfig) {
        if (webSocketDecoderConfig == null) {
            webSocketDecoderConfig = WebSocketDecoderConfig.DEFAULT;
        }
        this.decoderConfig = webSocketDecoderConfig;
        this.decoderConfigBuilder = null;
        return this;
    }

    public WebSocketServerProtocolConfig$Builder dropPongFrames(boolean z) {
        this.dropPongFrames = z;
        return this;
    }

    public WebSocketServerProtocolConfig$Builder expectMaskedFrames(boolean z) {
        decoderConfigBuilder().expectMaskedFrames(z);
        return this;
    }

    public WebSocketServerProtocolConfig$Builder forceCloseTimeoutMillis(long j) {
        this.forceCloseTimeoutMillis = j;
        return this;
    }

    public WebSocketServerProtocolConfig$Builder handleCloseFrames(boolean z) {
        this.handleCloseFrames = z;
        return this;
    }

    public WebSocketServerProtocolConfig$Builder handshakeTimeoutMillis(long j) {
        this.handshakeTimeoutMillis = j;
        return this;
    }

    public WebSocketServerProtocolConfig$Builder maxFramePayloadLength(int i) {
        decoderConfigBuilder().maxFramePayloadLength(i);
        return this;
    }

    public WebSocketServerProtocolConfig$Builder sendCloseFrame(WebSocketCloseStatus webSocketCloseStatus) {
        this.sendCloseFrame = webSocketCloseStatus;
        return this;
    }

    public WebSocketServerProtocolConfig$Builder subprotocols(String str) {
        this.subprotocols = str;
        return this;
    }

    public WebSocketServerProtocolConfig$Builder websocketPath(String str) {
        this.websocketPath = str;
        return this;
    }

    public WebSocketServerProtocolConfig$Builder withUTF8Validator(boolean z) {
        decoderConfigBuilder().withUTF8Validator(z);
        return this;
    }

    public /* synthetic */ WebSocketServerProtocolConfig$Builder(String str, String str2, boolean z, long j, long j2, boolean z2, WebSocketCloseStatus webSocketCloseStatus, boolean z3, WebSocketDecoderConfig webSocketDecoderConfig, WebSocketServerProtocolConfig$1 webSocketServerProtocolConfig$1) {
        this(str, str2, z, j, j2, z2, webSocketCloseStatus, z3, webSocketDecoderConfig);
    }

    public /* synthetic */ WebSocketServerProtocolConfig$Builder(WebSocketServerProtocolConfig webSocketServerProtocolConfig, WebSocketServerProtocolConfig$1 webSocketServerProtocolConfig$1) {
        this(webSocketServerProtocolConfig);
    }

    private WebSocketServerProtocolConfig$Builder(String str, String str2, boolean z, long j, long j2, boolean z2, WebSocketCloseStatus webSocketCloseStatus, boolean z3, WebSocketDecoderConfig webSocketDecoderConfig) {
        this.websocketPath = str;
        this.subprotocols = str2;
        this.checkStartsWith = z;
        this.handshakeTimeoutMillis = j;
        this.forceCloseTimeoutMillis = j2;
        this.handleCloseFrames = z2;
        this.sendCloseFrame = webSocketCloseStatus;
        this.dropPongFrames = z3;
        this.decoderConfig = webSocketDecoderConfig;
    }
}
