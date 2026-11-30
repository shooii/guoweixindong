package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Http2GoAwayFrame extends Http2Frame, ByteBufHolder {
    ByteBuf content();

    Http2GoAwayFrame copy();

    Http2GoAwayFrame duplicate();

    long errorCode();

    int extraStreamIds();

    int lastStreamId();

    Http2GoAwayFrame replace(ByteBuf byteBuf);

    Http2GoAwayFrame retain();

    Http2GoAwayFrame retain(int i);

    Http2GoAwayFrame retainedDuplicate();

    Http2GoAwayFrame setExtraStreamIds(int i);

    Http2GoAwayFrame touch();

    Http2GoAwayFrame touch(Object obj);
}
