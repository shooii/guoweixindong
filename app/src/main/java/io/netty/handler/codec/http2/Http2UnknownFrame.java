package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Http2UnknownFrame extends Http2StreamFrame, ByteBufHolder {
    Http2UnknownFrame copy();

    Http2UnknownFrame duplicate();

    Http2Flags flags();

    byte frameType();

    Http2UnknownFrame replace(ByteBuf byteBuf);

    Http2UnknownFrame retain();

    Http2UnknownFrame retain(int i);

    Http2UnknownFrame retainedDuplicate();

    @Override // io.netty.handler.codec.http2.Http2StreamFrame
    Http2FrameStream stream();

    @Override // io.netty.handler.codec.http2.Http2StreamFrame
    Http2UnknownFrame stream(Http2FrameStream http2FrameStream);

    Http2UnknownFrame touch();

    Http2UnknownFrame touch(Object obj);
}
