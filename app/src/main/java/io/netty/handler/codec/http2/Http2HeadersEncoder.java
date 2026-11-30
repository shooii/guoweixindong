package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Http2HeadersEncoder {
    public static final Http2HeadersEncoder$SensitivityDetector NEVER_SENSITIVE = new Http2HeadersEncoder$1();
    public static final Http2HeadersEncoder$SensitivityDetector ALWAYS_SENSITIVE = new Http2HeadersEncoder$2();

    Http2HeadersEncoder$Configuration configuration();

    void encodeHeaders(int i, Http2Headers http2Headers, ByteBuf byteBuf) throws Http2Exception;
}
