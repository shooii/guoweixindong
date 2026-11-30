package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.EmptyHttpHeaders;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.ReferenceCounted;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpPostRequestEncoder$WrappedFullHttpRequest extends HttpPostRequestEncoder$WrappedHttpRequest implements FullHttpRequest {
    private final HttpContent content;

    private HttpPostRequestEncoder$WrappedFullHttpRequest(HttpRequest httpRequest, HttpContent httpContent) {
        super(httpRequest);
        this.content = httpContent;
    }

    public ByteBuf content() {
        return this.content.content();
    }

    @Override // io.netty.handler.codec.http.FullHttpRequest, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    public FullHttpRequest mo54copy() {
        return mo56replace(content().copy());
    }

    @Override // io.netty.handler.codec.http.FullHttpRequest, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    public FullHttpRequest mo55duplicate() {
        return mo56replace(content().duplicate());
    }

    public int refCnt() {
        return this.content.refCnt();
    }

    public boolean release() {
        return this.content.release();
    }

    @Override // io.netty.handler.codec.http.FullHttpRequest, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: replace */
    public FullHttpRequest mo56replace(ByteBuf byteBuf) {
        DefaultFullHttpRequest defaultFullHttpRequest = new DefaultFullHttpRequest(protocolVersion(), method(), uri(), byteBuf);
        defaultFullHttpRequest.headers().set(headers());
        defaultFullHttpRequest.trailingHeaders().set(trailingHeaders());
        return defaultFullHttpRequest;
    }

    @Override // io.netty.handler.codec.http.FullHttpRequest, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public FullHttpRequest mo58retain(int i) {
        this.content.mo58retain(i);
        return this;
    }

    @Override // io.netty.handler.codec.http.FullHttpRequest, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public FullHttpRequest mo61retainedDuplicate() {
        return mo56replace(content().retainedDuplicate());
    }

    @Override // io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$WrappedHttpRequest, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public /* bridge */ /* synthetic */ HttpRequest setMethod(HttpMethod httpMethod) {
        return setMethod(httpMethod);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$WrappedHttpRequest, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public /* bridge */ /* synthetic */ HttpMessage setProtocolVersion(HttpVersion httpVersion) {
        return setProtocolVersion(httpVersion);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$WrappedHttpRequest, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public /* bridge */ /* synthetic */ HttpRequest setUri(String str) {
        return setUri(str);
    }

    @Override // io.netty.handler.codec.http.FullHttpRequest, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public FullHttpRequest mo62touch() {
        this.content.mo62touch();
        return this;
    }

    @Override // io.netty.handler.codec.http.LastHttpContent
    public HttpHeaders trailingHeaders() {
        HttpContent httpContent = this.content;
        return httpContent instanceof LastHttpContent ? ((LastHttpContent) httpContent).trailingHeaders() : EmptyHttpHeaders.INSTANCE;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$WrappedHttpRequest, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public FullHttpRequest setMethod(HttpMethod httpMethod) {
        super.setMethod(httpMethod);
        return this;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$WrappedHttpRequest, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public /* bridge */ /* synthetic */ HttpRequest setProtocolVersion(HttpVersion httpVersion) {
        return setProtocolVersion(httpVersion);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$WrappedHttpRequest, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public FullHttpRequest setUri(String str) {
        super.setUri(str);
        return this;
    }

    public /* synthetic */ HttpPostRequestEncoder$WrappedFullHttpRequest(HttpRequest httpRequest, HttpContent httpContent, HttpPostRequestEncoder$1 httpPostRequestEncoder$1) {
        this(httpRequest, httpContent);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return mo58retain(i);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpPostRequestEncoder$WrappedHttpRequest, io.netty.handler.codec.http.HttpRequest, io.netty.handler.codec.http.FullHttpRequest
    public FullHttpRequest setProtocolVersion(HttpVersion httpVersion) {
        super.setProtocolVersion(httpVersion);
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return mo63touch(obj);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean release(int i) {
        return this.content.release(i);
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ FullHttpMessage mo57retain() {
        return mo57retain();
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ FullHttpMessage mo62touch() {
        return mo62touch();
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ FullHttpMessage mo58retain(int i) {
        return mo58retain(i);
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ FullHttpMessage mo63touch(Object obj) {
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

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    public /* bridge */ /* synthetic */ FullHttpMessage mo54copy() {
        return mo54copy();
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    public /* bridge */ /* synthetic */ FullHttpMessage mo55duplicate() {
        return mo55duplicate();
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m78retain() {
        return mo57retain();
    }

    @Override // io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public /* bridge */ /* synthetic */ FullHttpMessage mo61retainedDuplicate() {
        return mo61retainedDuplicate();
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m80touch() {
        return mo62touch();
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

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m79retain(int i) {
        return mo58retain(i);
    }

    @Override // io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public /* bridge */ /* synthetic */ HttpContent mo61retainedDuplicate() {
        return mo61retainedDuplicate();
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m81touch(Object obj) {
        return mo63touch(obj);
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

    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return mo57retain();
    }

    @Override // io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public /* bridge */ /* synthetic */ LastHttpContent mo61retainedDuplicate() {
        return mo61retainedDuplicate();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return mo62touch();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return mo54copy();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return mo55duplicate();
    }

    @Override // io.netty.handler.codec.http.FullHttpRequest, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public FullHttpRequest mo57retain() {
        this.content.mo57retain();
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return mo61retainedDuplicate();
    }

    @Override // io.netty.handler.codec.http.FullHttpRequest, io.netty.handler.codec.http.FullHttpMessage, io.netty.handler.codec.http.LastHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public FullHttpRequest mo63touch(Object obj) {
        this.content.mo63touch(obj);
        return this;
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
