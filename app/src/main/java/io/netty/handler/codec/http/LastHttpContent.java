package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface LastHttpContent extends HttpContent {
    public static final LastHttpContent EMPTY_LAST_CONTENT = new LastHttpContent$1();

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    LastHttpContent mo54copy();

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    LastHttpContent mo55duplicate();

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: replace */
    LastHttpContent mo56replace(ByteBuf byteBuf);

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    LastHttpContent mo57retain();

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    LastHttpContent mo58retain(int i);

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    LastHttpContent mo61retainedDuplicate();

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    LastHttpContent mo62touch();

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    LastHttpContent mo63touch(Object obj);

    HttpHeaders trailingHeaders();
}
