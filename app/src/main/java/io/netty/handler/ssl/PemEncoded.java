package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
interface PemEncoded extends ByteBufHolder {
    PemEncoded copy();

    PemEncoded duplicate();

    boolean isSensitive();

    PemEncoded replace(ByteBuf byteBuf);

    /* JADX INFO: renamed from: retain */
    PemEncoded mo99retain();

    /* JADX INFO: renamed from: retain */
    PemEncoded mo100retain(int i);

    PemEncoded retainedDuplicate();

    /* JADX INFO: renamed from: touch */
    PemEncoded mo101touch();

    /* JADX INFO: renamed from: touch */
    PemEncoded mo102touch(Object obj);
}
