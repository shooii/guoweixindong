package io.netty.buffer;

import io.netty.util.ReferenceCounted;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface ByteBufHolder extends ReferenceCounted {
    ByteBuf content();

    ByteBufHolder copy();

    ByteBufHolder duplicate();

    ByteBufHolder replace(ByteBuf byteBuf);

    /* JADX INFO: renamed from: retain */
    ByteBufHolder mo105retain();

    /* JADX INFO: renamed from: retain */
    ByteBufHolder mo106retain(int i);

    ByteBufHolder retainedDuplicate();

    /* JADX INFO: renamed from: touch */
    ByteBufHolder mo107touch();

    /* JADX INFO: renamed from: touch */
    ByteBufHolder mo108touch(Object obj);
}
