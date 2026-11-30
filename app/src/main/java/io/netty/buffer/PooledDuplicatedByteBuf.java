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
final class PooledDuplicatedByteBuf extends AbstractPooledDerivedByteBuf {
    private static final ObjectPool<PooledDuplicatedByteBuf> RECYCLER = ObjectPool.newPool(new PooledDuplicatedByteBuf$1());

    public /* synthetic */ PooledDuplicatedByteBuf(ObjectPool$Handle objectPool$Handle, PooledDuplicatedByteBuf$1 pooledDuplicatedByteBuf$1) {
        this(objectPool$Handle);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [io.netty.buffer.AbstractByteBuf, io.netty.buffer.AbstractPooledDerivedByteBuf, io.netty.buffer.PooledDuplicatedByteBuf] */
    public static PooledDuplicatedByteBuf newInstance(AbstractByteBuf abstractByteBuf, ByteBuf byteBuf, int i, int i2) {
        ?? r1 = (PooledDuplicatedByteBuf) RECYCLER.get();
        r1.init(abstractByteBuf, byteBuf, i, i2, abstractByteBuf.maxCapacity());
        r1.markReaderIndex();
        r1.markWriterIndex();
        return r1;
    }

    public byte _getByte(int i) {
        return unwrap()._getByte(i);
    }

    public int _getInt(int i) {
        return unwrap()._getInt(i);
    }

    public int _getIntLE(int i) {
        return unwrap()._getIntLE(i);
    }

    public long _getLong(int i) {
        return unwrap()._getLong(i);
    }

    public long _getLongLE(int i) {
        return unwrap()._getLongLE(i);
    }

    public short _getShort(int i) {
        return unwrap()._getShort(i);
    }

    public short _getShortLE(int i) {
        return unwrap()._getShortLE(i);
    }

    public int _getUnsignedMedium(int i) {
        return unwrap()._getUnsignedMedium(i);
    }

    public int _getUnsignedMediumLE(int i) {
        return unwrap()._getUnsignedMediumLE(i);
    }

    public void _setByte(int i, int i2) {
        unwrap()._setByte(i, i2);
    }

    public void _setInt(int i, int i2) {
        unwrap()._setInt(i, i2);
    }

    public void _setIntLE(int i, int i2) {
        unwrap()._setIntLE(i, i2);
    }

    public void _setLong(int i, long j) {
        unwrap()._setLong(i, j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    public void _setLongLE(int i, long j) throws IllegalReferenceCountException {
        unwrap().setLongLE(i, j);
    }

    public void _setMedium(int i, int i2) {
        unwrap()._setMedium(i, i2);
    }

    public void _setMediumLE(int i, int i2) {
        unwrap()._setMediumLE(i, i2);
    }

    public void _setShort(int i, int i2) {
        unwrap()._setShort(i, i2);
    }

    public void _setShortLE(int i, int i2) {
        unwrap()._setShortLE(i, i2);
    }

    public int arrayOffset() {
        return unwrap().arrayOffset();
    }

    public int capacity() {
        return unwrap().capacity();
    }

    public ByteBuf copy(int i, int i2) {
        return unwrap().copy(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf duplicate() {
        return duplicate0().setIndex(readerIndex(), writerIndex());
    }

    public int forEachByte(int i, int i2, ByteProcessor byteProcessor) {
        return unwrap().forEachByte(i, i2, byteProcessor);
    }

    public int forEachByteDesc(int i, int i2, ByteProcessor byteProcessor) {
        return unwrap().forEachByteDesc(i, i2, byteProcessor);
    }

    public byte getByte(int i) {
        return unwrap().getByte(i);
    }

    public int getBytes(int i, GatheringByteChannel gatheringByteChannel, int i2) throws IOException {
        return unwrap().getBytes(i, gatheringByteChannel, i2);
    }

    public int getInt(int i) {
        return unwrap().getInt(i);
    }

    public int getIntLE(int i) {
        return unwrap().getIntLE(i);
    }

    public long getLong(int i) {
        return unwrap().getLong(i);
    }

    public long getLongLE(int i) {
        return unwrap().getLongLE(i);
    }

    public short getShort(int i) {
        return unwrap().getShort(i);
    }

    public short getShortLE(int i) {
        return unwrap().getShortLE(i);
    }

    public int getUnsignedMedium(int i) {
        return unwrap().getUnsignedMedium(i);
    }

    public int getUnsignedMediumLE(int i) {
        return unwrap().getUnsignedMediumLE(i);
    }

    public long memoryAddress() {
        return unwrap().memoryAddress();
    }

    public ByteBuffer nioBuffer(int i, int i2) {
        return unwrap().nioBuffer(i, i2);
    }

    public ByteBuffer[] nioBuffers(int i, int i2) {
        return unwrap().nioBuffers(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf retainedDuplicate() {
        return newInstance(unwrap(), this, readerIndex(), writerIndex());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf retainedSlice(int i, int i2) {
        return PooledSlicedByteBuf.newInstance(unwrap(), this, i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setByte(int i, int i2) throws IllegalReferenceCountException {
        unwrap().setByte(i, i2);
        return this;
    }

    public int setBytes(int i, InputStream inputStream, int i2) throws IOException {
        return unwrap().setBytes(i, inputStream, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setInt(int i, int i2) throws IllegalReferenceCountException {
        unwrap().setInt(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setIntLE(int i, int i2) throws IllegalReferenceCountException {
        unwrap().setIntLE(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setLong(int i, long j) throws IllegalReferenceCountException {
        unwrap().setLong(i, j);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setLongLE(int i, long j) throws IllegalReferenceCountException {
        unwrap().setLongLE(i, j);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setMedium(int i, int i2) throws IllegalReferenceCountException {
        unwrap().setMedium(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setMediumLE(int i, int i2) throws IllegalReferenceCountException {
        unwrap().setMediumLE(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setShort(int i, int i2) throws IllegalReferenceCountException {
        unwrap().setShort(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setShortLE(int i, int i2) throws IllegalReferenceCountException {
        unwrap().setShortLE(i, i2);
        return this;
    }

    private PooledDuplicatedByteBuf(ObjectPool$Handle<PooledDuplicatedByteBuf> objectPool$Handle) {
        super(objectPool$Handle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf capacity(int i) {
        unwrap().capacity(i);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, byte[] bArr, int i2, int i3) {
        unwrap().getBytes(i, bArr, i2, i3);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        unwrap().setBytes(i, byteBuf, i2, i3);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, ByteBuffer byteBuffer) {
        unwrap().getBytes(i, byteBuffer);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setBytes(int i, ByteBuffer byteBuffer) {
        unwrap().setBytes(i, byteBuffer);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, OutputStream outputStream, int i2) throws IOException {
        unwrap().getBytes(i, outputStream, i2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setBytes(int i, byte[] bArr, int i2, int i3) {
        unwrap().setBytes(i, bArr, i2, i3);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        unwrap().getBytes(i, byteBuf, i2, i3);
        return this;
    }

    public int setBytes(int i, ScatteringByteChannel scatteringByteChannel, int i2) throws IOException {
        return unwrap().setBytes(i, scatteringByteChannel, i2);
    }

    public int getBytes(int i, FileChannel fileChannel, long j, int i2) throws IOException {
        return unwrap().getBytes(i, fileChannel, j, i2);
    }

    public int setBytes(int i, FileChannel fileChannel, long j, int i2) throws IOException {
        return unwrap().setBytes(i, fileChannel, j, i2);
    }
}
