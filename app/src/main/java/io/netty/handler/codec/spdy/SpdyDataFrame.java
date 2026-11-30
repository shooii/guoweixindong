package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface SpdyDataFrame extends ByteBufHolder, SpdyStreamFrame {
    ByteBuf content();

    /* JADX INFO: renamed from: copy */
    SpdyDataFrame mo87copy();

    /* JADX INFO: renamed from: duplicate */
    SpdyDataFrame mo88duplicate();

    /* JADX INFO: renamed from: replace */
    SpdyDataFrame mo89replace(ByteBuf byteBuf);

    /* JADX INFO: renamed from: retain */
    SpdyDataFrame mo90retain();

    /* JADX INFO: renamed from: retain */
    SpdyDataFrame mo91retain(int i);

    /* JADX INFO: renamed from: retainedDuplicate */
    SpdyDataFrame mo94retainedDuplicate();

    SpdyDataFrame setLast(boolean z);

    SpdyDataFrame setStreamId(int i);

    /* JADX INFO: renamed from: touch */
    SpdyDataFrame mo95touch();

    /* JADX INFO: renamed from: touch */
    SpdyDataFrame mo96touch(Object obj);
}
