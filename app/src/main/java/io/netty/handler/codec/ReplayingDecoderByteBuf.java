package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.SwappedByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.ByteProcessor;
import io.netty.util.ReferenceCounted;
import io.netty.util.Signal;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class ReplayingDecoderByteBuf extends ByteBuf {
    static final ReplayingDecoderByteBuf EMPTY_BUFFER;
    private static final Signal REPLAY = ReplayingDecoder.REPLAY;
    private ByteBuf buffer;
    private SwappedByteBuf swapped;
    private boolean terminated;

    static {
        ReplayingDecoderByteBuf replayingDecoderByteBuf = new ReplayingDecoderByteBuf(Unpooled.EMPTY_BUFFER);
        EMPTY_BUFFER = replayingDecoderByteBuf;
        replayingDecoderByteBuf.terminate();
    }

    public ReplayingDecoderByteBuf(ByteBuf byteBuf) {
        setCumulation(byteBuf);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    private void checkIndex(int i, int i2) throws Signal {
        if (i + i2 > this.buffer.writerIndex()) {
            throw REPLAY;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    private void checkReadableBytes(int i) throws Signal {
        if (this.buffer.readableBytes() < i) {
            throw REPLAY;
        }
    }

    private static UnsupportedOperationException reject() {
        return new UnsupportedOperationException("not a replayable operation");
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBufAllocator alloc() {
        return this.buffer.alloc();
    }

    @Override // io.netty.buffer.ByteBuf
    public byte[] array() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public int arrayOffset() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf asReadOnly() {
        return Unpooled.unmodifiableBuffer(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int bytesBefore(int i, int i2, byte b) throws Signal {
        int iWriterIndex = this.buffer.writerIndex();
        if (i >= iWriterIndex) {
            throw REPLAY;
        }
        int i3 = iWriterIndex - i2;
        ByteBuf byteBuf = this.buffer;
        if (i <= i3) {
            return byteBuf.bytesBefore(i, i2, b);
        }
        int iBytesBefore = byteBuf.bytesBefore(i, iWriterIndex - i, b);
        if (iBytesBefore >= 0) {
            return iBytesBefore;
        }
        throw REPLAY;
    }

    @Override // io.netty.buffer.ByteBuf
    public int capacity() {
        if (this.terminated) {
            return this.buffer.capacity();
        }
        return Integer.MAX_VALUE;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf clear() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf, java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((ByteBuf) obj);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy(int i, int i2) throws Signal {
        checkIndex(i, i2);
        return this.buffer.copy(i, i2);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf discardReadBytes() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf discardSomeReadBytes() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf duplicate() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf ensureWritable(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean equals(Object obj) {
        return this == obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int forEachByte(int i, int i2, ByteProcessor byteProcessor) throws Signal {
        int iWriterIndex = this.buffer.writerIndex();
        if (i >= iWriterIndex) {
            throw REPLAY;
        }
        int i3 = iWriterIndex - i2;
        ByteBuf byteBuf = this.buffer;
        if (i <= i3) {
            return byteBuf.forEachByte(i, i2, byteProcessor);
        }
        int iForEachByte = byteBuf.forEachByte(i, iWriterIndex - i, byteProcessor);
        if (iForEachByte >= 0) {
            return iForEachByte;
        }
        throw REPLAY;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int forEachByteDesc(int i, int i2, ByteProcessor byteProcessor) throws Signal {
        if (i + i2 <= this.buffer.writerIndex()) {
            return this.buffer.forEachByteDesc(i, i2, byteProcessor);
        }
        throw REPLAY;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public boolean getBoolean(int i) throws Signal {
        checkIndex(i, 1);
        return this.buffer.getBoolean(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public byte getByte(int i) throws Signal {
        checkIndex(i, 1);
        return this.buffer.getByte(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i, byte[] bArr) throws Signal {
        checkIndex(i, bArr.length);
        this.buffer.getBytes(i, bArr);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public char getChar(int i) throws Signal {
        checkIndex(i, 2);
        return this.buffer.getChar(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public CharSequence getCharSequence(int i, int i2, Charset charset) throws Signal {
        checkIndex(i, i2);
        return this.buffer.getCharSequence(i, i2, charset);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public double getDouble(int i) throws Signal {
        checkIndex(i, 8);
        return this.buffer.getDouble(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public float getFloat(int i) throws Signal {
        checkIndex(i, 4);
        return this.buffer.getFloat(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int getInt(int i) throws Signal {
        checkIndex(i, 4);
        return this.buffer.getInt(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int getIntLE(int i) throws Signal {
        checkIndex(i, 4);
        return this.buffer.getIntLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public long getLong(int i) throws Signal {
        checkIndex(i, 8);
        return this.buffer.getLong(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public long getLongLE(int i) throws Signal {
        checkIndex(i, 8);
        return this.buffer.getLongLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int getMedium(int i) throws Signal {
        checkIndex(i, 3);
        return this.buffer.getMedium(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int getMediumLE(int i) throws Signal {
        checkIndex(i, 3);
        return this.buffer.getMediumLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public short getShort(int i) throws Signal {
        checkIndex(i, 2);
        return this.buffer.getShort(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public short getShortLE(int i) throws Signal {
        checkIndex(i, 2);
        return this.buffer.getShortLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public short getUnsignedByte(int i) throws Signal {
        checkIndex(i, 1);
        return this.buffer.getUnsignedByte(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public long getUnsignedInt(int i) throws Signal {
        checkIndex(i, 4);
        return this.buffer.getUnsignedInt(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public long getUnsignedIntLE(int i) throws Signal {
        checkIndex(i, 4);
        return this.buffer.getUnsignedIntLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedMedium(int i) throws Signal {
        checkIndex(i, 3);
        return this.buffer.getUnsignedMedium(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedMediumLE(int i) throws Signal {
        checkIndex(i, 3);
        return this.buffer.getUnsignedMediumLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedShort(int i) throws Signal {
        checkIndex(i, 2);
        return this.buffer.getUnsignedShort(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedShortLE(int i) throws Signal {
        checkIndex(i, 2);
        return this.buffer.getUnsignedShortLE(i);
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasArray() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public int hashCode() {
        throw reject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int indexOf(int i, int i2, byte b) throws Signal {
        if (i == i2) {
            return -1;
        }
        if (Math.max(i, i2) <= this.buffer.writerIndex()) {
            return this.buffer.indexOf(i, i2, b);
        }
        throw REPLAY;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer internalNioBuffer(int i, int i2) throws Signal {
        checkIndex(i, i2);
        return this.buffer.internalNioBuffer(i, i2);
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isDirect() {
        return this.buffer.isDirect();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isReadOnly() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isReadable() {
        return !this.terminated || this.buffer.isReadable();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isWritable() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf markReaderIndex() {
        this.buffer.markReaderIndex();
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf markWriterIndex() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int maxCapacity() {
        return capacity();
    }

    @Override // io.netty.buffer.ByteBuf
    public int maxWritableBytes() {
        return 0;
    }

    @Override // io.netty.buffer.ByteBuf
    public long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i, int i2) throws Signal {
        checkIndex(i, i2);
        return this.buffer.nioBuffer(i, i2);
    }

    @Override // io.netty.buffer.ByteBuf
    public int nioBufferCount() {
        return this.buffer.nioBufferCount();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers(int i, int i2) throws Signal {
        checkIndex(i, i2);
        return this.buffer.nioBuffers(i, i2);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf order(ByteOrder byteOrder) {
        if (ObjectUtil.checkNotNull(byteOrder, "endianness") == order()) {
            return this;
        }
        SwappedByteBuf swappedByteBuf = this.swapped;
        if (swappedByteBuf != null) {
            return swappedByteBuf;
        }
        SwappedByteBuf swappedByteBuf2 = new SwappedByteBuf(this);
        this.swapped = swappedByteBuf2;
        return swappedByteBuf2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public boolean readBoolean() throws Signal {
        checkReadableBytes(1);
        return this.buffer.readBoolean();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public byte readByte() throws Signal {
        checkReadableBytes(1);
        return this.buffer.readByte();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuf byteBuf) throws Signal {
        checkReadableBytes(byteBuf.writableBytes());
        this.buffer.readBytes(byteBuf);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public char readChar() throws Signal {
        checkReadableBytes(2);
        return this.buffer.readChar();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public CharSequence readCharSequence(int i, Charset charset) throws Signal {
        checkReadableBytes(i);
        return this.buffer.readCharSequence(i, charset);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public double readDouble() throws Signal {
        checkReadableBytes(8);
        return this.buffer.readDouble();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public float readFloat() throws Signal {
        checkReadableBytes(4);
        return this.buffer.readFloat();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int readInt() throws Signal {
        checkReadableBytes(4);
        return this.buffer.readInt();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int readIntLE() throws Signal {
        checkReadableBytes(4);
        return this.buffer.readIntLE();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public long readLong() throws Signal {
        checkReadableBytes(8);
        return this.buffer.readLong();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public long readLongLE() throws Signal {
        checkReadableBytes(8);
        return this.buffer.readLongLE();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int readMedium() throws Signal {
        checkReadableBytes(3);
        return this.buffer.readMedium();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int readMediumLE() throws Signal {
        checkReadableBytes(3);
        return this.buffer.readMediumLE();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readRetainedSlice(int i) throws Signal {
        checkReadableBytes(i);
        return this.buffer.readRetainedSlice(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public short readShort() throws Signal {
        checkReadableBytes(2);
        return this.buffer.readShort();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public short readShortLE() throws Signal {
        checkReadableBytes(2);
        return this.buffer.readShortLE();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readSlice(int i) throws Signal {
        checkReadableBytes(i);
        return this.buffer.readSlice(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public short readUnsignedByte() throws Signal {
        checkReadableBytes(1);
        return this.buffer.readUnsignedByte();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public long readUnsignedInt() throws Signal {
        checkReadableBytes(4);
        return this.buffer.readUnsignedInt();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public long readUnsignedIntLE() throws Signal {
        checkReadableBytes(4);
        return this.buffer.readUnsignedIntLE();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedMedium() throws Signal {
        checkReadableBytes(3);
        return this.buffer.readUnsignedMedium();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedMediumLE() throws Signal {
        checkReadableBytes(3);
        return this.buffer.readUnsignedMediumLE();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedShort() throws Signal {
        checkReadableBytes(2);
        return this.buffer.readUnsignedShort();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedShortLE() throws Signal {
        checkReadableBytes(2);
        return this.buffer.readUnsignedShortLE();
    }

    @Override // io.netty.buffer.ByteBuf
    public int readableBytes() {
        boolean z = this.terminated;
        ByteBuf byteBuf = this.buffer;
        return z ? byteBuf.readableBytes() : Integer.MAX_VALUE - byteBuf.readerIndex();
    }

    @Override // io.netty.buffer.ByteBuf
    public int readerIndex() {
        return this.buffer.readerIndex();
    }

    public int refCnt() {
        return this.buffer.refCnt();
    }

    public boolean release() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf resetReaderIndex() {
        this.buffer.resetReaderIndex();
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf resetWriterIndex() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo9retain() {
        return retain();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf retainedDuplicate() {
        throw reject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice(int i, int i2) throws Signal {
        checkIndex(i, i2);
        return this.buffer.slice(i, i2);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBoolean(int i, boolean z) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i, byte[] bArr, int i2, int i3) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setChar(int i, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setCharSequence(int i, CharSequence charSequence, Charset charset) {
        throw reject();
    }

    public void setCumulation(ByteBuf byteBuf) {
        this.buffer = byteBuf;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setDouble(int i, double d) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setFloat(int i, float f) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setIndex(int i, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setIntLE(int i, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i, long j) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setLongLE(int i, long j) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setMediumLE(int i, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setShortLE(int i, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setZero(int i, int i2) {
        throw reject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf skipBytes(int i) throws Signal {
        checkReadableBytes(i);
        this.buffer.skipBytes(i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf slice(int i, int i2) throws Signal {
        checkIndex(i, i2);
        return this.buffer.slice(i, i2);
    }

    public void terminate() {
        this.terminated = true;
    }

    @Override // io.netty.buffer.ByteBuf
    public String toString() {
        return StringUtil.simpleClassName(this) + "(ridx=" + readerIndex() + ", widx=" + writerIndex() + ')';
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf touch() {
        this.buffer.touch();
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf unwrap() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int writableBytes() {
        return 0;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBoolean(boolean z) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeByte(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(byte[] bArr, int i, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeChar(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeCharSequence(CharSequence charSequence, Charset charset) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeDouble(double d) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeFloat(float f) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeInt(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeIntLE(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeLong(long j) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeLongLE(long j) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeMedium(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeMediumLE(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeShort(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeShortLE(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeZero(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int writerIndex() {
        return this.buffer.writerIndex();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isWritable(int i) {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public int ensureWritable(int i, boolean z) {
        throw reject();
    }

    public boolean release(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo10retain(int i) {
        return retain(i);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i, byte[] bArr) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(byte[] bArr) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf retain() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i, ByteBuffer byteBuffer) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo12touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuffer byteBuffer) {
        throw reject();
    }

    public ReplayingDecoderByteBuf() {
    }

    @Override // io.netty.buffer.ByteBuf
    public int compareTo(ByteBuf byteBuf) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readerIndex(int i) {
        this.buffer.readerIndex(i);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf retain(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo11touch() {
        return touch();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuf byteBuf, int i, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writerIndex(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i, ByteBuf byteBuf, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf touch(Object obj) {
        this.buffer.touch(obj);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuf byteBuf, int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i, ByteBuf byteBuf) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuf byteBuf) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy() {
        throw reject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i, byte[] bArr, int i2, int i3) throws Signal {
        checkIndex(i, i3);
        this.buffer.getBytes(i, bArr, i2, i3);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i, InputStream inputStream, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf slice() {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeBytes(InputStream inputStream, int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i, ScatteringByteChannel scatteringByteChannel, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeBytes(ScatteringByteChannel scatteringByteChannel, int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i, ByteBuffer byteBuffer) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int setBytes(int i, FileChannel fileChannel, long j, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeBytes(FileChannel fileChannel, long j, int i) {
        throw reject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i, ByteBuf byteBuf, int i2, int i3) throws Signal {
        checkIndex(i, i3);
        this.buffer.getBytes(i, byteBuf, i2, i3);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(byte[] bArr) throws Signal {
        checkReadableBytes(bArr.length);
        this.buffer.readBytes(bArr);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i, ByteBuf byteBuf, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i, ByteBuf byteBuf) {
        throw reject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuf byteBuf, int i, int i2) throws Signal {
        checkReadableBytes(i2);
        this.buffer.readBytes(byteBuf, i, i2);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i, GatheringByteChannel gatheringByteChannel, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isReadable(int i) {
        return !this.terminated || this.buffer.isReadable(i);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getBytes(int i, FileChannel fileChannel, long j, int i2) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuf byteBuf, int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i, OutputStream outputStream, int i2) {
        throw reject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(byte[] bArr, int i, int i2) throws Signal {
        checkReadableBytes(i2);
        this.buffer.readBytes(bArr, i, i2);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int forEachByteDesc(ByteProcessor byteProcessor) {
        if (this.terminated) {
            return this.buffer.forEachByteDesc(byteProcessor);
        }
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int readBytes(GatheringByteChannel gatheringByteChannel, int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int readBytes(FileChannel fileChannel, long j, int i) {
        throw reject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(int i) throws Signal {
        checkReadableBytes(i);
        return this.buffer.readBytes(i);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteOrder order() {
        return this.buffer.order();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(OutputStream outputStream, int i) {
        throw reject();
    }

    @Override // io.netty.buffer.ByteBuf
    public int bytesBefore(int i, byte b) {
        return bytesBefore(this.buffer.readerIndex(), i, b);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int forEachByte(ByteProcessor byteProcessor) throws Signal {
        int iForEachByte = this.buffer.forEachByte(byteProcessor);
        if (iForEachByte >= 0) {
            return iForEachByte;
        }
        throw REPLAY;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public int bytesBefore(byte b) throws Signal {
        int iBytesBefore = this.buffer.bytesBefore(b);
        if (iBytesBefore >= 0) {
            return iBytesBefore;
        }
        throw REPLAY;
    }

    @Override // io.netty.buffer.ByteBuf
    public String toString(Charset charset) {
        throw reject();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.Signal */
    @Override // io.netty.buffer.ByteBuf
    public String toString(int i, int i2, Charset charset) throws Signal {
        checkIndex(i, i2);
        return this.buffer.toString(i, i2, charset);
    }
}
