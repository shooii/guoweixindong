package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.DefaultByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2UnknownFrame extends DefaultByteBufHolder implements Http2UnknownFrame {
    private final Http2Flags flags;
    private final byte frameType;
    private Http2FrameStream stream;

    public DefaultHttp2UnknownFrame(byte b, Http2Flags http2Flags, ByteBuf byteBuf) {
        super(byteBuf);
        this.frameType = b;
        this.flags = http2Flags;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public DefaultHttp2UnknownFrame copy() {
        return replace(content().copy());
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public DefaultHttp2UnknownFrame duplicate() {
        return replace(content().duplicate());
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public boolean equals(Object obj) {
        if (!(obj instanceof DefaultHttp2UnknownFrame)) {
            return false;
        }
        DefaultHttp2UnknownFrame defaultHttp2UnknownFrame = (DefaultHttp2UnknownFrame) obj;
        Http2FrameStream http2FrameStreamStream = defaultHttp2UnknownFrame.stream();
        Http2FrameStream http2FrameStream = this.stream;
        return (http2FrameStream == http2FrameStreamStream || (http2FrameStreamStream != null && http2FrameStreamStream.equals(http2FrameStream))) && this.flags.equals(defaultHttp2UnknownFrame.flags()) && this.frameType == defaultHttp2UnknownFrame.frameType() && super.equals(defaultHttp2UnknownFrame);
    }

    @Override // io.netty.handler.codec.http2.Http2UnknownFrame
    public Http2Flags flags() {
        return this.flags;
    }

    @Override // io.netty.handler.codec.http2.Http2UnknownFrame
    public byte frameType() {
        return this.frameType;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public int hashCode() {
        int iHashCode = (((super.hashCode() * 31) + this.frameType) * 31) + this.flags.hashCode();
        Http2FrameStream http2FrameStream = this.stream;
        return http2FrameStream != null ? (iHashCode * 31) + http2FrameStream.hashCode() : iHashCode;
    }

    @Override // io.netty.handler.codec.http2.Http2Frame
    public String name() {
        return "UNKNOWN";
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public DefaultHttp2UnknownFrame replace(ByteBuf byteBuf) {
        return new DefaultHttp2UnknownFrame(this.frameType, this.flags, byteBuf).stream(this.stream);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return retain();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public DefaultHttp2UnknownFrame retainedDuplicate() {
        return replace(content().retainedDuplicate());
    }

    @Override // io.netty.handler.codec.http2.Http2StreamFrame
    public /* bridge */ /* synthetic */ Http2StreamFrame stream(Http2FrameStream http2FrameStream) {
        return stream(http2FrameStream);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public String toString() {
        return StringUtil.simpleClassName(this) + "(frameType=" + ((int) this.frameType) + ", stream=" + this.stream + ", flags=" + this.flags + ", content=" + contentToString() + ')';
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return touch();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http2.Http2UnknownFrame, io.netty.handler.codec.http2.Http2StreamFrame
    public /* bridge */ /* synthetic */ Http2UnknownFrame stream(Http2FrameStream http2FrameStream) {
        return stream(http2FrameStream);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ Http2UnknownFrame retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http2.Http2UnknownFrame, io.netty.handler.codec.http2.Http2StreamFrame
    public Http2FrameStream stream() {
        return this.stream;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ Http2UnknownFrame touch() {
        return touch();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ Http2UnknownFrame retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http2.Http2UnknownFrame, io.netty.handler.codec.http2.Http2StreamFrame
    public DefaultHttp2UnknownFrame stream(Http2FrameStream http2FrameStream) {
        this.stream = http2FrameStream;
        return this;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ Http2UnknownFrame touch(Object obj) {
        return touch(obj);
    }

    public DefaultHttp2UnknownFrame(byte b, Http2Flags http2Flags) {
        this(b, http2Flags, Unpooled.EMPTY_BUFFER);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo4retain() {
        return retain();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo6touch() {
        return touch();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo5retain(int i) {
        return retain(i);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo7touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public DefaultHttp2UnknownFrame retain() {
        super.retain();
        return this;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public DefaultHttp2UnknownFrame touch() {
        super.touch();
        return this;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public DefaultHttp2UnknownFrame retain(int i) {
        super.retain(i);
        return this;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public DefaultHttp2UnknownFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ Http2UnknownFrame copy() {
        return copy();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ Http2UnknownFrame duplicate() {
        return duplicate();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ Http2UnknownFrame retainedDuplicate() {
        return retainedDuplicate();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return copy();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return duplicate();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return retainedDuplicate();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ Http2UnknownFrame replace(ByteBuf byteBuf) {
        return replace(byteBuf);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder replace(ByteBuf byteBuf) {
        return replace(byteBuf);
    }
}
