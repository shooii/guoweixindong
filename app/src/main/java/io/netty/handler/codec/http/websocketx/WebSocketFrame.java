package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.DefaultByteBufHolder;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class WebSocketFrame extends DefaultByteBufHolder {
    private final boolean finalFragment;
    private final int rsv;

    public WebSocketFrame(boolean z, int i, ByteBuf byteBuf) {
        super(byteBuf);
        this.finalFragment = z;
        this.rsv = i;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public WebSocketFrame copy() {
        return (WebSocketFrame) super.copy();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public WebSocketFrame duplicate() {
        return (WebSocketFrame) super.duplicate();
    }

    public boolean isFinalFragment() {
        return this.finalFragment;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder replace(ByteBuf byteBuf) {
        return replace(byteBuf);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public abstract WebSocketFrame replace(ByteBuf byteBuf);

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return retain();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public WebSocketFrame retainedDuplicate() {
        return (WebSocketFrame) super.retainedDuplicate();
    }

    public int rsv() {
        return this.rsv;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public String toString() {
        return StringUtil.simpleClassName(this) + "(data: " + contentToString() + ')';
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return touch();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return retain(i);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return touch(obj);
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
    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return copy();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return duplicate();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo5retain(int i) {
        return retain(i);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return retainedDuplicate();
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo7touch(Object obj) {
        return touch(obj);
    }

    public WebSocketFrame(ByteBuf byteBuf) {
        this(true, 0, byteBuf);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public WebSocketFrame retain() {
        super.retain();
        return this;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public WebSocketFrame touch() {
        super.touch();
        return this;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public WebSocketFrame retain(int i) {
        super.retain(i);
        return this;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public WebSocketFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
