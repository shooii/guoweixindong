package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface FullHttpMessage extends HttpMessage, LastHttpContent {
    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    FullHttpMessage mo54copy();

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    FullHttpMessage mo55duplicate();

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: replace */
    FullHttpMessage mo56replace(ByteBuf byteBuf);

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    FullHttpMessage mo57retain();

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    FullHttpMessage mo58retain(int i);

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    FullHttpMessage mo61retainedDuplicate();

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    FullHttpMessage mo62touch();

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    FullHttpMessage mo63touch(Object obj);
}
