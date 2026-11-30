package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.DecoderResult;
import io.netty.util.ReferenceCounted;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LastHttpContent$1 implements LastHttpContent {
    public ByteBuf content() {
        return Unpooled.EMPTY_BUFFER;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return mo54copy();
    }

    @Override // io.netty.handler.codec.DecoderResultProvider
    public DecoderResult decoderResult() {
        return DecoderResult.SUCCESS;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return mo55duplicate();
    }

    @Override // io.netty.handler.codec.http.HttpObject
    @Deprecated
    public DecoderResult getDecoderResult() {
        return decoderResult();
    }

    public int refCnt() {
        return 1;
    }

    public boolean release() {
        return false;
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: replace */
    public LastHttpContent mo56replace(ByteBuf byteBuf) {
        return new DefaultLastHttpContent(byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return mo57retain();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return mo61retainedDuplicate();
    }

    @Override // io.netty.handler.codec.DecoderResultProvider
    public void setDecoderResult(DecoderResult decoderResult) {
        throw new UnsupportedOperationException("read only");
    }

    public String toString() {
        return "EmptyLastHttpContent";
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return mo62touch();
    }

    @Override // io.netty.handler.codec.http.LastHttpContent
    public HttpHeaders trailingHeaders() {
        return EmptyHttpHeaders.INSTANCE;
    }

    public boolean release(int i) {
        return false;
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    public /* bridge */ /* synthetic */ HttpContent mo54copy() {
        return mo54copy();
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    public LastHttpContent mo55duplicate() {
        return this;
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public LastHttpContent mo58retain(int i) {
        return this;
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public LastHttpContent mo61retainedDuplicate() {
        return this;
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public LastHttpContent mo63touch(Object obj) {
        return this;
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    public LastHttpContent mo54copy() {
        return LastHttpContent.EMPTY_LAST_CONTENT;
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    public /* bridge */ /* synthetic */ HttpContent mo55duplicate() {
        return mo55duplicate();
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: replace */
    public /* bridge */ /* synthetic */ HttpContent mo56replace(ByteBuf byteBuf) {
        return mo56replace(byteBuf);
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public LastHttpContent mo57retain() {
        return this;
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public /* bridge */ /* synthetic */ HttpContent mo61retainedDuplicate() {
        return mo61retainedDuplicate();
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public LastHttpContent mo62touch() {
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder replace(ByteBuf byteBuf) {
        return mo56replace(byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return mo58retain(i);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return mo63touch(obj);
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ HttpContent mo57retain() {
        return mo57retain();
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ HttpContent mo62touch() {
        return mo62touch();
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ HttpContent mo58retain(int i) {
        return mo58retain(i);
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ HttpContent mo63touch(Object obj) {
        return mo63touch(obj);
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m70retain() {
        return mo57retain();
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m72touch() {
        return mo62touch();
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m71retain(int i) {
        return mo58retain(i);
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m73touch(Object obj) {
        return mo63touch(obj);
    }
}
