package io.netty.handler.codec.http2;

import io.netty.util.AsciiString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum HttpConversionUtil$ExtensionHeaderNames {
    STREAM_ID("x-http2-stream-id"),
    SCHEME("x-http2-scheme"),
    PATH("x-http2-path"),
    STREAM_PROMISE_ID("x-http2-stream-promise-id"),
    STREAM_DEPENDENCY_ID("x-http2-stream-dependency-id"),
    STREAM_WEIGHT("x-http2-stream-weight");

    private final AsciiString text;

    HttpConversionUtil$ExtensionHeaderNames(String str) {
        this.text = AsciiString.cached(str);
    }

    public AsciiString text() {
        return this.text;
    }
}
