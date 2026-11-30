package io.netty.handler.codec.http.websocketx;

import io.netty.handler.codec.http.HttpHeaders;
import io.netty.util.internal.ObjectUtil;
import java.net.URI;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WebSocketClientProtocolConfig$Builder {
    private boolean absoluteUpgradeUrl;
    private boolean allowExtensions;
    private boolean allowMaskMismatch;
    private HttpHeaders customHeaders;
    private boolean dropPongFrames;
    private long forceCloseTimeoutMillis;
    private boolean generateOriginHeader;
    private boolean handleCloseFrames;
    private long handshakeTimeoutMillis;
    private int maxFramePayloadLength;
    private boolean performMasking;
    private WebSocketCloseStatus sendCloseFrame;
    private String subprotocol;
    private WebSocketVersion version;
    private URI webSocketUri;

    private WebSocketClientProtocolConfig$Builder(WebSocketClientProtocolConfig webSocketClientProtocolConfig) {
        this(((WebSocketClientProtocolConfig) ObjectUtil.checkNotNull(webSocketClientProtocolConfig, "clientConfig")).webSocketUri(), webSocketClientProtocolConfig.subprotocol(), webSocketClientProtocolConfig.version(), webSocketClientProtocolConfig.allowExtensions(), webSocketClientProtocolConfig.customHeaders(), webSocketClientProtocolConfig.maxFramePayloadLength(), webSocketClientProtocolConfig.performMasking(), webSocketClientProtocolConfig.allowMaskMismatch(), webSocketClientProtocolConfig.handleCloseFrames(), webSocketClientProtocolConfig.sendCloseFrame(), webSocketClientProtocolConfig.dropPongFrames(), webSocketClientProtocolConfig.handshakeTimeoutMillis(), webSocketClientProtocolConfig.forceCloseTimeoutMillis(), webSocketClientProtocolConfig.absoluteUpgradeUrl(), webSocketClientProtocolConfig.generateOriginHeader());
    }

    public WebSocketClientProtocolConfig$Builder absoluteUpgradeUrl(boolean z) {
        this.absoluteUpgradeUrl = z;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder allowExtensions(boolean z) {
        this.allowExtensions = z;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder allowMaskMismatch(boolean z) {
        this.allowMaskMismatch = z;
        return this;
    }

    public WebSocketClientProtocolConfig build() {
        return new WebSocketClientProtocolConfig(this.webSocketUri, this.subprotocol, this.version, this.allowExtensions, this.customHeaders, this.maxFramePayloadLength, this.performMasking, this.allowMaskMismatch, this.handleCloseFrames, this.sendCloseFrame, this.dropPongFrames, this.handshakeTimeoutMillis, this.forceCloseTimeoutMillis, this.absoluteUpgradeUrl, this.generateOriginHeader, null);
    }

    public WebSocketClientProtocolConfig$Builder customHeaders(HttpHeaders httpHeaders) {
        this.customHeaders = httpHeaders;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder dropPongFrames(boolean z) {
        this.dropPongFrames = z;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder forceCloseTimeoutMillis(long j) {
        this.forceCloseTimeoutMillis = j;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder generateOriginHeader(boolean z) {
        this.generateOriginHeader = z;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder handleCloseFrames(boolean z) {
        this.handleCloseFrames = z;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder handshakeTimeoutMillis(long j) {
        this.handshakeTimeoutMillis = j;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder maxFramePayloadLength(int i) {
        this.maxFramePayloadLength = i;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder performMasking(boolean z) {
        this.performMasking = z;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder sendCloseFrame(WebSocketCloseStatus webSocketCloseStatus) {
        this.sendCloseFrame = webSocketCloseStatus;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder subprotocol(String str) {
        this.subprotocol = str;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder version(WebSocketVersion webSocketVersion) {
        this.version = webSocketVersion;
        return this;
    }

    public WebSocketClientProtocolConfig$Builder webSocketUri(String str) {
        return webSocketUri(URI.create(str));
    }

    public WebSocketClientProtocolConfig$Builder webSocketUri(URI uri) {
        this.webSocketUri = uri;
        return this;
    }

    public /* synthetic */ WebSocketClientProtocolConfig$Builder(URI uri, String str, WebSocketVersion webSocketVersion, boolean z, HttpHeaders httpHeaders, int i, boolean z2, boolean z3, boolean z4, WebSocketCloseStatus webSocketCloseStatus, boolean z5, long j, long j2, boolean z6, boolean z7, WebSocketClientProtocolConfig$1 webSocketClientProtocolConfig$1) {
        this(uri, str, webSocketVersion, z, httpHeaders, i, z2, z3, z4, webSocketCloseStatus, z5, j, j2, z6, z7);
    }

    public /* synthetic */ WebSocketClientProtocolConfig$Builder(WebSocketClientProtocolConfig webSocketClientProtocolConfig, WebSocketClientProtocolConfig$1 webSocketClientProtocolConfig$1) {
        this(webSocketClientProtocolConfig);
    }

    private WebSocketClientProtocolConfig$Builder(URI uri, String str, WebSocketVersion webSocketVersion, boolean z, HttpHeaders httpHeaders, int i, boolean z2, boolean z3, boolean z4, WebSocketCloseStatus webSocketCloseStatus, boolean z5, long j, long j2, boolean z6, boolean z7) {
        this.webSocketUri = uri;
        this.subprotocol = str;
        this.version = webSocketVersion;
        this.allowExtensions = z;
        this.customHeaders = httpHeaders;
        this.maxFramePayloadLength = i;
        this.performMasking = z2;
        this.allowMaskMismatch = z3;
        this.handleCloseFrames = z4;
        this.sendCloseFrame = webSocketCloseStatus;
        this.dropPongFrames = z5;
        this.handshakeTimeoutMillis = j;
        this.forceCloseTimeoutMillis = j2;
        this.absoluteUpgradeUrl = z6;
        this.generateOriginHeader = z7;
    }
}
