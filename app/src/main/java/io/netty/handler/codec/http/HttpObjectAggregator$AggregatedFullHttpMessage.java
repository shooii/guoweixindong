package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.handler.codec.DecoderResult;
import io.netty.util.ReferenceCounted;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class HttpObjectAggregator$AggregatedFullHttpMessage implements FullHttpMessage {
    private final ByteBuf content;
    protected final HttpMessage message;
    private HttpHeaders trailingHeaders;

    public HttpObjectAggregator$AggregatedFullHttpMessage(HttpMessage httpMessage, ByteBuf byteBuf, HttpHeaders httpHeaders) {
        this.message = httpMessage;
        this.content = byteBuf;
        this.trailingHeaders = httpHeaders;
    }

    public ByteBuf content() {
        return this.content;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return mo54copy();
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    public abstract FullHttpMessage mo54copy();

    @Override // io.netty.handler.codec.DecoderResultProvider
    public DecoderResult decoderResult() {
        return this.message.decoderResult();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return mo55duplicate();
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    public abstract FullHttpMessage mo55duplicate();

    @Override // io.netty.handler.codec.http.HttpObject
    public DecoderResult getDecoderResult() {
        return this.message.decoderResult();
    }

    @Override // io.netty.handler.codec.http.HttpMessage
    public HttpVersion getProtocolVersion() {
        return this.message.protocolVersion();
    }

    @Override // io.netty.handler.codec.http.HttpMessage
    public HttpHeaders headers() {
        return this.message.headers();
    }

    @Override // io.netty.handler.codec.http.HttpMessage
    public HttpVersion protocolVersion() {
        return this.message.protocolVersion();
    }

    public int refCnt() {
        return this.content.refCnt();
    }

    public boolean release() {
        return this.content.release();
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public FullHttpMessage mo57retain() {
        this.content.retain();
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return mo61retainedDuplicate();
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public abstract FullHttpMessage mo61retainedDuplicate();

    @Override // io.netty.handler.codec.DecoderResultProvider
    public void setDecoderResult(DecoderResult decoderResult) {
        this.message.setDecoderResult(decoderResult);
    }

    @Override // io.netty.handler.codec.http.HttpMessage, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public FullHttpMessage setProtocolVersion(HttpVersion httpVersion) {
        this.message.setProtocolVersion(httpVersion);
        return this;
    }

    public void setTrailingHeaders(HttpHeaders httpHeaders) {
        this.trailingHeaders = httpHeaders;
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public FullHttpMessage mo63touch(Object obj) {
        this.content.touch(obj);
        return this;
    }

    @Override // io.netty.handler.codec.http.LastHttpContent
    public HttpHeaders trailingHeaders() {
        HttpHeaders httpHeaders = this.trailingHeaders;
        return httpHeaders == null ? EmptyHttpHeaders.INSTANCE : httpHeaders;
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    public /* bridge */ /* synthetic */ HttpContent mo54copy() {
        return mo54copy();
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    public /* bridge */ /* synthetic */ HttpContent mo55duplicate() {
        return mo55duplicate();
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public /* bridge */ /* synthetic */ HttpContent mo61retainedDuplicate() {
        return mo61retainedDuplicate();
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    public /* bridge */ /* synthetic */ LastHttpContent mo54copy() {
        return mo54copy();
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    public /* bridge */ /* synthetic */ LastHttpContent mo55duplicate() {
        return mo55duplicate();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return mo58retain(i);
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public /* bridge */ /* synthetic */ LastHttpContent mo61retainedDuplicate() {
        return mo61retainedDuplicate();
    }

    @Override // io.netty.handler.codec.http.HttpMessage, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public /* bridge */ /* synthetic */ HttpMessage setProtocolVersion(HttpVersion httpVersion) {
        return setProtocolVersion(httpVersion);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return mo63touch(obj);
    }

    public boolean release(int i) {
        return this.content.release(i);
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

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ LastHttpContent mo57retain() {
        return mo57retain();
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ LastHttpContent mo62touch() {
        return mo62touch();
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ LastHttpContent mo58retain(int i) {
        return mo58retain(i);
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ LastHttpContent mo63touch(Object obj) {
        return mo63touch(obj);
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted mo66retain() {
        return mo57retain();
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted mo68touch() {
        return mo62touch();
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted mo67retain(int i) {
        return mo58retain(i);
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted mo69touch(Object obj) {
        return mo63touch(obj);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return mo57retain();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return mo62touch();
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public FullHttpMessage mo58retain(int i) {
        this.content.retain(i);
        return this;
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public FullHttpMessage mo62touch() {
        this.content.touch();
        return this;
    }
}
