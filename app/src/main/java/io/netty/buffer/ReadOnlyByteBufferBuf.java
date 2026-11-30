package io.netty.buffer;

import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
class ReadOnlyByteBufferBuf extends AbstractReferenceCountedByteBuf {
    private final ByteBufAllocator allocator;
    protected final ByteBuffer buffer;
    private ByteBuffer tmpNioBuf;

    /* JADX WARN: Multi-variable type inference failed */
    public ReadOnlyByteBufferBuf(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer) {
        super(byteBuffer.remaining());
        if (!byteBuffer.isReadOnly()) {
            yt.a("must be a readonly buffer: ", StringUtil.simpleClassName(byteBuffer));
            throw null;
        }
        this.allocator = byteBufAllocator;
        ByteBuffer byteBufferOrder = byteBuffer.slice().order(ByteOrder.BIG_ENDIAN);
        this.buffer = byteBufferOrder;
        writerIndex(byteBufferOrder.limit());
    }

    public byte _getByte(int i) {
        return this.buffer.get(i);
    }

    public int _getInt(int i) {
        return this.buffer.getInt(i);
    }

    public int _getIntLE(int i) {
        return ByteBufUtil.swapInt(this.buffer.getInt(i));
    }

    public long _getLong(int i) {
        return this.buffer.getLong(i);
    }

    public long _getLongLE(int i) {
        return ByteBufUtil.swapLong(this.buffer.getLong(i));
    }

    public short _getShort(int i) {
        return this.buffer.getShort(i);
    }

    public short _getShortLE(int i) {
        return ByteBufUtil.swapShort(this.buffer.getShort(i));
    }

    public int _getUnsignedMedium(int i) {
        return (getByte(i + 2) & 255) | ((getByte(i) & 255) << 16) | ((getByte(i + 1) & 255) << 8);
    }

    public int _getUnsignedMediumLE(int i) {
        return ((getByte(i + 2) & 255) << 16) | (getByte(i) & 255) | ((getByte(i + 1) & 255) << 8);
    }

    public void _setByte(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public void _setInt(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public void _setIntLE(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public void _setLong(int i, long j) {
        throw new ReadOnlyBufferException();
    }

    public void _setLongLE(int i, long j) {
        throw new ReadOnlyBufferException();
    }

    public void _setMedium(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public void _setMediumLE(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public void _setShort(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public void _setShortLE(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public ByteBufAllocator alloc() {
        return this.allocator;
    }

    public byte[] array() {
        return this.buffer.array();
    }

    public int arrayOffset() {
        return this.buffer.arrayOffset();
    }

    public ByteBuf capacity(int i) {
        throw new ReadOnlyBufferException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf copy(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        try {
            ByteBuffer byteBuffer = (ByteBuffer) internalNioBuffer().clear().position(i).limit(i + i2);
            boolean zIsDirect = byteBuffer.isDirect();
            ByteBufAllocator byteBufAllocatorAlloc = alloc();
            ByteBuf byteBufDirectBuffer = zIsDirect ? byteBufAllocatorAlloc.directBuffer(i2) : byteBufAllocatorAlloc.heapBuffer(i2);
            byteBufDirectBuffer.writeBytes(byteBuffer);
            return byteBufDirectBuffer;
        } catch (IllegalArgumentException unused) {
            throw new IndexOutOfBoundsException("Too many bytes to read - Need " + (i + i2));
        }
    }

    public ByteBuf ensureWritable(int i) {
        throw new ReadOnlyBufferException();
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
        if (byteBuf.hasArray()) {
            getBytes(i, byteBuf.array(), byteBuf.arrayOffset() + i2, i3);
            return this;
        }
        if (byteBuf.nioBufferCount() <= 0) {
            byteBuf.setBytes(i2, (ByteBuf) this, i, i3);
            return this;
        }
        ByteBuffer[] byteBufferArrNioBuffers = byteBuf.nioBuffers(i2, i3);
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            int iRemaining = byteBuffer.remaining();
            getBytes(i, byteBuffer);
            i += iRemaining;
        }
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
        return this.buffer.hasArray();
    }

    public boolean hasMemoryAddress() {
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuffer internalNioBuffer(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        return (ByteBuffer) internalNioBuffer().clear().position(i).limit(i + i2);
    }

    public final boolean isContiguous() {
        return true;
    }

    public boolean isDirect() {
        return this.buffer.isDirect();
    }

    public boolean isReadOnly() {
        return this.buffer.isReadOnly();
    }

    public boolean isWritable() {
        return false;
    }

    public long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuffer nioBuffer(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, i2);
        return (ByteBuffer) this.buffer.duplicate().position(i).limit(i + i2);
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

    public ByteBuf setByte(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setInt(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setIntLE(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setLong(int i, long j) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setLongLE(int i, long j) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setMedium(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setMediumLE(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setShort(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setShortLE(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf unwrap() {
        return null;
    }

    public boolean isWritable(int i) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int capacity() {
        return maxCapacity();
    }

    public int ensureWritable(int i, boolean z) {
        return 1;
    }

    public ByteBuf setBytes(int i, byte[] bArr, int i2, int i3) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setBytes(int i, ByteBuffer byteBuffer) {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i, InputStream inputStream, int i2) throws IOException {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i, ScatteringByteChannel scatteringByteChannel, int i2) throws IOException {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i, FileChannel fileChannel, long j, int i2) throws IOException {
        throw new ReadOnlyBufferException();
    }

    public void deallocate() {
    }

    public final ByteBuffer internalNioBuffer() {
        ByteBuffer byteBuffer = this.tmpNioBuf;
        if (byteBuffer != null) {
            return byteBuffer;
        }
        ByteBuffer byteBufferDuplicate = this.buffer.duplicate();
        this.tmpNioBuf = byteBufferDuplicate;
        return byteBufferDuplicate;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, byte[] bArr, int i2, int i3) throws IllegalReferenceCountException {
        checkDstIndex(i, i3, i2, bArr.length);
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(i).limit(i + i3);
        byteBufferInternalNioBuffer.get(bArr, i2, i3);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        checkIndex(i, byteBuffer.remaining());
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(i).limit(i + byteBuffer.remaining());
        byteBuffer.put(byteBufferInternalNioBuffer);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, OutputStream outputStream, int i2) throws IllegalReferenceCountException, IOException {
        ensureAccessible();
        if (i2 == 0) {
            return this;
        }
        if (this.buffer.hasArray()) {
            outputStream.write(this.buffer.array(), i + this.buffer.arrayOffset(), i2);
            return this;
        }
        byte[] bArrThreadLocalTempArray = ByteBufUtil.threadLocalTempArray(i2);
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(i);
        byteBufferInternalNioBuffer.get(bArrThreadLocalTempArray, 0, i2);
        outputStream.write(bArrThreadLocalTempArray, 0, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int getBytes(int i, GatheringByteChannel gatheringByteChannel, int i2) throws IllegalReferenceCountException, IOException {
        ensureAccessible();
        if (i2 == 0) {
            return 0;
        }
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(i).limit(i + i2);
        return gatheringByteChannel.write(byteBufferInternalNioBuffer);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int getBytes(int i, FileChannel fileChannel, long j, int i2) throws IllegalReferenceCountException, IOException {
        ensureAccessible();
        if (i2 == 0) {
            return 0;
        }
        ByteBuffer byteBufferInternalNioBuffer = internalNioBuffer();
        byteBufferInternalNioBuffer.clear().position(i).limit(i + i2);
        return fileChannel.write(byteBufferInternalNioBuffer, j);
    }
}
