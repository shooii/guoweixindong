package io.netty.buffer;

import defpackage.p71;
import defpackage.xm5;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.RecyclableArrayList;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class FixedCompositeByteBuf extends AbstractReferenceCountedByteBuf {
    private static final ByteBuf[] EMPTY = {Unpooled.EMPTY_BUFFER};
    private final ByteBufAllocator allocator;
    private final ByteBuf[] buffers;
    private final int capacity;
    private final boolean direct;
    private final int nioBufferCount;
    private final ByteOrder order;

    /* JADX WARN: Multi-variable type inference failed */
    public FixedCompositeByteBuf(ByteBufAllocator byteBufAllocator, ByteBuf... byteBufArr) {
        super(Integer.MAX_VALUE);
        if (byteBufArr.length == 0) {
            this.buffers = EMPTY;
            this.order = ByteOrder.BIG_ENDIAN;
            this.nioBufferCount = 1;
            this.capacity = 0;
            this.direct = Unpooled.EMPTY_BUFFER.isDirect();
        } else {
            ByteBuf byteBuf = byteBufArr[0];
            this.buffers = byteBufArr;
            int iNioBufferCount = byteBuf.nioBufferCount();
            int i = byteBuf.readableBytes();
            this.order = byteBuf.order();
            boolean z = true;
            for (int i2 = 1; i2 < byteBufArr.length; i2++) {
                ByteBuf byteBuf2 = byteBufArr[i2];
                if (byteBuf2.order() != this.order) {
                    xm5.a("All ByteBufs need to have same ByteOrder");
                    throw null;
                }
                iNioBufferCount += byteBuf2.nioBufferCount();
                i += byteBuf2.readableBytes();
                if (!byteBuf2.isDirect()) {
                    z = false;
                }
            }
            this.nioBufferCount = iNioBufferCount;
            this.capacity = i;
            this.direct = z;
        }
        setIndex(0, capacity());
        this.allocator = byteBufAllocator;
    }

    private ByteBuf buffer(int i) {
        ByteBuf byteBuf = this.buffers[i];
        return byteBuf instanceof FixedCompositeByteBuf$Component ? ((FixedCompositeByteBuf$Component) byteBuf).buf : byteBuf;
    }

    private FixedCompositeByteBuf$Component findComponent(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ByteBuf[] byteBufArr = this.buffers;
            FixedCompositeByteBuf$Component fixedCompositeByteBuf$Component = null;
            if (i2 >= byteBufArr.length) {
                mq5.a();
                return null;
            }
            ByteBuf byteBuf = byteBufArr[i2];
            if (byteBuf instanceof FixedCompositeByteBuf$Component) {
                fixedCompositeByteBuf$Component = (FixedCompositeByteBuf$Component) byteBuf;
                byteBuf = fixedCompositeByteBuf$Component.buf;
            }
            i3 += byteBuf.readableBytes();
            if (i < i3) {
                if (fixedCompositeByteBuf$Component != null) {
                    return fixedCompositeByteBuf$Component;
                }
                FixedCompositeByteBuf$Component fixedCompositeByteBuf$Component2 = new FixedCompositeByteBuf$Component(i2, i3 - byteBuf.readableBytes(), byteBuf);
                this.buffers[i2] = fixedCompositeByteBuf$Component2;
                return fixedCompositeByteBuf$Component2;
            }
            i2++;
        }
    }

    public byte _getByte(int i) {
        FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
        return fixedCompositeByteBuf$ComponentFindComponent.buf.getByte(i - FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent));
    }

    public int _getInt(int i) {
        FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
        if (i + 4 <= FixedCompositeByteBuf$Component.access$100(fixedCompositeByteBuf$ComponentFindComponent)) {
            return fixedCompositeByteBuf$ComponentFindComponent.buf.getInt(i - FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getShort(i + 2) & 65535) | ((_getShort(i) & 65535) << 16);
        }
        return ((_getShort(i + 2) & 65535) << 16) | (_getShort(i) & 65535);
    }

    public int _getIntLE(int i) {
        FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
        if (i + 4 <= FixedCompositeByteBuf$Component.access$100(fixedCompositeByteBuf$ComponentFindComponent)) {
            return fixedCompositeByteBuf$ComponentFindComponent.buf.getIntLE(i - FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getShortLE(i + 2) & 65535) << 16) | (_getShortLE(i) & 65535);
        }
        return (_getShortLE(i + 2) & 65535) | ((_getShortLE(i) & 65535) << 16);
    }

    public long _getLong(int i) {
        FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
        if (i + 8 <= FixedCompositeByteBuf$Component.access$100(fixedCompositeByteBuf$ComponentFindComponent)) {
            return fixedCompositeByteBuf$ComponentFindComponent.buf.getLong(i - FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (((long) _getInt(i + 4)) & 4294967295L) | ((((long) _getInt(i)) & 4294967295L) << 32);
        }
        return ((((long) _getInt(i + 4)) & 4294967295L) << 32) | (((long) _getInt(i)) & 4294967295L);
    }

    public long _getLongLE(int i) {
        FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
        if (i + 8 <= FixedCompositeByteBuf$Component.access$100(fixedCompositeByteBuf$ComponentFindComponent)) {
            return fixedCompositeByteBuf$ComponentFindComponent.buf.getLongLE(i - FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((((long) _getIntLE(i + 4)) & 4294967295L) << 32) | (((long) _getIntLE(i)) & 4294967295L);
        }
        return (((long) _getIntLE(i + 4)) & 4294967295L) | ((((long) _getIntLE(i)) & 4294967295L) << 32);
    }

    public short _getShort(int i) {
        FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
        if (i + 2 <= FixedCompositeByteBuf$Component.access$100(fixedCompositeByteBuf$ComponentFindComponent)) {
            return fixedCompositeByteBuf$ComponentFindComponent.buf.getShort(i - FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) ((_getByte(i + 1) & 255) | ((_getByte(i) & 255) << 8));
        }
        return (short) (((_getByte(i + 1) & 255) << 8) | (_getByte(i) & 255));
    }

    public short _getShortLE(int i) {
        FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
        if (i + 2 <= FixedCompositeByteBuf$Component.access$100(fixedCompositeByteBuf$ComponentFindComponent)) {
            return fixedCompositeByteBuf$ComponentFindComponent.buf.getShortLE(i - FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) (((_getByte(i + 1) & 255) << 8) | (_getByte(i) & 255));
        }
        return (short) ((_getByte(i + 1) & 255) | ((_getByte(i) & 255) << 8));
    }

    public int _getUnsignedMedium(int i) {
        FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
        if (i + 3 <= FixedCompositeByteBuf$Component.access$100(fixedCompositeByteBuf$ComponentFindComponent)) {
            return fixedCompositeByteBuf$ComponentFindComponent.buf.getUnsignedMedium(i - FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getByte(i + 2) & 255) | ((_getShort(i) & 65535) << 8);
        }
        return ((_getByte(i + 2) & 255) << 16) | (_getShort(i) & 65535);
    }

    public int _getUnsignedMediumLE(int i) {
        FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
        if (i + 3 <= FixedCompositeByteBuf$Component.access$100(fixedCompositeByteBuf$ComponentFindComponent)) {
            return fixedCompositeByteBuf$ComponentFindComponent.buf.getUnsignedMediumLE(i - FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getByte(i + 2) & 255) << 16) | (_getShortLE(i) & 65535);
        }
        return (_getByte(i + 2) & 255) | ((_getShortLE(i) & 65535) << 8);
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
        int length = this.buffers.length;
        if (length == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        if (length == 1) {
            return buffer(0).array();
        }
        p71.a();
        return null;
    }

    public int arrayOffset() {
        int length = this.buffers.length;
        if (length == 0) {
            return 0;
        }
        if (length == 1) {
            return buffer(0).arrayOffset();
        }
        p71.a();
        return 0;
    }

    public ByteBuf capacity(int i) {
        throw new ReadOnlyBufferException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf copy(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, i2);
        ByteBuf byteBufBuffer = alloc().buffer(i2);
        try {
            byteBufBuffer.writeBytes((ByteBuf) this, i, i2);
            return byteBufBuffer;
        } catch (Throwable th) {
            byteBufBuffer.release();
            throw th;
        }
    }

    public void deallocate() {
        for (int i = 0; i < this.buffers.length; i++) {
            buffer(i).release();
        }
    }

    public ByteBuf discardReadBytes() {
        throw new ReadOnlyBufferException();
    }

    public byte getByte(int i) {
        return _getByte(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        checkIndex(i, iRemaining);
        if (iRemaining == 0) {
            return this;
        }
        try {
            FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
            int iAccess$200 = FixedCompositeByteBuf$Component.access$200(fixedCompositeByteBuf$ComponentFindComponent);
            int iAccess$000 = FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent);
            ByteBuf byteBufBuffer = fixedCompositeByteBuf$ComponentFindComponent.buf;
            while (true) {
                int i2 = i - iAccess$000;
                int iMin = Math.min(iRemaining, byteBufBuffer.readableBytes() - i2);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBufBuffer.getBytes(i2, byteBuffer);
                i += iMin;
                iRemaining -= iMin;
                iAccess$000 += byteBufBuffer.readableBytes();
                if (iRemaining <= 0) {
                    byteBuffer.limit(iLimit);
                    return this;
                }
                iAccess$200++;
                byteBufBuffer = buffer(iAccess$200);
            }
        } catch (Throwable th) {
            byteBuffer.limit(iLimit);
            throw th;
        }
    }

    public boolean hasArray() {
        int length = this.buffers.length;
        if (length == 0) {
            return true;
        }
        if (length != 1) {
            return false;
        }
        return buffer(0).hasArray();
    }

    public boolean hasMemoryAddress() {
        int length = this.buffers.length;
        if (length == 0) {
            return Unpooled.EMPTY_BUFFER.hasMemoryAddress();
        }
        if (length != 1) {
            return false;
        }
        return buffer(0).hasMemoryAddress();
    }

    public ByteBuffer internalNioBuffer(int i, int i2) {
        if (this.buffers.length == 1) {
            return buffer(0).internalNioBuffer(i, i2);
        }
        p71.a();
        return null;
    }

    public boolean isDirect() {
        return this.direct;
    }

    public boolean isWritable() {
        return false;
    }

    public int maxCapacity() {
        return this.capacity;
    }

    public long memoryAddress() {
        int length = this.buffers.length;
        if (length == 0) {
            return Unpooled.EMPTY_BUFFER.memoryAddress();
        }
        if (length == 1) {
            return buffer(0).memoryAddress();
        }
        p71.a();
        return 0L;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuffer nioBuffer(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, i2);
        if (this.buffers.length == 1) {
            ByteBuf byteBufBuffer = buffer(0);
            if (byteBufBuffer.nioBufferCount() == 1) {
                return byteBufBuffer.nioBuffer(i, i2);
            }
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i2).order(order());
        for (ByteBuffer byteBuffer : nioBuffers(i, i2)) {
            byteBufferOrder.put(byteBuffer);
        }
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    public int nioBufferCount() {
        return this.nioBufferCount;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuffer[] nioBuffers(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, i2);
        if (i2 == 0) {
            return EmptyArrays.EMPTY_BYTE_BUFFERS;
        }
        RecyclableArrayList recyclableArrayListNewInstance = RecyclableArrayList.newInstance(this.buffers.length);
        try {
            FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
            int iAccess$200 = FixedCompositeByteBuf$Component.access$200(fixedCompositeByteBuf$ComponentFindComponent);
            int iAccess$000 = FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent);
            ByteBuf byteBufBuffer = fixedCompositeByteBuf$ComponentFindComponent.buf;
            while (true) {
                int i3 = i - iAccess$000;
                int iMin = Math.min(i2, byteBufBuffer.readableBytes() - i3);
                int iNioBufferCount = byteBufBuffer.nioBufferCount();
                if (iNioBufferCount == 0) {
                    throw new UnsupportedOperationException();
                }
                if (iNioBufferCount != 1) {
                    Collections.addAll(recyclableArrayListNewInstance, byteBufBuffer.nioBuffers(i3, iMin));
                } else {
                    recyclableArrayListNewInstance.add(byteBufBuffer.nioBuffer(i3, iMin));
                }
                i += iMin;
                i2 -= iMin;
                iAccess$000 += byteBufBuffer.readableBytes();
                if (i2 <= 0) {
                    ByteBuffer[] byteBufferArr = (ByteBuffer[]) recyclableArrayListNewInstance.toArray(new ByteBuffer[0]);
                    recyclableArrayListNewInstance.recycle();
                    return byteBufferArr;
                }
                iAccess$200++;
                byteBufBuffer = buffer(iAccess$200);
            }
        } catch (Throwable th) {
            recyclableArrayListNewInstance.recycle();
            throw th;
        }
    }

    public ByteOrder order() {
        return this.order;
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

    public ByteBuf setLong(int i, long j) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setMedium(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setShort(int i, int i2) {
        throw new ReadOnlyBufferException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string = super/*io.netty.buffer.AbstractByteBuf*/.toString();
        return string.substring(0, string.length() - 1) + ", components=" + this.buffers.length + ')';
    }

    public ByteBuf unwrap() {
        return null;
    }

    public boolean isWritable(int i) {
        return false;
    }

    public int capacity() {
        return this.capacity;
    }

    public ByteBuf setBytes(int i, byte[] bArr, int i2, int i3) {
        throw new ReadOnlyBufferException();
    }

    public ByteBuf setBytes(int i, ByteBuffer byteBuffer) {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i, InputStream inputStream, int i2) {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i, ScatteringByteChannel scatteringByteChannel, int i2) {
        throw new ReadOnlyBufferException();
    }

    public int setBytes(int i, FileChannel fileChannel, long j, int i2) {
        throw new ReadOnlyBufferException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, byte[] bArr, int i2, int i3) throws IllegalReferenceCountException {
        checkDstIndex(i, i3, i2, bArr.length);
        if (i3 != 0) {
            FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
            int iAccess$200 = FixedCompositeByteBuf$Component.access$200(fixedCompositeByteBuf$ComponentFindComponent);
            int iAccess$000 = FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent);
            ByteBuf byteBufBuffer = fixedCompositeByteBuf$ComponentFindComponent.buf;
            while (true) {
                int i4 = i - iAccess$000;
                int iMin = Math.min(i3, byteBufBuffer.readableBytes() - i4);
                byteBufBuffer.getBytes(i4, bArr, i2, iMin);
                i += iMin;
                i2 += iMin;
                i3 -= iMin;
                iAccess$000 += byteBufBuffer.readableBytes();
                if (i3 <= 0) {
                    break;
                }
                iAccess$200++;
                byteBufBuffer = buffer(iAccess$200);
            }
        }
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, ByteBuf byteBuf, int i2, int i3) throws IllegalReferenceCountException {
        checkDstIndex(i, i3, i2, byteBuf.capacity());
        if (i3 != 0) {
            FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
            int iAccess$200 = FixedCompositeByteBuf$Component.access$200(fixedCompositeByteBuf$ComponentFindComponent);
            int iAccess$000 = FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent);
            ByteBuf byteBufBuffer = fixedCompositeByteBuf$ComponentFindComponent.buf;
            while (true) {
                int i4 = i - iAccess$000;
                int iMin = Math.min(i3, byteBufBuffer.readableBytes() - i4);
                byteBufBuffer.getBytes(i4, byteBuf, i2, iMin);
                i += iMin;
                i2 += iMin;
                i3 -= iMin;
                iAccess$000 += byteBufBuffer.readableBytes();
                if (i3 <= 0) {
                    break;
                }
                iAccess$200++;
                byteBufBuffer = buffer(iAccess$200);
            }
        }
        return this;
    }

    public int getBytes(int i, GatheringByteChannel gatheringByteChannel, int i2) throws IOException {
        if (nioBufferCount() == 1) {
            return gatheringByteChannel.write(internalNioBuffer(i, i2));
        }
        long jWrite = gatheringByteChannel.write(nioBuffers(i, i2));
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    public int getBytes(int i, FileChannel fileChannel, long j, int i2) throws IllegalReferenceCountException, IOException {
        if (nioBufferCount() == 1) {
            return fileChannel.write(internalNioBuffer(i, i2), j);
        }
        ByteBuffer[] byteBufferArrNioBuffers = nioBuffers(i, i2);
        long jWrite = 0;
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            jWrite += (long) fileChannel.write(byteBuffer, j + jWrite);
        }
        if (jWrite > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jWrite;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf getBytes(int i, OutputStream outputStream, int i2) throws IllegalReferenceCountException, IOException {
        checkIndex(i, i2);
        if (i2 != 0) {
            FixedCompositeByteBuf$Component fixedCompositeByteBuf$ComponentFindComponent = findComponent(i);
            int iAccess$200 = FixedCompositeByteBuf$Component.access$200(fixedCompositeByteBuf$ComponentFindComponent);
            int iAccess$000 = FixedCompositeByteBuf$Component.access$000(fixedCompositeByteBuf$ComponentFindComponent);
            ByteBuf byteBufBuffer = fixedCompositeByteBuf$ComponentFindComponent.buf;
            while (true) {
                int i3 = i - iAccess$000;
                int iMin = Math.min(i2, byteBufBuffer.readableBytes() - i3);
                byteBufBuffer.getBytes(i3, outputStream, iMin);
                i += iMin;
                i2 -= iMin;
                iAccess$000 += byteBufBuffer.readableBytes();
                if (i2 <= 0) {
                    break;
                }
                iAccess$200++;
                byteBufBuffer = buffer(iAccess$200);
            }
        }
        return this;
    }
}
