package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
class PemValue extends AbstractReferenceCounted implements PemEncoded {
    private final ByteBuf content;
    private final boolean sensitive;

    public PemValue(ByteBuf byteBuf, boolean z) {
        this.content = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "content");
        this.sensitive = z;
    }

    public ByteBuf content() {
        int iRefCnt = refCnt();
        if (iRefCnt > 0) {
            return this.content;
        }
        throw new IllegalReferenceCountException(iRefCnt);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public PemValue copy() {
        return replace(this.content.copy());
    }

    @Override // io.netty.util.AbstractReferenceCounted
    public void deallocate() {
        if (this.sensitive) {
            SslUtils.zeroout(this.content);
        }
        this.content.release();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public PemValue duplicate() {
        return replace(this.content.duplicate());
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public boolean isSensitive() {
        return this.sensitive;
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public PemValue replace(ByteBuf byteBuf) {
        return new PemValue(byteBuf, this.sensitive);
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public PemValue retain() {
        return (PemValue) super.retain();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public PemValue retainedDuplicate() {
        return replace(this.content.retainedDuplicate());
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public PemValue touch() {
        return (PemValue) super.touch();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return retain(i);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public /* bridge */ /* synthetic */ PemEncoded replace(ByteBuf byteBuf) {
        return replace(byteBuf);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ PemEncoded mo99retain() {
        return retain();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ PemEncoded mo101touch() {
        return touch();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder replace(ByteBuf byteBuf) {
        return replace(byteBuf);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ PemEncoded mo100retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ PemEncoded mo102touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted retain() {
        return retain();
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted touch() {
        return touch();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public /* bridge */ /* synthetic */ PemEncoded copy() {
        return copy();
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public /* bridge */ /* synthetic */ PemEncoded duplicate() {
        return duplicate();
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.ssl.PemEncoded
    public /* bridge */ /* synthetic */ PemEncoded retainedDuplicate() {
        return retainedDuplicate();
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted touch(Object obj) {
        return touch(obj);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return copy();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return duplicate();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return retain();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return retainedDuplicate();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return touch();
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public PemValue retain(int i) {
        return (PemValue) super.retain(i);
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public PemValue touch(Object obj) {
        this.content.touch(obj);
        return this;
    }
}
