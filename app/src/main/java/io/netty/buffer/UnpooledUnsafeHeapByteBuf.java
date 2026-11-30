package io.netty.buffer;

import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UnpooledUnsafeHeapByteBuf extends UnpooledHeapByteBuf {
    public UnpooledUnsafeHeapByteBuf(ByteBufAllocator byteBufAllocator, int i, int i2) {
        super(byteBufAllocator, i, i2);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public byte _getByte(int i) {
        return UnsafeByteBufUtil.getByte(this.array, i);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public int _getInt(int i) {
        return UnsafeByteBufUtil.getInt(this.array, i);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public int _getIntLE(int i) {
        return UnsafeByteBufUtil.getIntLE(this.array, i);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public long _getLong(int i) {
        return UnsafeByteBufUtil.getLong(this.array, i);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public long _getLongLE(int i) {
        return UnsafeByteBufUtil.getLongLE(this.array, i);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public short _getShort(int i) {
        return UnsafeByteBufUtil.getShort(this.array, i);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public short _getShortLE(int i) {
        return UnsafeByteBufUtil.getShortLE(this.array, i);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public int _getUnsignedMedium(int i) {
        return UnsafeByteBufUtil.getUnsignedMedium(this.array, i);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public int _getUnsignedMediumLE(int i) {
        return UnsafeByteBufUtil.getUnsignedMediumLE(this.array, i);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public void _setByte(int i, int i2) {
        UnsafeByteBufUtil.setByte(this.array, i, i2);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public void _setInt(int i, int i2) {
        UnsafeByteBufUtil.setInt(this.array, i, i2);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public void _setIntLE(int i, int i2) {
        UnsafeByteBufUtil.setIntLE(this.array, i, i2);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public void _setLong(int i, long j) {
        UnsafeByteBufUtil.setLong(this.array, i, j);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public void _setLongLE(int i, long j) {
        UnsafeByteBufUtil.setLongLE(this.array, i, j);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public void _setMedium(int i, int i2) {
        UnsafeByteBufUtil.setMedium(this.array, i, i2);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public void _setMediumLE(int i, int i2) {
        UnsafeByteBufUtil.setMediumLE(this.array, i, i2);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public void _setShort(int i, int i2) {
        UnsafeByteBufUtil.setShort(this.array, i, i2);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public void _setShortLE(int i, int i2) {
        UnsafeByteBufUtil.setShortLE(this.array, i, i2);
    }

    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public byte[] allocateArray(int i) {
        return PlatformDependent.allocateUninitializedArray(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public byte getByte(int i) throws IllegalReferenceCountException {
        checkIndex(i);
        return _getByte(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public int getInt(int i) throws IllegalReferenceCountException {
        checkIndex(i, 4);
        return _getInt(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public int getIntLE(int i) throws IllegalReferenceCountException {
        checkIndex(i, 4);
        return _getIntLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public long getLong(int i) throws IllegalReferenceCountException {
        checkIndex(i, 8);
        return _getLong(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public long getLongLE(int i) throws IllegalReferenceCountException {
        checkIndex(i, 8);
        return _getLongLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public short getShort(int i) throws IllegalReferenceCountException {
        checkIndex(i, 2);
        return _getShort(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public short getShortLE(int i) throws IllegalReferenceCountException {
        checkIndex(i, 2);
        return _getShortLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public int getUnsignedMedium(int i) throws IllegalReferenceCountException {
        checkIndex(i, 3);
        return _getUnsignedMedium(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public int getUnsignedMediumLE(int i) throws IllegalReferenceCountException {
        checkIndex(i, 3);
        return _getUnsignedMediumLE(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public SwappedByteBuf newSwappedByteBuf() {
        return PlatformDependent.isUnaligned() ? new UnsafeHeapSwappedByteBuf(this) : super/*io.netty.buffer.AbstractByteBuf*/.newSwappedByteBuf();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public ByteBuf setByte(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i);
        _setByte(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public ByteBuf setInt(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, 4);
        _setInt(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public ByteBuf setIntLE(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, 4);
        _setIntLE(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public ByteBuf setLong(int i, long j) throws IllegalReferenceCountException {
        checkIndex(i, 8);
        _setLong(i, j);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public ByteBuf setLongLE(int i, long j) throws IllegalReferenceCountException {
        checkIndex(i, 8);
        _setLongLE(i, j);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public ByteBuf setMedium(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, 3);
        _setMedium(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public ByteBuf setMediumLE(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, 3);
        _setMediumLE(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public ByteBuf setShort(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, 2);
        _setShort(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledHeapByteBuf
    public ByteBuf setShortLE(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, 2);
        _setShortLE(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setZero(int i, int i2) throws IllegalReferenceCountException {
        if (PlatformDependent.javaVersion() < 7) {
            return super/*io.netty.buffer.AbstractByteBuf*/.setZero(i, i2);
        }
        checkIndex(i, i2);
        UnsafeByteBufUtil.setZero(this.array, i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf writeZero(int i) throws IllegalReferenceCountException {
        if (PlatformDependent.javaVersion() < 7) {
            return super/*io.netty.buffer.AbstractByteBuf*/.writeZero(i);
        }
        ensureWritable(i);
        int i2 = this.writerIndex;
        UnsafeByteBufUtil.setZero(this.array, i2, i);
        this.writerIndex = i2 + i;
        return this;
    }
}
