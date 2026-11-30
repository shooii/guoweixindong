package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectPool$Handle;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class PooledSlicedByteBuf extends AbstractPooledDerivedByteBuf {
    private static final ObjectPool<PooledSlicedByteBuf> RECYCLER = ObjectPool.newPool(new PooledSlicedByteBuf$1());
    int adjustment;

    public /* synthetic */ PooledSlicedByteBuf(ObjectPool$Handle objectPool$Handle, PooledSlicedByteBuf$1 pooledSlicedByteBuf$1) {
        this(objectPool$Handle);
    }

    private int idx(int i) {
        return i + this.adjustment;
    }

    public static PooledSlicedByteBuf newInstance(AbstractByteBuf abstractByteBuf, ByteBuf byteBuf, int i, int i2) {
        AbstractUnpooledSlicedByteBuf.checkSliceOutOfBounds(i, i2, abstractByteBuf);
        return newInstance0(abstractByteBuf, byteBuf, i, i2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [io.netty.buffer.AbstractByteBuf, io.netty.buffer.AbstractPooledDerivedByteBuf, io.netty.buffer.PooledSlicedByteBuf] */
    private static PooledSlicedByteBuf newInstance0(AbstractByteBuf abstractByteBuf, ByteBuf byteBuf, int i, int i2) {
        ?? r1 = (PooledSlicedByteBuf) RECYCLER.get();
        r1.init(abstractByteBuf, byteBuf, 0, i2, i2);
        r1.discardMarks();
        r1.adjustment = i;
        return r1;
    }

    public byte _getByte(int i) {
        return unwrap()._getByte(idx(i));
    }

    public int _getInt(int i) {
        return unwrap()._getInt(idx(i));
    }

    public int _getIntLE(int i) {
        return unwrap()._getIntLE(idx(i));
    }

    public long _getLong(int i) {
        return unwrap()._getLong(idx(i));
    }

    public long _getLongLE(int i) {
        return unwrap()._getLongLE(idx(i));
    }

    public short _getShort(int i) {
        return unwrap()._getShort(idx(i));
    }

    public short _getShortLE(int i) {
        return unwrap()._getShortLE(idx(i));
    }

    public int _getUnsignedMedium(int i) {
        return unwrap()._getUnsignedMedium(idx(i));
    }

    public int _getUnsignedMediumLE(int i) {
        return unwrap()._getUnsignedMediumLE(idx(i));
    }

    public void _setByte(int i, int i2) {
        unwrap()._setByte(idx(i), i2);
    }

    public void _setInt(int i, int i2) {
        unwrap()._setInt(idx(i), i2);
    }

    public void _setIntLE(int i, int i2) {
        unwrap()._setIntLE(idx(i), i2);
    }

    public void _setLong(int i, long j) {
        unwrap()._setLong(idx(i), j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    public void _setLongLE(int i, long j) throws IllegalReferenceCountException {
        unwrap().setLongLE(idx(i), j);
    }

    public void _setMedium(int i, int i2) {
        unwrap()._setMedium(idx(i), i2);
    }

    public void _setMediumLE(int i, int i2) {
        unwrap()._setMediumLE(idx(i), i2);
    }

    public void _setShort(int i, int i2) {
        unwrap()._setShort(idx(i), i2);
    }

    public void _setShortLE(int i, int i2) {
        unwrap()._setShortLE(idx(i), i2);
    }

    public int arrayOffset() {
        return idx(unwrap().arrayOffset());
    }

    public ByteBuf capacity(int i) {
        throw new UnsupportedOperationException("sliced buffer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf copy(int i, int i2) {
        checkIndex0(i, i2);
        return unwrap().copy(idx(i), i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf duplicate() {
        return duplicate0().setIndex(idx(readerIndex()), idx(writerIndex()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int forEachByte(int i, int i2, ByteProcessor byteProcessor) throws IllegalReferenceCountException {
        checkIndex0(i, i2);
        int iForEachByte = unwrap().forEachByte(idx(i), i2, byteProcessor);
        int i3 = this.adjustment;
        if (iForEachByte < i3) {
            return -1;
        }
        return iForEachByte - i3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int forEachByteDesc(int i, int i2, ByteProcessor byteProcessor) throws IllegalReferenceCountException {
        checkIndex0(i, i2);
        int iForEachByteDesc = unwrap().forEachByteDesc(idx(i), i2, byteProcessor);
        int i3 = this.adjustment;
        if (iForEachByteDesc < i3) {
            return -1;
        }
        return iForEachByteDesc - i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public byte getByte(int i) {
        checkIndex0(i, 1);
        return unwrap().getByte(idx(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, ByteBuffer byteBuffer) {
        checkIndex0(i, byteBuffer.remaining());
        unwrap().getBytes(idx(i), byteBuffer);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getInt(int i) {
        checkIndex0(i, 4);
        return unwrap().getInt(idx(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getIntLE(int i) {
        checkIndex0(i, 4);
        return unwrap().getIntLE(idx(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long getLong(int i) {
        checkIndex0(i, 8);
        return unwrap().getLong(idx(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public long getLongLE(int i) {
        checkIndex0(i, 8);
        return unwrap().getLongLE(idx(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public short getShort(int i) {
        checkIndex0(i, 2);
        return unwrap().getShort(idx(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public short getShortLE(int i) {
        checkIndex0(i, 2);
        return unwrap().getShortLE(idx(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getUnsignedMedium(int i) {
        checkIndex0(i, 3);
        return unwrap().getUnsignedMedium(idx(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getUnsignedMediumLE(int i) {
        checkIndex0(i, 3);
        return unwrap().getUnsignedMediumLE(idx(i));
    }

    public long memoryAddress() {
        return unwrap().memoryAddress() + ((long) this.adjustment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuffer nioBuffer(int i, int i2) {
        checkIndex0(i, i2);
        return unwrap().nioBuffer(idx(i), i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuffer[] nioBuffers(int i, int i2) {
        checkIndex0(i, i2);
        return unwrap().nioBuffers(idx(i), i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf retainedDuplicate() {
        return PooledDuplicatedByteBuf.newInstance(unwrap(), this, idx(readerIndex()), idx(writerIndex()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf retainedSlice(int i, int i2) {
        checkIndex0(i, i2);
        return newInstance0(unwrap(), this, idx(i), i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setByte(int i, int i2) throws IllegalReferenceCountException {
        checkIndex0(i, 1);
        unwrap().setByte(idx(i), i2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setBytes(int i, ByteBuffer byteBuffer) {
        checkIndex0(i, byteBuffer.remaining());
        unwrap().setBytes(idx(i), byteBuffer);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setInt(int i, int i2) throws IllegalReferenceCountException {
        checkIndex0(i, 4);
        unwrap().setInt(idx(i), i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setIntLE(int i, int i2) throws IllegalReferenceCountException {
        checkIndex0(i, 4);
        unwrap().setIntLE(idx(i), i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setLong(int i, long j) throws IllegalReferenceCountException {
        checkIndex0(i, 8);
        unwrap().setLong(idx(i), j);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setLongLE(int i, long j) throws IllegalReferenceCountException {
        checkIndex0(i, 8);
        unwrap().setLongLE(idx(i), j);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setMedium(int i, int i2) throws IllegalReferenceCountException {
        checkIndex0(i, 3);
        unwrap().setMedium(idx(i), i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setMediumLE(int i, int i2) throws IllegalReferenceCountException {
        checkIndex0(i, 3);
        unwrap().setMediumLE(idx(i), i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setShort(int i, int i2) throws IllegalReferenceCountException {
        checkIndex0(i, 2);
        unwrap().setShort(idx(i), i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setShortLE(int i, int i2) throws IllegalReferenceCountException {
        checkIndex0(i, 2);
        unwrap().setShortLE(idx(i), i2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.AbstractPooledDerivedByteBuf
    public ByteBuf slice(int i, int i2) {
        checkIndex0(i, i2);
        return super.slice(idx(i), i2);
    }

    private PooledSlicedByteBuf(ObjectPool$Handle<PooledSlicedByteBuf> objectPool$Handle) {
        super(objectPool$Handle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int capacity() {
        return maxCapacity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, byte[] bArr, int i2, int i3) {
        checkIndex0(i, i3);
        unwrap().getBytes(idx(i), bArr, i2, i3);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        checkIndex0(i, i3);
        unwrap().setBytes(idx(i), byteBuf, i2, i3);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        checkIndex0(i, i3);
        unwrap().getBytes(idx(i), byteBuf, i2, i3);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setBytes(int i, byte[] bArr, int i2, int i3) {
        checkIndex0(i, i3);
        unwrap().setBytes(idx(i), bArr, i2, i3);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, OutputStream outputStream, int i2) throws IOException {
        checkIndex0(i, i2);
        unwrap().getBytes(idx(i), outputStream, i2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int setBytes(int i, InputStream inputStream, int i2) throws IOException {
        checkIndex0(i, i2);
        return unwrap().setBytes(idx(i), inputStream, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getBytes(int i, GatheringByteChannel gatheringByteChannel, int i2) throws IOException {
        checkIndex0(i, i2);
        return unwrap().getBytes(idx(i), gatheringByteChannel, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int setBytes(int i, ScatteringByteChannel scatteringByteChannel, int i2) throws IOException {
        checkIndex0(i, i2);
        return unwrap().setBytes(idx(i), scatteringByteChannel, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getBytes(int i, FileChannel fileChannel, long j, int i2) throws IOException {
        checkIndex0(i, i2);
        return unwrap().getBytes(idx(i), fileChannel, j, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int setBytes(int i, FileChannel fileChannel, long j, int i2) throws IOException {
        checkIndex0(i, i2);
        return unwrap().setBytes(idx(i), fileChannel, j, i2);
    }
}
