package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Http2Connection$Listener {
    void onGoAwayReceived(int i, long j, ByteBuf byteBuf);

    void onGoAwaySent(int i, long j, ByteBuf byteBuf);

    void onStreamActive(Http2Stream http2Stream);

    void onStreamAdded(Http2Stream http2Stream);

    void onStreamClosed(Http2Stream http2Stream);

    void onStreamHalfClosed(Http2Stream http2Stream);

    void onStreamRemoved(Http2Stream http2Stream);
}
