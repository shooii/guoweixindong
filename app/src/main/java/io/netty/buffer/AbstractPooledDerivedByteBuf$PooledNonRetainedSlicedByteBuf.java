package io.netty.buffer;

import io.netty.util.IllegalReferenceCountException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf extends UnpooledSlicedByteBuf {
    private final ByteBuf referenceCountDelegate;

    public AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf(ByteBuf byteBuf, AbstractByteBuf abstractByteBuf, int i, int i2) {
        super(abstractByteBuf, i, i2);
        this.referenceCountDelegate = byteBuf;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf duplicate() throws IllegalReferenceCountException {
        ensureAccessible();
        return new AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf(this.referenceCountDelegate, unwrap()).setIndex(idx(readerIndex()), idx(writerIndex()));
    }

    @Override // io.netty.buffer.AbstractDerivedByteBuf
    public boolean isAccessible0() {
        return this.referenceCountDelegate.isAccessible();
    }

    @Override // io.netty.buffer.AbstractDerivedByteBuf
    public int refCnt0() {
        return this.referenceCountDelegate.refCnt();
    }

    @Override // io.netty.buffer.AbstractDerivedByteBuf
    public boolean release0() {
        return this.referenceCountDelegate.release();
    }

    @Override // io.netty.buffer.AbstractDerivedByteBuf
    public ByteBuf retain0() {
        this.referenceCountDelegate.retain();
        return this;
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf retainedDuplicate() {
        return PooledDuplicatedByteBuf.newInstance(unwrap(), this, idx(readerIndex()), idx(writerIndex()));
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice(int i, int i2) {
        return PooledSlicedByteBuf.newInstance(unwrap(), this, idx(i), i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.AbstractUnpooledSlicedByteBuf, io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf slice(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, i2);
        return new AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf(this.referenceCountDelegate, unwrap(), idx(i), i2);
    }

    @Override // io.netty.buffer.AbstractDerivedByteBuf
    public ByteBuf touch0() {
        this.referenceCountDelegate.touch();
        return this;
    }

    @Override // io.netty.buffer.AbstractDerivedByteBuf
    public ByteBuf retain0(int i) {
        this.referenceCountDelegate.retain(i);
        return this;
    }

    @Override // io.netty.buffer.AbstractDerivedByteBuf
    public ByteBuf touch0(Object obj) {
        this.referenceCountDelegate.touch(obj);
        return this;
    }

    @Override // io.netty.buffer.AbstractDerivedByteBuf
    public boolean release0(int i) {
        return this.referenceCountDelegate.release(i);
    }

    @Override // io.netty.buffer.AbstractByteBuf, io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice() {
        return retainedSlice(0, capacity());
    }
}
