package io.netty.handler.codec.spdy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum SpdyHeaderBlockRawDecoder$State {
    READ_NUM_HEADERS,
    READ_NAME_LENGTH,
    READ_NAME,
    SKIP_NAME,
    READ_VALUE_LENGTH,
    READ_VALUE,
    SKIP_VALUE,
    END_HEADER_BLOCK,
    ERROR
}
