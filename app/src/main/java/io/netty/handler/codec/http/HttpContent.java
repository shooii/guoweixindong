package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface HttpContent extends HttpObject, ByteBufHolder {
    /* JADX INFO: renamed from: copy */
    HttpContent mo54copy();

    /* JADX INFO: renamed from: duplicate */
    HttpContent mo55duplicate();

    /* JADX INFO: renamed from: replace */
    HttpContent mo56replace(ByteBuf byteBuf);

    /* JADX INFO: renamed from: retain */
    HttpContent mo57retain();

    /* JADX INFO: renamed from: retain */
    HttpContent mo58retain(int i);

    /* JADX INFO: renamed from: retainedDuplicate */
    HttpContent mo61retainedDuplicate();

    /* JADX INFO: renamed from: touch */
    HttpContent mo62touch();

    /* JADX INFO: renamed from: touch */
    HttpContent mo63touch(Object obj);
}
