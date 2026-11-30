package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultSpdyDataFrame extends DefaultSpdyStreamFrame implements SpdyDataFrame {
    private final ByteBuf data;

    public DefaultSpdyDataFrame(int i, ByteBuf byteBuf) {
        super(i);
        this.data = validate((ByteBuf) ObjectUtil.checkNotNull(byteBuf, "data"));
    }

    private static ByteBuf validate(ByteBuf byteBuf) {
        if (byteBuf.readableBytes() <= 16777215) {
            return byteBuf;
        }
        xm5.a("data payload cannot exceed 16777215 bytes");
        return null;
    }

    @Override // io.netty.handler.codec.spdy.SpdyDataFrame
    public ByteBuf content() {
        return ByteBufUtil.ensureAccessible(this.data);
    }

    @Override // io.netty.handler.codec.spdy.SpdyDataFrame
    /* JADX INFO: renamed from: copy, reason: collision with other method in class */
    public SpdyDataFrame mo87copy() {
        return mo89replace(content().copy());
    }

    @Override // io.netty.handler.codec.spdy.SpdyDataFrame
    /* JADX INFO: renamed from: duplicate, reason: collision with other method in class */
    public SpdyDataFrame mo88duplicate() {
        return mo89replace(content().duplicate());
    }

    public int refCnt() {
        return this.data.refCnt();
    }

    public boolean release() {
        return this.data.release();
    }

    @Override // io.netty.handler.codec.spdy.SpdyDataFrame
    /* JADX INFO: renamed from: replace, reason: collision with other method in class */
    public SpdyDataFrame mo89replace(ByteBuf byteBuf) {
        DefaultSpdyDataFrame defaultSpdyDataFrame = new DefaultSpdyDataFrame(streamId(), byteBuf);
        defaultSpdyDataFrame.setLast(isLast());
        return defaultSpdyDataFrame;
    }

    @Override // io.netty.handler.codec.spdy.SpdyDataFrame
    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public SpdyDataFrame mo90retain() {
        this.data.retain();
        return this;
    }

    @Override // io.netty.handler.codec.spdy.SpdyDataFrame
    /* JADX INFO: renamed from: retainedDuplicate, reason: collision with other method in class */
    public SpdyDataFrame mo94retainedDuplicate() {
        return mo89replace(content().retainedDuplicate());
    }

    @Override // io.netty.handler.codec.spdy.DefaultSpdyStreamFrame, io.netty.handler.codec.spdy.SpdyStreamFrame, io.netty.handler.codec.spdy.SpdyDataFrame
    public /* bridge */ /* synthetic */ SpdyStreamFrame setLast(boolean z) {
        return setLast(z);
    }

    @Override // io.netty.handler.codec.spdy.DefaultSpdyStreamFrame, io.netty.handler.codec.spdy.SpdyStreamFrame, io.netty.handler.codec.spdy.SpdyDataFrame
    public /* bridge */ /* synthetic */ SpdyStreamFrame setStreamId(int i) {
        return setStreamId(i);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringUtil.simpleClassName(this));
        sb.append("(last: ");
        sb.append(isLast());
        sb.append(')');
        String str = StringUtil.NEWLINE;
        sb.append(str);
        sb.append("--> Stream-ID = ");
        sb.append(streamId());
        sb.append(str);
        sb.append("--> Size = ");
        if (refCnt() == 0) {
            sb.append("(freed)");
        } else {
            sb.append(content().readableBytes());
        }
        return sb.toString();
    }

    @Override // io.netty.handler.codec.spdy.SpdyDataFrame
    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public SpdyDataFrame mo95touch() {
        this.data.touch();
        return this;
    }

    @Override // io.netty.handler.codec.spdy.DefaultSpdyStreamFrame, io.netty.handler.codec.spdy.SpdyStreamFrame, io.netty.handler.codec.spdy.SpdyDataFrame
    public SpdyDataFrame setLast(boolean z) {
        super.setLast(z);
        return this;
    }

    @Override // io.netty.handler.codec.spdy.DefaultSpdyStreamFrame, io.netty.handler.codec.spdy.SpdyStreamFrame, io.netty.handler.codec.spdy.SpdyDataFrame
    public SpdyDataFrame setStreamId(int i) {
        super.setStreamId(i);
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return mo91retain(i);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return mo96touch(obj);
    }

    public boolean release(int i) {
        return this.data.release(i);
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m92retain() {
        return mo90retain();
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m97touch() {
        return mo95touch();
    }

    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m93retain(int i) {
        return mo91retain(i);
    }

    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ReferenceCounted m98touch(Object obj) {
        return mo96touch(obj);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return mo90retain();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return mo95touch();
    }

    @Override // io.netty.handler.codec.spdy.SpdyDataFrame
    /* JADX INFO: renamed from: retain, reason: collision with other method in class */
    public SpdyDataFrame mo91retain(int i) {
        this.data.retain(i);
        return this;
    }

    @Override // io.netty.handler.codec.spdy.SpdyDataFrame
    /* JADX INFO: renamed from: touch, reason: collision with other method in class */
    public SpdyDataFrame mo96touch(Object obj) {
        this.data.touch(obj);
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return mo87copy();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return mo88duplicate();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return mo94retainedDuplicate();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder replace(ByteBuf byteBuf) {
        return mo89replace(byteBuf);
    }

    public DefaultSpdyDataFrame(int i) {
        this(i, Unpooled.buffer(0));
    }
}
