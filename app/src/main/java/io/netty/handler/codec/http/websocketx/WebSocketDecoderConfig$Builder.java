package io.netty.handler.codec.http.websocketx;

import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WebSocketDecoderConfig$Builder {
    private boolean allowExtensions;
    private boolean allowMaskMismatch;
    private boolean closeOnProtocolViolation;
    private boolean expectMaskedFrames;
    private int maxFramePayloadLength;
    private boolean withUTF8Validator;

    private WebSocketDecoderConfig$Builder(WebSocketDecoderConfig webSocketDecoderConfig) {
        ObjectUtil.checkNotNull(webSocketDecoderConfig, "decoderConfig");
        this.maxFramePayloadLength = webSocketDecoderConfig.maxFramePayloadLength();
        this.expectMaskedFrames = webSocketDecoderConfig.expectMaskedFrames();
        this.allowMaskMismatch = webSocketDecoderConfig.allowMaskMismatch();
        this.allowExtensions = webSocketDecoderConfig.allowExtensions();
        this.closeOnProtocolViolation = webSocketDecoderConfig.closeOnProtocolViolation();
        this.withUTF8Validator = webSocketDecoderConfig.withUTF8Validator();
    }

    public WebSocketDecoderConfig$Builder allowExtensions(boolean z) {
        this.allowExtensions = z;
        return this;
    }

    public WebSocketDecoderConfig$Builder allowMaskMismatch(boolean z) {
        this.allowMaskMismatch = z;
        return this;
    }

    public WebSocketDecoderConfig build() {
        return new WebSocketDecoderConfig(this.maxFramePayloadLength, this.expectMaskedFrames, this.allowMaskMismatch, this.allowExtensions, this.closeOnProtocolViolation, this.withUTF8Validator, null);
    }

    public WebSocketDecoderConfig$Builder closeOnProtocolViolation(boolean z) {
        this.closeOnProtocolViolation = z;
        return this;
    }

    public WebSocketDecoderConfig$Builder expectMaskedFrames(boolean z) {
        this.expectMaskedFrames = z;
        return this;
    }

    public WebSocketDecoderConfig$Builder maxFramePayloadLength(int i) {
        this.maxFramePayloadLength = i;
        return this;
    }

    public WebSocketDecoderConfig$Builder withUTF8Validator(boolean z) {
        this.withUTF8Validator = z;
        return this;
    }

    public /* synthetic */ WebSocketDecoderConfig$Builder(WebSocketDecoderConfig webSocketDecoderConfig, WebSocketDecoderConfig$1 webSocketDecoderConfig$1) {
        this(webSocketDecoderConfig);
    }
}
