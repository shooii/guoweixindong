package io.netty.handler.codec.spdy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum SpdyFrameDecoder$State {
    READ_COMMON_HEADER,
    READ_DATA_FRAME,
    READ_SYN_STREAM_FRAME,
    READ_SYN_REPLY_FRAME,
    READ_RST_STREAM_FRAME,
    READ_SETTINGS_FRAME,
    READ_SETTING,
    READ_PING_FRAME,
    READ_GOAWAY_FRAME,
    READ_HEADERS_FRAME,
    READ_WINDOW_UPDATE_FRAME,
    READ_HEADER_BLOCK,
    DISCARD_FRAME,
    FRAME_ERROR
}
