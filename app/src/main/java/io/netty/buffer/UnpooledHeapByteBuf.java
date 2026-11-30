package io.netty.buffer;

import defpackage.kj5;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UnpooledHeapByteBuf extends AbstractReferenceCountedByteBuf {
    private final ByteBufAllocator alloc;
    byte[] array;
    private ByteBuffer tmpNioBuf;

    /* JADX WARN: Multi-variable type inference failed */
    public UnpooledHeapByteBuf(ByteBufAllocator byteBufAllocator, byte[] bArr, int i) {
        super(i);
        ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
        ObjectUtil.checkNotNull(bArr, "initialArray");
        if (bArr.length > i) {
            kj5.a("initialCapacity(%d) > maxCapacity(%d)", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i)});
            throw null;
        }
        this.alloc = byteBufAllocator;
        setArray(bArr);
        setIndex(0, bArr.length);
    }

    private void setArray(byte[] bArr) {
        this.array = bArr;
        this.tmpNioBuf = null;
    }

    public byte _getByte(int i) {
        return HeapByteBufUtil.getByte(this.array, i);
    }

    public int _getInt(int i) {
        return HeapByteBufUtil.getInt(this.array, i);
    }

    public int _getIntLE(int i) {
        return HeapByteBufUtil.getIntLE(this.array, i);
    }

    public long _getLong(int i) {
        return HeapByteBufUtil.getLong(this.array, i);
    }

    public long _getLongLE(int i) {
        return HeapByteBufUtil.getLongLE(this.array, i);
    }

    public short _getShort(int i) {
        return HeapByteBufUtil.getShort(this.array, i);
    }

    public short _getShortLE(int i) {
        return HeapByteBufUtil.getShortLE(this.array, i);
    }

    public int _getUnsignedMedium(int i) {
        return HeapByteBufUtil.getUnsignedMedium(this.array, i);
    }

    public int _getUnsignedMediumLE(int i) {
        return HeapByteBufUtil.getUnsignedMediumLE(this.array, i);
    }

    public void _setByte(int i, int i2) {
        HeapByteBufUtil.setByte(this.array, i, i2);
    }

    public void _setInt(int i, int i2) {
        HeapByteBufUtil.setInt(this.array, i, i2);
    }

    public void _setIntLE(int i, int i2) {
        HeapByteBufUtil.setIntLE(this.array, i, i2);
    }

    public void _setLong(int i, long j) {
        HeapByteBufUtil.setLong(this.array, i, j);
    }

    public void _setLongLE(int i, long j) {
        HeapByteBufUtil.setLongLE(this.array, i, j);
    }

    public void _setMedium(int i, int i2) {
        HeapByteBufUtil.setMedium(this.array, i, i2);
    }

    public void _setMediumLE(int i, int i2) {
        HeapByteBufUtil.setMediumLE(this.array, i, i2);
    }

    public void _setShort(int i, int i2) {
        HeapByteBufUtil.setShort(this.array, i, i2);
    }

    public void _setShortLE(int i, int i2) {
        HeapByteBufUtil.setShortLE(this.array, i, i2);
    }

    public ByteBufAllocator alloc() {
        return this.alloc;
    }

    public byte[] allocateArray(int i) {
        return new byte[i];
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public byte[] array() throws IllegalReferenceCountException {
        ensureAccessible();
        return this.array;
    }

    public int arrayOffset() {
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf capacity(int i) throws IllegalReferenceCountException {
        checkNewCapacity(i);
        byte[] bArr = this.array;
        int length = bArr.length;
        if (i == length) {
            return this;
        }
        if (i <= length) {
            trimIndicesToCapacity(i);
            length = i;
        }
        byte[] bArrAllocateArray = allocateArray(i);
        System.arraycopy(bArr, 0, bArrAllocateArray, 0, length);
        setArray(bArrAllocateArray);
        freeArray(bArr);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf copy(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, i2);
        return alloc().heapBuffer(i2, maxCapacity()).writeBytes(this.array, i, i2);
    }

    public void deallocate() {
        freeArray(this.array);
        this.array = EmptyArrays.EMPTY_BYTES;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public byte getByte(int i) throws IllegalReferenceCountException {
        ensureAccessible();
        return _getByte(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, ByteBuf byteBuf, int i2, int i3) throws IllegalReferenceCountException {
        checkDstIndex(i, i3, i2, byteBuf.capacity());
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory(this.array, i, byteBuf.memoryAddress() + ((long) i2), i3);
            return this;
        }
        if (byteBuf.hasArray()) {
            getBytes(i, byteBuf.array(), byteBuf.arrayOffset() + i2, i3);
            return this;
        }
        byteBuf.setBytes(i2, this.array, i, i3);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int getInt(int i) throws IllegalReferenceCountException {
        ensureAccessible();
        return _getInt(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int getIntLE(int i) throws IllegalReferenceCountException {
        ensureAccessible();
        return _getIntLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public long getLong(int i) throws IllegalReferenceCountException {
        ensureAccessible();
        return _getLong(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public long getLongLE(int i) throws IllegalReferenceCountException {
        ensureAccessible();
        return _getLongLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public short getShort(int i) throws IllegalReferenceCountException {
        ensureAccessible();
        return _getShort(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public short getShortLE(int i) throws IllegalReferenceCountException {
        ensureAccessible();
        return _getShortLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int getUnsignedMedium(int i) throws IllegalReferenceCountException {
        ensureAccessible();
        return _getUnsignedMedium(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int getUnsignedMediumLE(int i) throws IllegalReferenceCountException {
        ensureAccessible();
        return _getUnsignedMediumLE(i);
    }

    public boolean hasArray() {
        return true;
    }

    public boolean hasMemoryAddress() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuffer internalNioBuffer(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, i2);
        return (ByteBuffer) internalNioBuffer().clear().position(i).limit(i + i2);
    }

    public final boolean isContiguous() {
        return true;
    }

    public boolean isDirect() {
        return false;
    }

    public long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuffer nioBuffer(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        return ByteBuffer.wrap(this.array, i, i2).slice();
    }

    public int nioBufferCount() {
        return 1;
    }

    public ByteBuffer[] nioBuffers(int i, int i2) {
        return new ByteBuffer[]{nioBuffer(i, i2)};
    }

    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int readBytes(FileChannel fileChannel, long j, int i) throws IllegalReferenceCountException, IOException {
        checkReadableBytes(i);
        int bytes = getBytes(this.readerIndex, fileChannel, j, i, true);
        this.readerIndex += bytes;
        return bytes;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setByte(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        _setByte(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setBytes(int i, ByteBuf byteBuf, int i2, int i3) throws IllegalReferenceCountException {
        checkSrcIndex(i, i3, i2, byteBuf.capacity());
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory(byteBuf.memoryAddress() + ((long) i2), this.array, i, i3);
            return this;
        }
        if (byteBuf.hasArray()) {
            setBytes(i, byteBuf.array(), byteBuf.arrayOffset() + i2, i3);
            return this;
        }
        byteBuf.getBytes(i2, this.array, i, i3);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setInt(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        _setInt(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setIntLE(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        _setIntLE(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setLong(int i, long j) throws IllegalReferenceCountException {
        ensureAccessible();
        _setLong(i, j);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setLongLE(int i, long j) throws IllegalReferenceCountException {
        ensureAccessible();
        _setLongLE(i, j);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setMedium(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        _setMedium(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setMediumLE(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        _setMediumLE(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setShort(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        _setShort(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setShortLE(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        _setShortLE(i, i2);
        return this;
    }

    public ByteBuf unwrap() {
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int readBytes(GatheringByteChannel gatheringByteChannel, int i) throws IllegalReferenceCountException, IOException {
        checkReadableBytes(i);
        int bytes = getBytes(this.readerIndex, gatheringByteChannel, i, true);
        this.readerIndex += bytes;
        return bytes;
    }

    private ByteBuffer internalNioBuffer() {
        ByteBuffer byteBuffer = this.tmpNioBuf;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.array);
        this.tmpNioBuf = byteBufferWrap;
        return byteBufferWrap;
    }

    public void freeArray(byte[] bArr) {
    }

    public int capacity() {
        return this.array.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UnpooledHeapByteBuf(ByteBufAllocator byteBufAllocator, int i, int i2) {
        super(i2);
        if (i <= i2) {
            this.alloc = (ByteBufAllocator) ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
            setArray(allocateArray(i));
            setIndex(0, 0);
            return;
        }
        kj5.a("initialCapacity(%d) > maxCapacity(%d)", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
        throw null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, byte[] bArr, int i2, int i3) throws IllegalReferenceCountException {
        checkDstIndex(i, i3, i2, bArr.length);
        System.arraycopy(this.array, i, bArr, i2, i3);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setBytes(int i, byte[] bArr, int i2, int i3) throws IllegalReferenceCountException {
        checkSrcIndex(i, i3, i2, bArr.length);
        System.arraycopy(bArr, i2, this.array, i, i3);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        ensureAccessible();
        byteBuffer.put(this.array, i, byteBuffer.remaining());
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf setBytes(int i, ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        ensureAccessible();
        byteBuffer.get(this.array, i, byteBuffer.remaining());
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, OutputStream outputStream, int i2) throws IllegalReferenceCountException, IOException {
        ensureAccessible();
        outputStream.write(this.array, i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int setBytes(int i, InputStream inputStream, int i2) throws IllegalReferenceCountException, IOException {
        ensureAccessible();
        return inputStream.read(this.array, i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int getBytes(int i, GatheringByteChannel gatheringByteChannel, int i2) throws IllegalReferenceCountException, IOException {
        ensureAccessible();
        return getBytes(i, gatheringByteChannel, i2, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int setBytes(int i, ScatteringByteChannel scatteringByteChannel, int i2) throws IllegalReferenceCountException, IOException {
        ensureAccessible();
        try {
            return scatteringByteChannel.read((ByteBuffer) internalNioBuffer().clear().position(i).limit(i + i2));
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int getBytes(int i, FileChannel fileChannel, long j, int i2) throws IllegalReferenceCountException, IOException {
        ensureAccessible();
        return getBytes(i, fileChannel, j, i2, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int setBytes(int i, FileChannel fileChannel, long j, int i2) throws IllegalReferenceCountException, IOException {
        ensureAccessible();
        try {
            return fileChannel.read((ByteBuffer) internalNioBuffer().clear().position(i).limit(i + i2), j);
        } catch (ClosedChannelException unused) {
            return -1;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    private int getBytes(int i, GatheringByteChannel gatheringByteChannel, int i2, boolean z) throws IllegalReferenceCountException, IOException {
        ByteBuffer byteBufferWrap;
        ensureAccessible();
        if (z) {
            byteBufferWrap = internalNioBuffer();
        } else {
            byteBufferWrap = ByteBuffer.wrap(this.array);
        }
        return gatheringByteChannel.write((ByteBuffer) byteBufferWrap.clear().position(i).limit(i + i2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    private int getBytes(int i, FileChannel fileChannel, long j, int i2, boolean z) throws IllegalReferenceCountException, IOException {
        ensureAccessible();
        return fileChannel.write((ByteBuffer) (z ? internalNioBuffer() : ByteBuffer.wrap(this.array)).clear().position(i).limit(i + i2), j);
    }
}
