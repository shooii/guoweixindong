package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultLastHttpContent extends DefaultHttpContent implements LastHttpContent {
    private final HttpHeaders trailingHeaders;
    private final boolean validateHeaders;

    public DefaultLastHttpContent(ByteBuf byteBuf, HttpHeaders httpHeaders) {
        super(byteBuf);
        this.trailingHeaders = (HttpHeaders) ObjectUtil.checkNotNull(httpHeaders, "trailingHeaders");
        this.validateHeaders = false;
    }

    private void appendHeaders(StringBuilder sb) {
        for (Map$Entry<String, String> map$Entry : trailingHeaders()) {
            sb.append(map$Entry.getKey());
            sb.append(": ");
            sb.append(map$Entry.getValue());
            sb.append(StringUtil.NEWLINE);
        }
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public LastHttpContent copy() {
        return replace(content().copy());
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public LastHttpContent duplicate() {
        return replace(content().duplicate());
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public LastHttpContent replace(ByteBuf byteBuf) {
        DefaultLastHttpContent defaultLastHttpContent = new DefaultLastHttpContent(byteBuf, this.validateHeaders);
        defaultLastHttpContent.trailingHeaders().set(trailingHeaders());
        return defaultLastHttpContent;
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public LastHttpContent retainedDuplicate() {
        return replace(content().retainedDuplicate());
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        String str = StringUtil.NEWLINE;
        sb.append(str);
        appendHeaders(sb);
        sb.setLength(sb.length() - str.length());
        return sb.toString();
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return touch();
    }

    @Override // io.netty.handler.codec.http.LastHttpContent
    public HttpHeaders trailingHeaders() {
        return this.trailingHeaders;
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ HttpContent mo57retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ HttpContent mo62touch() {
        return touch();
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ HttpContent mo58retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ HttpContent mo63touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo59retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo64touch() {
        return touch();
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo60retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo65touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public LastHttpContent retain(int i) {
        super.mo58retain(i);
        return this;
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public LastHttpContent touch() {
        super.mo62touch();
        return this;
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public LastHttpContent retain() {
        super.mo57retain();
        return this;
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public LastHttpContent touch(Object obj) {
        super.mo63touch(obj);
        return this;
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: copy */
    public /* bridge */ /* synthetic */ HttpContent mo54copy() {
        return copy();
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: duplicate */
    public /* bridge */ /* synthetic */ HttpContent mo55duplicate() {
        return duplicate();
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: retainedDuplicate */
    public /* bridge */ /* synthetic */ HttpContent mo61retainedDuplicate() {
        return retainedDuplicate();
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return copy();
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return duplicate();
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return retainedDuplicate();
    }

    public DefaultLastHttpContent(ByteBuf byteBuf) {
        this(byteBuf, true);
    }

    public DefaultLastHttpContent(ByteBuf byteBuf, boolean z) {
        super(byteBuf);
        this.trailingHeaders = new DefaultLastHttpContent$TrailingHttpHeaders(z);
        this.validateHeaders = z;
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent, io.netty.handler.codec.http.HttpContent
    /* JADX INFO: renamed from: replace */
    public /* bridge */ /* synthetic */ HttpContent mo56replace(ByteBuf byteBuf) {
        return replace(byteBuf);
    }

    @Override // io.netty.handler.codec.http.DefaultHttpContent
    public /* bridge */ /* synthetic */ ByteBufHolder replace(ByteBuf byteBuf) {
        return replace(byteBuf);
    }

    public DefaultLastHttpContent() {
        this(Unpooled.buffer(0));
    }
}
