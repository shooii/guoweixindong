package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Http2PriorityFrame extends Http2StreamFrame {
    boolean exclusive();

    @Override // io.netty.handler.codec.http2.Http2StreamFrame
    Http2PriorityFrame stream(Http2FrameStream http2FrameStream);

    int streamDependency();

    short weight();
}
