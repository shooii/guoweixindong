package io.netty.buffer;

import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectPool$Handle;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
abstract class AbstractPooledDerivedByteBuf extends AbstractReferenceCountedByteBuf {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ByteBuf parent;
    private final ObjectPool$Handle<AbstractPooledDerivedByteBuf> recyclerHandle;
    private AbstractByteBuf rootParent;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractPooledDerivedByteBuf(ObjectPool$Handle<? extends AbstractPooledDerivedByteBuf> objectPool$Handle) {
        super(0);
        this.recyclerHandle = objectPool$Handle;
    }

    public final ByteBufAllocator alloc() {
        return unwrap().alloc();
    }

    public byte[] array() {
        return unwrap().array();
    }

    public final void deallocate() {
        ByteBuf byteBuf = this.parent;
        this.recyclerHandle.recycle(this);
        byteBuf.release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public final ByteBuf duplicate0() throws IllegalReferenceCountException {
        ensureAccessible();
        return new AbstractPooledDerivedByteBuf$PooledNonRetainedDuplicateByteBuf(this, unwrap());
    }

    public boolean hasArray() {
        return unwrap().hasArray();
    }

    public boolean hasMemoryAddress() {
        return unwrap().hasMemoryAddress();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <U extends AbstractPooledDerivedByteBuf> U init(AbstractByteBuf abstractByteBuf, ByteBuf byteBuf, int i, int i2, int i3) {
        byteBuf.retain();
        this.parent = byteBuf;
        this.rootParent = abstractByteBuf;
        try {
            maxCapacity(i3);
            setIndex0(i, i2);
            resetRefCnt();
            return this;
        } catch (Throwable th) {
            this.rootParent = null;
            this.parent = null;
            byteBuf.release();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ByteBuffer internalNioBuffer(int i, int i2) {
        return nioBuffer(i, i2);
    }

    public boolean isContiguous() {
        return unwrap().isContiguous();
    }

    public final boolean isDirect() {
        return unwrap().isDirect();
    }

    public boolean isReadOnly() {
        return unwrap().isReadOnly();
    }

    public final int nioBufferCount() {
        return unwrap().nioBufferCount();
    }

    @Deprecated
    public final ByteOrder order() {
        return unwrap().order();
    }

    public final void parent(ByteBuf byteBuf) {
        this.parent = byteBuf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ByteBuf retainedSlice() {
        int i = readerIndex();
        return retainedSlice(i, writerIndex() - i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf slice(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        return new AbstractPooledDerivedByteBuf$PooledNonRetainedSlicedByteBuf(this, unwrap(), i, i2);
    }

    /* JADX INFO: renamed from: unwrap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ByteBuf m13unwrap() {
        return unwrap();
    }

    public final AbstractByteBuf unwrap() {
        return this.rootParent;
    }
}
