package io.netty.buffer;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class CompositeByteBuf$Component {
    int adjustment;
    final ByteBuf buf;
    int endOffset;
    int offset;
    private ByteBuf slice;
    int srcAdjustment;
    final ByteBuf srcBuf;

    public CompositeByteBuf$Component(ByteBuf byteBuf, int i, ByteBuf byteBuf2, int i2, int i3, int i4, ByteBuf byteBuf3) {
        this.srcBuf = byteBuf;
        this.srcAdjustment = i - i3;
        this.buf = byteBuf2;
        this.adjustment = i2 - i3;
        this.offset = i3;
        this.endOffset = i3 + i4;
        this.slice = byteBuf3;
    }

    public static /* synthetic */ ByteBuf access$100(CompositeByteBuf$Component compositeByteBuf$Component) {
        return compositeByteBuf$Component.slice;
    }

    public static /* synthetic */ ByteBuf access$102(CompositeByteBuf$Component compositeByteBuf$Component, ByteBuf byteBuf) {
        compositeByteBuf$Component.slice = byteBuf;
        return byteBuf;
    }

    public ByteBuf duplicate() {
        return this.srcBuf.duplicate();
    }

    public void free() {
        this.slice = null;
        this.srcBuf.release();
    }

    public int idx(int i) {
        return i + this.adjustment;
    }

    public ByteBuffer internalNioBuffer(int i, int i2) {
        return this.srcBuf.internalNioBuffer(srcIdx(i), i2);
    }

    public int length() {
        return this.endOffset - this.offset;
    }

    public void reposition(int i) {
        int i2 = i - this.offset;
        this.endOffset += i2;
        this.srcAdjustment -= i2;
        this.adjustment -= i2;
        this.offset = i;
    }

    public ByteBuf slice() {
        ByteBuf byteBuf = this.slice;
        if (byteBuf != null) {
            return byteBuf;
        }
        ByteBuf byteBufSlice = this.srcBuf.slice(srcIdx(this.offset), length());
        this.slice = byteBufSlice;
        return byteBufSlice;
    }

    public int srcIdx(int i) {
        return i + this.srcAdjustment;
    }

    public void transferTo(ByteBuf byteBuf) {
        byteBuf.writeBytes(this.buf, idx(this.offset), length());
        free();
    }
}
