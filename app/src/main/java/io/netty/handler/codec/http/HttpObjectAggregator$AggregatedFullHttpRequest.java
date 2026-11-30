package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.util.ReferenceCounted;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpObjectAggregator$AggregatedFullHttpRequest extends HttpObjectAggregator$AggregatedFullHttpMessage implements FullHttpRequest {
    public HttpObjectAggregator$AggregatedFullHttpRequest(HttpRequest httpRequest, ByteBuf byteBuf, HttpHeaders httpHeaders) {
        super(httpRequest, byteBuf, httpHeaders);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public FullHttpRequest copy() {
        return mo56replace(content().copy());
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public FullHttpRequest duplicate() {
        return mo56replace(content().duplicate());
    }

    @Override // io.netty.handler.codec.http.HttpRequest
    public HttpMethod getMethod() {
        return ((HttpRequest) this.message).method();
    }

    @Override // io.netty.handler.codec.http.HttpRequest
    public String getUri() {
        return ((HttpRequest) this.message).uri();
    }

    @Override // io.netty.handler.codec.http.HttpRequest
    public HttpMethod method() {
        return getMethod();
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: replace */
    public FullHttpRequest mo56replace(ByteBuf byteBuf) {
        DefaultFullHttpRequest defaultFullHttpRequest = new DefaultFullHttpRequest(protocolVersion(), method(), uri(), byteBuf, headers().copy(), trailingHeaders().copy());
        defaultFullHttpRequest.setDecoderResult(decoderResult());
        return defaultFullHttpRequest;
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public FullHttpRequest retainedDuplicate() {
        return mo56replace(content().retainedDuplicate());
    }

    @Override // io.netty.handler.codec.http.FullHttpRequest
    public FullHttpRequest setMethod(HttpMethod httpMethod) {
        ((HttpRequest) this.message).setMethod(httpMethod);
        return this;
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.HttpMessage, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public /* bridge */ /* synthetic */ FullHttpMessage setProtocolVersion(HttpVersion httpVersion) {
        return setProtocolVersion(httpVersion);
    }

    @Override // io.netty.handler.codec.http.FullHttpRequest
    public FullHttpRequest setUri(String str) {
        ((HttpRequest) this.message).setUri(str);
        return this;
    }

    public String toString() {
        return HttpMessageUtil.appendFullRequest(new StringBuilder(256), this).toString();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return touch();
    }

    @Override // io.netty.handler.codec.http.HttpRequest
    public String uri() {
        return getUri();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.HttpMessage, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public /* bridge */ /* synthetic */ HttpMessage setProtocolVersion(HttpVersion httpVersion) {
        return setProtocolVersion(httpVersion);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ FullHttpMessage mo57retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.HttpMessage, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public /* bridge */ /* synthetic */ HttpRequest setProtocolVersion(HttpVersion httpVersion) {
        return setProtocolVersion(httpVersion);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ FullHttpMessage mo62touch() {
        return touch();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ FullHttpMessage mo58retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.HttpMessage, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public FullHttpRequest setProtocolVersion(HttpVersion httpVersion) {
        super.setProtocolVersion(httpVersion);
        return this;
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ FullHttpMessage mo63touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ HttpContent mo57retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public /* bridge */ /* synthetic */ HttpRequest setMethod(HttpMethod httpMethod) {
        return setMethod(httpMethod);
    }

    @Override // io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public /* bridge */ /* synthetic */ HttpRequest setUri(String str) {
        return setUri(str);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ HttpContent mo62touch() {
        return touch();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ HttpContent mo58retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ HttpContent mo63touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ LastHttpContent mo57retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ LastHttpContent mo62touch() {
        return touch();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ LastHttpContent mo58retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ LastHttpContent mo63touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo66retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo68touch() {
        return touch();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    public /* bridge */ /* synthetic */ FullHttpMessage mo54copy() {
        return copy();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    public /* bridge */ /* synthetic */ FullHttpMessage mo55duplicate() {
        return duplicate();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo67retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public /* bridge */ /* synthetic */ FullHttpMessage mo61retainedDuplicate() {
        return retainedDuplicate();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo69touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    public /* bridge */ /* synthetic */ HttpContent mo54copy() {
        return copy();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    public /* bridge */ /* synthetic */ HttpContent mo55duplicate() {
        return duplicate();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public FullHttpRequest retain(int i) {
        super.mo58retain(i);
        return this;
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public /* bridge */ /* synthetic */ HttpContent mo61retainedDuplicate() {
        return retainedDuplicate();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public FullHttpRequest touch() {
        super.mo62touch();
        return this;
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    public /* bridge */ /* synthetic */ LastHttpContent mo54copy() {
        return copy();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    public /* bridge */ /* synthetic */ LastHttpContent mo55duplicate() {
        return duplicate();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public FullHttpRequest retain() {
        super.mo57retain();
        return this;
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public /* bridge */ /* synthetic */ LastHttpContent mo61retainedDuplicate() {
        return retainedDuplicate();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public FullHttpRequest touch(Object obj) {
        super.mo63touch(obj);
        return this;
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return copy();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return duplicate();
    }

    @Override // io.netty.handler.codec.http.HttpObjectAggregator$AggregatedFullHttpMessage
    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return retainedDuplicate();
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: replace */
    public /* bridge */ /* synthetic */ FullHttpMessage mo56replace(ByteBuf byteBuf) {
        return mo56replace(byteBuf);
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: replace */
    public /* bridge */ /* synthetic */ HttpContent mo56replace(ByteBuf byteBuf) {
        return mo56replace(byteBuf);
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: replace */
    public /* bridge */ /* synthetic */ LastHttpContent mo56replace(ByteBuf byteBuf) {
        return mo56replace(byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder replace(ByteBuf byteBuf) {
        return mo56replace(byteBuf);
    }
}
