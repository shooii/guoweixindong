package io.netty.buffer;

import defpackage.j0;
import defpackage.p71;
import defpackage.qh0;
import defpackage.uk5;
import io.netty.util.ByteProcessor;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.RecyclableArrayList;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CompositeByteBuf extends AbstractReferenceCountedByteBuf implements Iterable<ByteBuf> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final ByteBufAllocator alloc;
    private int componentCount;
    private CompositeByteBuf$Component[] components;
    private final boolean direct;
    private boolean freed;
    private CompositeByteBuf$Component lastAccessed;
    private final int maxNumComponents;
    private static final ByteBuffer EMPTY_NIO_BUFFER = Unpooled.EMPTY_BUFFER.nioBuffer();
    private static final Iterator<ByteBuf> EMPTY_ITERATOR = Collections.EMPTY_LIST.iterator();
    static final CompositeByteBuf$ByteWrapper<byte[]> BYTE_ARRAY_WRAPPER = new CompositeByteBuf$1();
    static final CompositeByteBuf$ByteWrapper<ByteBuffer> BYTE_BUFFER_WRAPPER = new CompositeByteBuf$2();

    private CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i, int i2) {
        super(Integer.MAX_VALUE);
        this.alloc = (ByteBufAllocator) ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
        if (i < 1) {
            ym5.a("maxNumComponents: ", i, " (expected: >= 1)");
            throw null;
        }
        this.direct = z;
        this.maxNumComponents = i;
        this.components = newCompArray(i2, i);
    }

    public static /* synthetic */ CompositeByteBuf$Component[] access$200(CompositeByteBuf compositeByteBuf) {
        return compositeByteBuf.components;
    }

    private void addComp(int i, CompositeByteBuf$Component compositeByteBuf$Component) {
        shiftComps(i, 1);
        this.components[i] = compositeByteBuf$Component;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int addComponent0(boolean z, int i, ByteBuf byteBuf) {
        boolean z2 = false;
        try {
            checkComponentIndex(i);
            CompositeByteBuf$Component compositeByteBuf$ComponentNewComponent = newComponent(ensureAccessible(byteBuf), 0);
            int length = compositeByteBuf$ComponentNewComponent.length();
            checkForOverflow(capacity(), length);
            addComp(i, compositeByteBuf$ComponentNewComponent);
            z2 = true;
            if (length > 0 && i < this.componentCount - 1) {
                updateComponentOffsets(i);
            } else if (i > 0) {
                compositeByteBuf$ComponentNewComponent.reposition(this.components[i - 1].endOffset);
            }
            if (z) {
                this.writerIndex += length;
            }
            return i;
        } catch (Throwable th) {
            if (!z2) {
                byteBuf.release();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CompositeByteBuf addComponents(boolean z, int i, Iterable<ByteBuf> iterable) {
        ByteBuf byteBuf;
        if (iterable instanceof ByteBuf) {
            return addComponent(z, i, (ByteBuf) iterable);
        }
        ObjectUtil.checkNotNull(iterable, "buffers");
        Iterator it = iterable.iterator();
        try {
            checkComponentIndex(i);
            while (it.hasNext() && (byteBuf = (ByteBuf) it.next()) != null) {
                i = Math.min(addComponent0(z, i, byteBuf) + 1, this.componentCount);
            }
            while (it.hasNext()) {
                ReferenceCountUtil.safeRelease(it.next());
            }
            consolidateIfNeeded();
            return this;
        } catch (Throwable th) {
            while (it.hasNext()) {
                ReferenceCountUtil.safeRelease(it.next());
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CompositeByteBuf addComponents0(boolean z, int i, ByteBuf[] byteBufArr, int i2) {
        ByteBuf byteBuf;
        int length = byteBufArr.length;
        int i3 = length - i2;
        int iCapacity = capacity();
        int i4 = 0;
        for (int i5 = i2; i5 < byteBufArr.length && (byteBuf = byteBufArr[i5]) != null; i5++) {
            i4 += byteBuf.readableBytes();
            checkForOverflow(iCapacity, i4);
        }
        int i6 = Integer.MAX_VALUE;
        try {
            checkComponentIndex(i);
            shiftComps(i, i3);
            int i7 = i > 0 ? this.components[i - 1].endOffset : 0;
            i6 = i;
            while (i2 < length) {
                ByteBuf byteBuf2 = byteBufArr[i2];
                if (byteBuf2 == null) {
                    break;
                }
                CompositeByteBuf$Component compositeByteBuf$ComponentNewComponent = newComponent(ensureAccessible(byteBuf2), i7);
                this.components[i6] = compositeByteBuf$ComponentNewComponent;
                i7 = compositeByteBuf$ComponentNewComponent.endOffset;
                i2++;
                i6++;
            }
            if (i6 < this.componentCount) {
                int i8 = i3 + i;
                if (i6 < i8) {
                    removeCompRange(i6, i8);
                    while (i2 < length) {
                        ReferenceCountUtil.safeRelease(byteBufArr[i2]);
                        i2++;
                    }
                }
                updateComponentOffsets(i6);
            }
            if (z && i6 > i && i6 <= this.componentCount) {
                int i9 = this.writerIndex;
                CompositeByteBuf$Component[] compositeByteBuf$ComponentArr = this.components;
                this.writerIndex = i9 + (compositeByteBuf$ComponentArr[i6 - 1].endOffset - compositeByteBuf$ComponentArr[i].offset);
            }
            return this;
        } catch (Throwable th) {
            if (i6 < this.componentCount) {
                int i10 = i3 + i;
                if (i6 < i10) {
                    removeCompRange(i6, i10);
                    while (i2 < length) {
                        ReferenceCountUtil.safeRelease(byteBufArr[i2]);
                        i2++;
                    }
                }
                updateComponentOffsets(i6);
            }
            if (z && i6 > i && i6 <= this.componentCount) {
                int i11 = this.writerIndex;
                CompositeByteBuf$Component[] compositeByteBuf$ComponentArr2 = this.components;
                this.writerIndex = i11 + (compositeByteBuf$ComponentArr2[i6 - 1].endOffset - compositeByteBuf$ComponentArr2[i].offset);
            }
            throw th;
        }
    }

    private ByteBuf allocBuffer(int i) {
        boolean z = this.direct;
        ByteBufAllocator byteBufAllocatorAlloc = alloc();
        return z ? byteBufAllocatorAlloc.directBuffer(i) : byteBufAllocatorAlloc.heapBuffer(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    private void checkComponentIndex(int i, int i2) throws IllegalReferenceCountException {
        ensureAccessible();
        if (i < 0 || i + i2 > this.componentCount) {
            j0.a("cIndex: %d, numComponents: %d (expected: cIndex >= 0 && cIndex + numComponents <= totalNumComponents(%d))", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(this.componentCount)});
        }
    }

    private static void checkForOverflow(int i, int i2) {
        if (i + i2 >= 0) {
            return;
        }
        qh0.a("Can't increase by ", i2, " as capacity(", i, ") would overflow 2147483647");
    }

    private void clearComps() {
        removeCompRange(0, this.componentCount);
    }

    private void consolidate0(int i, int i2) {
        if (i2 <= 1) {
            return;
        }
        int i3 = i + i2;
        ByteBuf byteBufAllocBuffer = allocBuffer(this.components[i3 - 1].endOffset - (i != 0 ? this.components[i].offset : 0));
        for (int i4 = i; i4 < i3; i4++) {
            this.components[i4].transferTo(byteBufAllocBuffer);
        }
        this.lastAccessed = null;
        removeCompRange(i + 1, i3);
        this.components[i] = newComponent(byteBufAllocBuffer, 0);
        if (i == 0 && i2 == this.componentCount) {
            return;
        }
        updateComponentOffsets(i);
    }

    private void consolidateIfNeeded() {
        int i = this.componentCount;
        if (i > this.maxNumComponents) {
            consolidate0(0, i);
        }
    }

    private void copyTo(int i, int i2, int i3, ByteBuf byteBuf) {
        int i4 = 0;
        while (i2 > 0) {
            CompositeByteBuf$Component compositeByteBuf$Component = this.components[i3];
            int iMin = Math.min(i2, compositeByteBuf$Component.endOffset - i);
            compositeByteBuf$Component.buf.getBytes(compositeByteBuf$Component.idx(i), byteBuf, i4, iMin);
            i += iMin;
            i4 += iMin;
            i2 -= iMin;
            i3++;
        }
        byteBuf.writerIndex(byteBuf.capacity());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    private static ByteBuf ensureAccessible(ByteBuf byteBuf) throws IllegalReferenceCountException {
        if (!AbstractByteBuf.checkAccessible || byteBuf.isAccessible()) {
            return byteBuf;
        }
        throw new IllegalReferenceCountException(0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    private CompositeByteBuf$Component findComponent(int i) throws IllegalReferenceCountException {
        CompositeByteBuf$Component compositeByteBuf$Component = this.lastAccessed;
        if (compositeByteBuf$Component == null || i < compositeByteBuf$Component.offset || i >= compositeByteBuf$Component.endOffset) {
            checkIndex(i);
            return findIt(i);
        }
        ensureAccessible();
        return compositeByteBuf$Component;
    }

    private CompositeByteBuf$Component findComponent0(int i) {
        CompositeByteBuf$Component compositeByteBuf$Component = this.lastAccessed;
        return (compositeByteBuf$Component == null || i < compositeByteBuf$Component.offset || i >= compositeByteBuf$Component.endOffset) ? findIt(i) : compositeByteBuf$Component;
    }

    private CompositeByteBuf$Component findIt(int i) {
        int i2 = this.componentCount;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            CompositeByteBuf$Component compositeByteBuf$Component = this.components[i4];
            if (compositeByteBuf$Component == null) {
                uk5.a("No component found for offset. Composite buffer layout might be outdated, e.g. from a discardReadBytes call.");
                return null;
            }
            if (i >= compositeByteBuf$Component.endOffset) {
                i3 = i4 + 1;
            } else {
                if (i >= compositeByteBuf$Component.offset) {
                    this.lastAccessed = compositeByteBuf$Component;
                    return compositeByteBuf$Component;
                }
                i2 = i4 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    private static CompositeByteBuf$Component[] newCompArray(int i, int i2) {
        return new CompositeByteBuf$Component[Math.max(i, Math.min(16, i2))];
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    private CompositeByteBuf$Component newComponent(ByteBuf byteBuf, int i) {
        int i2;
        int iIdx;
        ByteBuf byteBuf2;
        int i3 = byteBuf.readerIndex();
        int i4 = byteBuf.readableBytes();
        ByteBuf byteBufUnwrap = byteBuf;
        while (true) {
            if (!(byteBufUnwrap instanceof WrappedByteBuf) && !(byteBufUnwrap instanceof SwappedByteBuf)) {
                break;
            }
            int i5 = i;
            byteBufUnwrap = byteBufUnwrap.unwrap();
            i = i5;
        }
        if (!(byteBufUnwrap instanceof AbstractUnpooledSlicedByteBuf)) {
            if (byteBufUnwrap instanceof PooledSlicedByteBuf) {
                iIdx = ((PooledSlicedByteBuf) byteBufUnwrap).adjustment + i3;
                byteBufUnwrap = byteBufUnwrap.unwrap();
            } else {
                if ((byteBufUnwrap instanceof DuplicatedByteBuf) || (byteBufUnwrap instanceof PooledDuplicatedByteBuf)) {
                    byteBufUnwrap = byteBufUnwrap.unwrap();
                }
                i2 = i3;
            }
            if (byteBuf.capacity() == i4) {
                byteBuf2 = byteBuf;
            } else {
                byteBuf2 = null;
            }
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            return new CompositeByteBuf$Component(byteBuf.order(byteOrder), i3, byteBufUnwrap.order(byteOrder), i2, i, i4, byteBuf2);
        }
        iIdx = ((AbstractUnpooledSlicedByteBuf) byteBufUnwrap).idx(0) + i3;
        byteBufUnwrap = byteBufUnwrap.unwrap();
        i2 = iIdx;
        if (byteBuf.capacity() == i4) {
            byteBuf2 = byteBuf;
        } else {
            byteBuf2 = null;
        }
        ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
        return new CompositeByteBuf$Component(byteBuf.order(byteOrder2), i3, byteBufUnwrap.order(byteOrder2), i2, i, i4, byteBuf2);
    }

    private void removeComp(int i) {
        removeCompRange(i, i + 1);
    }

    private void removeCompRange(int i, int i2) {
        if (i >= i2) {
            return;
        }
        int i3 = this.componentCount;
        if (i2 < i3) {
            CompositeByteBuf$Component[] compositeByteBuf$ComponentArr = this.components;
            System.arraycopy(compositeByteBuf$ComponentArr, i2, compositeByteBuf$ComponentArr, i, i3 - i2);
        }
        int i4 = (i3 - i2) + i;
        for (int i5 = i4; i5 < i3; i5++) {
            this.components[i5] = null;
        }
        this.componentCount = i4;
    }

    private void shiftComps(int i, int i2) {
        CompositeByteBuf$Component[] compositeByteBuf$ComponentArr;
        int i3 = this.componentCount;
        int i4 = i3 + i2;
        CompositeByteBuf$Component[] compositeByteBuf$ComponentArr2 = this.components;
        if (i4 > compositeByteBuf$ComponentArr2.length) {
            int iMax = Math.max((i3 >> 1) + i3, i4);
            if (i == i3) {
                compositeByteBuf$ComponentArr = (CompositeByteBuf$Component[]) Arrays.copyOf(this.components, iMax, CompositeByteBuf$Component[].class);
            } else {
                CompositeByteBuf$Component[] compositeByteBuf$ComponentArr3 = new CompositeByteBuf$Component[iMax];
                if (i > 0) {
                    System.arraycopy(this.components, 0, compositeByteBuf$ComponentArr3, 0, i);
                }
                if (i < i3) {
                    System.arraycopy(this.components, i, compositeByteBuf$ComponentArr3, i2 + i, i3 - i);
                }
                compositeByteBuf$ComponentArr = compositeByteBuf$ComponentArr3;
            }
            this.components = compositeByteBuf$ComponentArr;
        } else if (i < i3) {
            System.arraycopy(compositeByteBuf$ComponentArr2, i, compositeByteBuf$ComponentArr2, i2 + i, i3 - i);
        }
        this.componentCount = i4;
    }

    private int toComponentIndex0(int i) {
        int i2 = this.componentCount;
        int i3 = 0;
        if (i == 0) {
            for (int i4 = 0; i4 < i2; i4++) {
                if (this.components[i4].endOffset > 0) {
                    return i4;
                }
            }
        }
        if (i2 <= 2) {
            return (i2 == 1 || i < this.components[0].endOffset) ? 0 : 1;
        }
        while (i3 <= i2) {
            int i5 = (i3 + i2) >>> 1;
            CompositeByteBuf$Component compositeByteBuf$Component = this.components[i5];
            if (i >= compositeByteBuf$Component.endOffset) {
                i3 = i5 + 1;
            } else {
                if (i >= compositeByteBuf$Component.offset) {
                    return i5;
                }
                i2 = i5 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    private void updateComponentOffsets(int i) {
        int i2 = this.componentCount;
        if (i2 <= i) {
            return;
        }
        int i3 = i > 0 ? this.components[i - 1].endOffset : 0;
        while (i < i2) {
            CompositeByteBuf$Component compositeByteBuf$Component = this.components[i];
            compositeByteBuf$Component.reposition(i3);
            i3 = compositeByteBuf$Component.endOffset;
            i++;
        }
    }

    public byte _getByte(int i) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        return compositeByteBuf$ComponentFindComponent0.buf.getByte(compositeByteBuf$ComponentFindComponent0.idx(i));
    }

    public int _getInt(int i) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 4 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            return compositeByteBuf$ComponentFindComponent0.buf.getInt(compositeByteBuf$ComponentFindComponent0.idx(i));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getShort(i + 2) & 65535) | ((_getShort(i) & 65535) << 16);
        }
        return ((_getShort(i + 2) & 65535) << 16) | (_getShort(i) & 65535);
    }

    public int _getIntLE(int i) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 4 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            return compositeByteBuf$ComponentFindComponent0.buf.getIntLE(compositeByteBuf$ComponentFindComponent0.idx(i));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getShortLE(i + 2) & 65535) << 16) | (_getShortLE(i) & 65535);
        }
        return (_getShortLE(i + 2) & 65535) | ((_getShortLE(i) & 65535) << 16);
    }

    public long _getLong(int i) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 8 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            return compositeByteBuf$ComponentFindComponent0.buf.getLong(compositeByteBuf$ComponentFindComponent0.idx(i));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (((long) _getInt(i + 4)) & 4294967295L) | ((((long) _getInt(i)) & 4294967295L) << 32);
        }
        return ((((long) _getInt(i + 4)) & 4294967295L) << 32) | (((long) _getInt(i)) & 4294967295L);
    }

    public long _getLongLE(int i) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 8 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            return compositeByteBuf$ComponentFindComponent0.buf.getLongLE(compositeByteBuf$ComponentFindComponent0.idx(i));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((((long) _getIntLE(i + 4)) & 4294967295L) << 32) | (((long) _getIntLE(i)) & 4294967295L);
        }
        return (((long) _getIntLE(i + 4)) & 4294967295L) | ((((long) _getIntLE(i)) & 4294967295L) << 32);
    }

    public short _getShort(int i) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 2 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            return compositeByteBuf$ComponentFindComponent0.buf.getShort(compositeByteBuf$ComponentFindComponent0.idx(i));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) ((_getByte(i + 1) & 255) | ((_getByte(i) & 255) << 8));
        }
        return (short) (((_getByte(i + 1) & 255) << 8) | (_getByte(i) & 255));
    }

    public short _getShortLE(int i) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 2 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            return compositeByteBuf$ComponentFindComponent0.buf.getShortLE(compositeByteBuf$ComponentFindComponent0.idx(i));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) (((_getByte(i + 1) & 255) << 8) | (_getByte(i) & 255));
        }
        return (short) ((_getByte(i + 1) & 255) | ((_getByte(i) & 255) << 8));
    }

    public int _getUnsignedMedium(int i) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 3 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            return compositeByteBuf$ComponentFindComponent0.buf.getUnsignedMedium(compositeByteBuf$ComponentFindComponent0.idx(i));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (_getByte(i + 2) & 255) | ((_getShort(i) & 65535) << 8);
        }
        return ((_getByte(i + 2) & 255) << 16) | (_getShort(i) & 65535);
    }

    public int _getUnsignedMediumLE(int i) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 3 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            return compositeByteBuf$ComponentFindComponent0.buf.getUnsignedMediumLE(compositeByteBuf$ComponentFindComponent0.idx(i));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((_getByte(i + 2) & 255) << 16) | (_getShortLE(i) & 65535);
        }
        return (_getByte(i + 2) & 255) | ((_getShortLE(i) & 65535) << 8);
    }

    public void _setByte(int i, int i2) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        compositeByteBuf$ComponentFindComponent0.buf.setByte(compositeByteBuf$ComponentFindComponent0.idx(i), i2);
    }

    public void _setInt(int i, int i2) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 4 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            compositeByteBuf$ComponentFindComponent0.buf.setInt(compositeByteBuf$ComponentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i, (short) (i2 >>> 16));
            _setShort(i + 2, (short) i2);
        } else {
            _setShort(i, (short) i2);
            _setShort(i + 2, (short) (i2 >>> 16));
        }
    }

    public void _setIntLE(int i, int i2) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 4 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            compositeByteBuf$ComponentFindComponent0.buf.setIntLE(compositeByteBuf$ComponentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i, (short) i2);
            _setShortLE(i + 2, (short) (i2 >>> 16));
        } else {
            _setShortLE(i, (short) (i2 >>> 16));
            _setShortLE(i + 2, (short) i2);
        }
    }

    public void _setLong(int i, long j) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 8 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            compositeByteBuf$ComponentFindComponent0.buf.setLong(compositeByteBuf$ComponentFindComponent0.idx(i), j);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setInt(i, (int) (j >>> 32));
            _setInt(i + 4, (int) j);
        } else {
            _setInt(i, (int) j);
            _setInt(i + 4, (int) (j >>> 32));
        }
    }

    public void _setLongLE(int i, long j) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 8 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            compositeByteBuf$ComponentFindComponent0.buf.setLongLE(compositeByteBuf$ComponentFindComponent0.idx(i), j);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setIntLE(i, (int) j);
            _setIntLE(i + 4, (int) (j >>> 32));
        } else {
            _setIntLE(i, (int) (j >>> 32));
            _setIntLE(i + 4, (int) j);
        }
    }

    public void _setMedium(int i, int i2) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 3 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            compositeByteBuf$ComponentFindComponent0.buf.setMedium(compositeByteBuf$ComponentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShort(i, (short) (i2 >> 8));
            _setByte(i + 2, (byte) i2);
        } else {
            _setShort(i, (short) i2);
            _setByte(i + 2, (byte) (i2 >>> 16));
        }
    }

    public void _setMediumLE(int i, int i2) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 3 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            compositeByteBuf$ComponentFindComponent0.buf.setMediumLE(compositeByteBuf$ComponentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setShortLE(i, (short) i2);
            _setByte(i + 2, (byte) (i2 >>> 16));
        } else {
            _setShortLE(i, (short) (i2 >> 8));
            _setByte(i + 2, (byte) i2);
        }
    }

    public void _setShort(int i, int i2) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 2 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            compositeByteBuf$ComponentFindComponent0.buf.setShort(compositeByteBuf$ComponentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i, (byte) (i2 >>> 8));
            _setByte(i + 1, (byte) i2);
        } else {
            _setByte(i, (byte) i2);
            _setByte(i + 1, (byte) (i2 >>> 8));
        }
    }

    public void _setShortLE(int i, int i2) {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent0 = findComponent0(i);
        if (i + 2 <= compositeByteBuf$ComponentFindComponent0.endOffset) {
            compositeByteBuf$ComponentFindComponent0.buf.setShortLE(compositeByteBuf$ComponentFindComponent0.idx(i), i2);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            _setByte(i, (byte) i2);
            _setByte(i + 1, (byte) (i2 >>> 8));
        } else {
            _setByte(i, (byte) (i2 >>> 8));
            _setByte(i + 1, (byte) i2);
        }
    }

    public CompositeByteBuf addComponent(boolean z, int i, ByteBuf byteBuf) {
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        addComponent0(z, i, byteBuf);
        consolidateIfNeeded();
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v4, types: [io.netty.buffer.AbstractByteBuf, io.netty.buffer.CompositeByteBuf] */
    public CompositeByteBuf addFlattenedComponents(boolean z, ByteBuf byteBuf) throws IllegalReferenceCountException {
        int i;
        ObjectUtil.checkNotNull(byteBuf, "buffer");
        int i2 = byteBuf.readerIndex();
        int iWriterIndex = byteBuf.writerIndex();
        if (i2 == iWriterIndex) {
            byteBuf.release();
            return this;
        }
        if (!(byteBuf instanceof CompositeByteBuf)) {
            addComponent0(z, this.componentCount, byteBuf);
            consolidateIfNeeded();
            return this;
        }
        ?? r5 = byteBuf instanceof WrappedCompositeByteBuf ? (CompositeByteBuf) byteBuf.unwrap() : (CompositeByteBuf) byteBuf;
        int i3 = iWriterIndex - i2;
        r5.checkIndex(i2, i3);
        CompositeByteBuf$Component[] compositeByteBuf$ComponentArr = r5.components;
        int i4 = this.componentCount;
        int i5 = this.writerIndex;
        try {
            int componentIndex0 = r5.toComponentIndex0(i2);
            int iCapacity = capacity();
            while (true) {
                CompositeByteBuf$Component compositeByteBuf$Component = compositeByteBuf$ComponentArr[componentIndex0];
                int iMax = Math.max(i2, compositeByteBuf$Component.offset);
                int iMin = Math.min(iWriterIndex, compositeByteBuf$Component.endOffset);
                int i6 = iMin - iMax;
                if (i6 > 0) {
                    i = iMin;
                    addComp(this.componentCount, new CompositeByteBuf$Component(compositeByteBuf$Component.srcBuf.retain(), compositeByteBuf$Component.srcIdx(iMax), compositeByteBuf$Component.buf, compositeByteBuf$Component.idx(iMax), iCapacity, i6, null));
                } else {
                    i = iMin;
                }
                if (iWriterIndex == i) {
                    break;
                }
                iCapacity += i6;
                componentIndex0++;
            }
            if (z) {
                this.writerIndex = i3 + i5;
            }
            consolidateIfNeeded();
            byteBuf.release();
            return this;
        } catch (Throwable th) {
            if (z) {
                this.writerIndex = i5;
            }
            for (int i7 = this.componentCount - 1; i7 >= i4; i7--) {
                this.components[i7].free();
                removeComp(i7);
            }
            throw th;
        }
    }

    public ByteBufAllocator alloc() {
        return this.alloc;
    }

    public byte[] array() {
        int i = this.componentCount;
        if (i == 0) {
            return EmptyArrays.EMPTY_BYTES;
        }
        if (i == 1) {
            return this.components[0].buf.array();
        }
        p71.a();
        return null;
    }

    public int arrayOffset() {
        int i = this.componentCount;
        if (i != 0) {
            if (i == 1) {
                CompositeByteBuf$Component compositeByteBuf$Component = this.components[0];
                return compositeByteBuf$Component.idx(compositeByteBuf$Component.buf.arrayOffset());
            }
            p71.a();
        }
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: capacity */
    public CompositeByteBuf mo14capacity(int i) throws IllegalReferenceCountException {
        checkNewCapacity(i);
        int i2 = this.componentCount;
        int iCapacity = capacity();
        if (i > iCapacity) {
            int i3 = i - iCapacity;
            addComponent0(false, i2, allocBuffer(i3).setIndex(0, i3));
            if (this.componentCount >= this.maxNumComponents) {
                consolidateIfNeeded();
                return this;
            }
        } else if (i < iCapacity) {
            this.lastAccessed = null;
            int i4 = i2 - 1;
            int i5 = iCapacity - i;
            while (i4 >= 0) {
                CompositeByteBuf$Component compositeByteBuf$Component = this.components[i4];
                int length = compositeByteBuf$Component.length();
                if (i5 < length) {
                    compositeByteBuf$Component.endOffset -= i5;
                    ByteBuf byteBufAccess$100 = CompositeByteBuf$Component.access$100(compositeByteBuf$Component);
                    if (byteBufAccess$100 == null) {
                        break;
                    }
                    CompositeByteBuf$Component.access$102(compositeByteBuf$Component, byteBufAccess$100.slice(0, compositeByteBuf$Component.length()));
                    break;
                }
                compositeByteBuf$Component.free();
                i5 -= length;
                i4--;
            }
            removeCompRange(i4 + 1, i2);
            if (readerIndex() > i) {
                setIndex0(i, i);
                return this;
            }
            if (this.writerIndex > i) {
                this.writerIndex = i;
            }
        }
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf clear() {
        return mo76clear();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    public ByteBuf component(int i) throws IllegalReferenceCountException {
        checkComponentIndex(i);
        return this.components[i].duplicate();
    }

    public ByteBuf componentAtOffset(int i) {
        return findComponent(i).duplicate();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public CompositeByteBuf consolidate() throws IllegalReferenceCountException {
        ensureAccessible();
        consolidate0(0, this.componentCount);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuf copy(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, i2);
        ByteBuf byteBufAllocBuffer = allocBuffer(i2);
        if (i2 != 0) {
            copyTo(i, i2, toComponentIndex0(i), byteBufAllocBuffer);
        }
        return byteBufAllocBuffer;
    }

    public void deallocate() {
        if (this.freed) {
            return;
        }
        this.freed = true;
        int i = this.componentCount;
        for (int i2 = 0; i2 < i; i2++) {
            this.components[i2].free();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public List<ByteBuf> decompose(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, i2);
        if (i2 == 0) {
            return Collections.EMPTY_LIST;
        }
        int componentIndex0 = toComponentIndex0(i);
        CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
        ByteBuf byteBufSlice = compositeByteBuf$Component.srcBuf.slice(compositeByteBuf$Component.srcIdx(i), Math.min(compositeByteBuf$Component.endOffset - i, i2));
        int i3 = i2 - byteBufSlice.readableBytes();
        if (i3 == 0) {
            return Collections.singletonList(byteBufSlice);
        }
        ArrayList arrayList = new ArrayList(this.componentCount - componentIndex0);
        arrayList.add(byteBufSlice);
        do {
            componentIndex0++;
            CompositeByteBuf$Component compositeByteBuf$Component2 = this.components[componentIndex0];
            ByteBuf byteBufSlice2 = compositeByteBuf$Component2.srcBuf.slice(compositeByteBuf$Component2.srcIdx(compositeByteBuf$Component2.offset), Math.min(compositeByteBuf$Component2.length(), i3));
            i3 -= byteBufSlice2.readableBytes();
            arrayList.add(byteBufSlice2);
        } while (i3 > 0);
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: discardReadBytes */
    public CompositeByteBuf mo15discardReadBytes() throws IllegalReferenceCountException {
        ensureAccessible();
        int i = readerIndex();
        if (i == 0) {
            return this;
        }
        int iWriterIndex = writerIndex();
        if (i == iWriterIndex && iWriterIndex == capacity()) {
            int i2 = this.componentCount;
            for (int i3 = 0; i3 < i2; i3++) {
                this.components[i3].free();
            }
            this.lastAccessed = null;
            clearComps();
            mo82setIndex(0, 0);
            adjustMarkers(i);
            return this;
        }
        int i4 = this.componentCount;
        CompositeByteBuf$Component compositeByteBuf$Component = null;
        int i5 = 0;
        while (i5 < i4) {
            compositeByteBuf$Component = this.components[i5];
            if (compositeByteBuf$Component.endOffset > i) {
                break;
            }
            compositeByteBuf$Component.free();
            i5++;
        }
        int i6 = i - compositeByteBuf$Component.offset;
        compositeByteBuf$Component.offset = 0;
        compositeByteBuf$Component.endOffset -= i;
        compositeByteBuf$Component.srcAdjustment += i;
        compositeByteBuf$Component.adjustment += i;
        ByteBuf byteBufAccess$100 = CompositeByteBuf$Component.access$100(compositeByteBuf$Component);
        if (byteBufAccess$100 != null) {
            CompositeByteBuf$Component.access$102(compositeByteBuf$Component, byteBufAccess$100.slice(i6, compositeByteBuf$Component.length()));
        }
        CompositeByteBuf$Component compositeByteBuf$Component2 = this.lastAccessed;
        if (compositeByteBuf$Component2 != null && compositeByteBuf$Component2.endOffset <= i) {
            this.lastAccessed = null;
        }
        removeCompRange(0, i5);
        updateComponentOffsets(0);
        mo82setIndex(0, iWriterIndex - i);
        adjustMarkers(i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public CompositeByteBuf discardReadComponents() throws IllegalReferenceCountException {
        ensureAccessible();
        int i = readerIndex();
        if (i != 0) {
            int iWriterIndex = writerIndex();
            if (i == iWriterIndex && iWriterIndex == capacity()) {
                int i2 = this.componentCount;
                for (int i3 = 0; i3 < i2; i3++) {
                    this.components[i3].free();
                }
                this.lastAccessed = null;
                clearComps();
                mo82setIndex(0, 0);
                adjustMarkers(i);
                return this;
            }
            int i4 = this.componentCount;
            CompositeByteBuf$Component compositeByteBuf$Component = null;
            int i5 = 0;
            while (i5 < i4) {
                compositeByteBuf$Component = this.components[i5];
                if (compositeByteBuf$Component.endOffset > i) {
                    break;
                }
                compositeByteBuf$Component.free();
                i5++;
            }
            if (i5 != 0) {
                CompositeByteBuf$Component compositeByteBuf$Component2 = this.lastAccessed;
                if (compositeByteBuf$Component2 != null && compositeByteBuf$Component2.endOffset <= i) {
                    this.lastAccessed = null;
                }
                removeCompRange(0, i5);
                int i6 = compositeByteBuf$Component.offset;
                updateComponentOffsets(0);
                mo82setIndex(i - i6, iWriterIndex - i6);
                adjustMarkers(i6);
                return this;
            }
        }
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf discardSomeReadBytes() {
        return mo16discardSomeReadBytes();
    }

    public /* bridge */ /* synthetic */ ByteBuf ensureWritable(int i) {
        return mo17ensureWritable(i);
    }

    public int forEachByteAsc0(int i, int i2, ByteProcessor byteProcessor) throws Exception {
        if (i2 <= i) {
            return -1;
        }
        int componentIndex0 = toComponentIndex0(i);
        int i3 = i2 - i;
        while (i3 > 0) {
            CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
            if (compositeByteBuf$Component.offset != compositeByteBuf$Component.endOffset) {
                ByteBuf byteBuf = compositeByteBuf$Component.buf;
                int iIdx = compositeByteBuf$Component.idx(i);
                int iMin = Math.min(i3, compositeByteBuf$Component.endOffset - i);
                int iForEachByteAsc0 = byteBuf instanceof AbstractByteBuf ? ((AbstractByteBuf) byteBuf).forEachByteAsc0(iIdx, iIdx + iMin, byteProcessor) : byteBuf.forEachByte(iIdx, iMin, byteProcessor);
                if (iForEachByteAsc0 != -1) {
                    return iForEachByteAsc0 - compositeByteBuf$Component.adjustment;
                }
                i += iMin;
                i3 -= iMin;
            }
            componentIndex0++;
        }
        return -1;
    }

    public int forEachByteDesc0(int i, int i2, ByteProcessor byteProcessor) throws Exception {
        if (i2 > i) {
            return -1;
        }
        int componentIndex0 = toComponentIndex0(i);
        int i3 = (i + 1) - i2;
        while (i3 > 0) {
            CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
            if (compositeByteBuf$Component.offset != compositeByteBuf$Component.endOffset) {
                ByteBuf byteBuf = compositeByteBuf$Component.buf;
                int iIdx = compositeByteBuf$Component.idx(i3 + i2);
                int iMin = Math.min(i3, iIdx);
                int i4 = iIdx - iMin;
                int iForEachByteDesc0 = byteBuf instanceof AbstractByteBuf ? ((AbstractByteBuf) byteBuf).forEachByteDesc0(iIdx - 1, i4, byteProcessor) : byteBuf.forEachByteDesc(i4, iMin, byteProcessor);
                if (iForEachByteDesc0 != -1) {
                    return iForEachByteDesc0 - compositeByteBuf$Component.adjustment;
                }
                i3 -= iMin;
            }
            componentIndex0--;
        }
        return -1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    public byte getByte(int i) throws IllegalReferenceCountException {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent = findComponent(i);
        return compositeByteBuf$ComponentFindComponent.buf.getByte(compositeByteBuf$ComponentFindComponent.idx(i));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo22getBytes(int i, ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        checkIndex(i, iRemaining);
        if (iRemaining == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i);
        while (iRemaining > 0) {
            try {
                CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
                int iMin = Math.min(iRemaining, compositeByteBuf$Component.endOffset - i);
                byteBuffer.limit(byteBuffer.position() + iMin);
                compositeByteBuf$Component.buf.getBytes(compositeByteBuf$Component.idx(i), byteBuffer);
                i += iMin;
                iRemaining -= iMin;
                componentIndex0++;
            } catch (Throwable th) {
                byteBuffer.limit(iLimit);
                throw th;
            }
        }
        byteBuffer.limit(iLimit);
        return this;
    }

    public boolean hasArray() {
        int i = this.componentCount;
        if (i == 0) {
            return true;
        }
        if (i != 1) {
            return false;
        }
        return this.components[0].buf.hasArray();
    }

    public boolean hasMemoryAddress() {
        int i = this.componentCount;
        if (i == 0) {
            return Unpooled.EMPTY_BUFFER.hasMemoryAddress();
        }
        if (i != 1) {
            return false;
        }
        return this.components[0].buf.hasMemoryAddress();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    public ByteBuf internalComponent(int i) throws IllegalReferenceCountException {
        checkComponentIndex(i);
        return this.components[i].slice();
    }

    public ByteBuf internalComponentAtOffset(int i) {
        return findComponent(i).slice();
    }

    public ByteBuffer internalNioBuffer(int i, int i2) {
        int i3 = this.componentCount;
        if (i3 == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (i3 == 1) {
            return this.components[0].internalNioBuffer(i, i2);
        }
        p71.a();
        return null;
    }

    public boolean isAccessible() {
        return !this.freed;
    }

    public boolean isDirect() {
        int i = this.componentCount;
        if (i == 0) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!this.components[i2].buf.isDirect()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public Iterator<ByteBuf> iterator() throws IllegalReferenceCountException {
        ensureAccessible();
        return this.componentCount == 0 ? EMPTY_ITERATOR : new CompositeByteBuf$CompositeByteBufIterator(this, null);
    }

    public /* bridge */ /* synthetic */ ByteBuf markReaderIndex() {
        return mo77markReaderIndex();
    }

    public /* bridge */ /* synthetic */ ByteBuf markWriterIndex() {
        return mo78markWriterIndex();
    }

    public int maxNumComponents() {
        return this.maxNumComponents;
    }

    public long memoryAddress() {
        int i = this.componentCount;
        if (i == 0) {
            return Unpooled.EMPTY_BUFFER.memoryAddress();
        }
        if (i == 1) {
            CompositeByteBuf$Component compositeByteBuf$Component = this.components[0];
            return compositeByteBuf$Component.buf.memoryAddress() + ((long) compositeByteBuf$Component.adjustment);
        }
        p71.a();
        return 0L;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuffer nioBuffer(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, i2);
        int i3 = this.componentCount;
        if (i3 == 0) {
            return EMPTY_NIO_BUFFER;
        }
        if (i3 == 1) {
            CompositeByteBuf$Component compositeByteBuf$Component = this.components[0];
            ByteBuf byteBuf = compositeByteBuf$Component.buf;
            if (byteBuf.nioBufferCount() == 1) {
                return byteBuf.nioBuffer(compositeByteBuf$Component.idx(i), i2);
            }
        }
        ByteBuffer[] byteBufferArrNioBuffers = nioBuffers(i, i2);
        if (byteBufferArrNioBuffers.length == 1) {
            return byteBufferArrNioBuffers[0];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i2).order(order());
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            byteBufferOrder.put(byteBuffer);
        }
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    public int nioBufferCount() {
        int i = this.componentCount;
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return this.components[0].buf.nioBufferCount();
        }
        int iNioBufferCount = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iNioBufferCount += this.components[i2].buf.nioBufferCount();
        }
        return iNioBufferCount;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuffer[] nioBuffers(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, i2);
        if (i2 == 0) {
            return new ByteBuffer[]{EMPTY_NIO_BUFFER};
        }
        RecyclableArrayList recyclableArrayListNewInstance = RecyclableArrayList.newInstance(this.componentCount);
        try {
            int componentIndex0 = toComponentIndex0(i);
            while (i2 > 0) {
                CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
                ByteBuf byteBuf = compositeByteBuf$Component.buf;
                int iMin = Math.min(i2, compositeByteBuf$Component.endOffset - i);
                int iNioBufferCount = byteBuf.nioBufferCount();
                if (iNioBufferCount == 0) {
                    throw new UnsupportedOperationException();
                }
                if (iNioBufferCount != 1) {
                    Collections.addAll(recyclableArrayListNewInstance, byteBuf.nioBuffers(compositeByteBuf$Component.idx(i), iMin));
                } else {
                    recyclableArrayListNewInstance.add(byteBuf.nioBuffer(compositeByteBuf$Component.idx(i), iMin));
                }
                i += iMin;
                i2 -= iMin;
                componentIndex0++;
            }
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) recyclableArrayListNewInstance.toArray(new ByteBuffer[0]);
            recyclableArrayListNewInstance.recycle();
            return byteBufferArr;
        } catch (Throwable th) {
            recyclableArrayListNewInstance.recycle();
            throw th;
        }
    }

    public int numComponents() {
        return this.componentCount;
    }

    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo25readBytes(ByteBuf byteBuf) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.readBytes(byteBuf, byteBuf.writableBytes());
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf readerIndex(int i) {
        return mo79readerIndex(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    public CompositeByteBuf removeComponent(int i) throws IllegalReferenceCountException {
        checkComponentIndex(i);
        CompositeByteBuf$Component compositeByteBuf$Component = this.components[i];
        if (this.lastAccessed == compositeByteBuf$Component) {
            this.lastAccessed = null;
        }
        compositeByteBuf$Component.free();
        removeComp(i);
        if (compositeByteBuf$Component.length() > 0) {
            updateComponentOffsets(i);
        }
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    public CompositeByteBuf removeComponents(int i, int i2) throws IllegalReferenceCountException {
        checkComponentIndex(i, i2);
        if (i2 != 0) {
            int i3 = i2 + i;
            boolean z = false;
            for (int i4 = i; i4 < i3; i4++) {
                CompositeByteBuf$Component compositeByteBuf$Component = this.components[i4];
                if (compositeByteBuf$Component.length() > 0) {
                    z = true;
                }
                if (this.lastAccessed == compositeByteBuf$Component) {
                    this.lastAccessed = null;
                }
                compositeByteBuf$Component.free();
            }
            removeCompRange(i, i3);
            if (z) {
                updateComponentOffsets(i);
            }
        }
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf resetReaderIndex() {
        return mo80resetReaderIndex();
    }

    public /* bridge */ /* synthetic */ ByteBuf resetWriterIndex() {
        return mo81resetWriterIndex();
    }

    public /* bridge */ /* synthetic */ ByteBuf retain() {
        return mo32retain();
    }

    public /* bridge */ /* synthetic */ ByteBuf setBoolean(int i, boolean z) {
        return mo36setBoolean(i, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX INFO: renamed from: setByte */
    public CompositeByteBuf mo37setByte(int i, int i2) throws IllegalReferenceCountException {
        CompositeByteBuf$Component compositeByteBuf$ComponentFindComponent = findComponent(i);
        compositeByteBuf$ComponentFindComponent.buf.setByte(compositeByteBuf$ComponentFindComponent.idx(i), i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int setBytes(int i, FileChannel fileChannel, long j, int i2) throws IllegalReferenceCountException, IOException {
        FileChannel fileChannel2;
        checkIndex(i, i2);
        if (i2 == 0) {
            return fileChannel.read(EMPTY_NIO_BUFFER, j);
        }
        int componentIndex0 = toComponentIndex0(i);
        int i3 = 0;
        while (true) {
            CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
            int iMin = Math.min(i2, compositeByteBuf$Component.endOffset - i);
            if (iMin != 0) {
                fileChannel2 = fileChannel;
                int bytes = compositeByteBuf$Component.buf.setBytes(compositeByteBuf$Component.idx(i), fileChannel2, j + ((long) i3), iMin);
                if (bytes != 0) {
                    if (bytes >= 0) {
                        i += bytes;
                        i2 -= bytes;
                        i3 += bytes;
                        if (bytes == iMin) {
                            componentIndex0++;
                        }
                    } else if (i3 == 0) {
                        return -1;
                    }
                }
                return i3;
            }
            componentIndex0++;
            fileChannel2 = fileChannel;
            if (i2 <= 0) {
                return i3;
            }
            fileChannel = fileChannel2;
        }
    }

    public /* bridge */ /* synthetic */ ByteBuf setChar(int i, int i2) {
        return mo44setChar(i, i2);
    }

    /* JADX INFO: renamed from: setDouble */
    public CompositeByteBuf mo45setDouble(int i, double d) {
        return mo48setLong(i, Double.doubleToRawLongBits(d));
    }

    /* JADX INFO: renamed from: setFloat */
    public CompositeByteBuf mo46setFloat(int i, float f) {
        return mo47setInt(i, Float.floatToRawIntBits(f));
    }

    public /* bridge */ /* synthetic */ ByteBuf setIndex(int i, int i2) {
        return mo82setIndex(i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: setInt */
    public CompositeByteBuf mo47setInt(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, 4);
        _setInt(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: setLong */
    public CompositeByteBuf mo48setLong(int i, long j) throws IllegalReferenceCountException {
        checkIndex(i, 8);
        _setLong(i, j);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: setMedium */
    public CompositeByteBuf mo49setMedium(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, 3);
        _setMedium(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: setShort */
    public CompositeByteBuf mo50setShort(int i, int i2) throws IllegalReferenceCountException {
        checkIndex(i, 2);
        _setShort(i, i2);
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf setZero(int i, int i2) {
        return mo51setZero(i, i2);
    }

    public /* bridge */ /* synthetic */ ByteBuf skipBytes(int i) {
        return mo52skipBytes(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    public int toByteIndex(int i) throws IllegalReferenceCountException {
        checkComponentIndex(i);
        return this.components[i].offset;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    public int toComponentIndex(int i) throws IllegalReferenceCountException {
        checkIndex(i);
        return toComponentIndex0(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string = super/*io.netty.buffer.AbstractByteBuf*/.toString();
        return string.substring(0, string.length() - 1) + ", components=" + this.componentCount + ')';
    }

    public /* bridge */ /* synthetic */ ByteBuf touch() {
        return mo53touch();
    }

    public ByteBuf unwrap() {
        return null;
    }

    public /* bridge */ /* synthetic */ ByteBuf writeBoolean(boolean z) {
        return mo57writeBoolean(z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeByte */
    public CompositeByteBuf mo58writeByte(int i) throws IllegalReferenceCountException {
        ensureWritable0(1);
        int i2 = this.writerIndex;
        this.writerIndex = i2 + 1;
        _setByte(i2, i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo59writeBytes(ByteBuf byteBuf) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeBytes(byteBuf, byteBuf.readableBytes());
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf writeChar(int i) {
        return mo65writeChar(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeDouble */
    public CompositeByteBuf mo66writeDouble(double d) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeLong(Double.doubleToRawLongBits(d));
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeFloat */
    public CompositeByteBuf mo67writeFloat(float f) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeInt(Float.floatToRawIntBits(f));
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf writeInt(int i) {
        return mo68writeInt(i);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeLong(long j) {
        return mo69writeLong(j);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeMedium(int i) {
        return mo70writeMedium(i);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeShort(int i) {
        return mo71writeShort(i);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeZero(int i) {
        return mo72writeZero(i);
    }

    public /* bridge */ /* synthetic */ ByteBuf writerIndex(int i) {
        return mo83writerIndex(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: clear, reason: collision with other method in class */
    public CompositeByteBuf mo76clear() {
        super/*io.netty.buffer.AbstractByteBuf*/.clear();
        return this;
    }

    /* JADX INFO: renamed from: discardSomeReadBytes */
    public CompositeByteBuf mo16discardSomeReadBytes() {
        return discardReadComponents();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ensureWritable */
    public CompositeByteBuf mo17ensureWritable(int i) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.ensureWritable(i);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: markReaderIndex, reason: collision with other method in class */
    public CompositeByteBuf mo77markReaderIndex() {
        super/*io.netty.buffer.AbstractByteBuf*/.markReaderIndex();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: markWriterIndex, reason: collision with other method in class */
    public CompositeByteBuf mo78markWriterIndex() {
        super/*io.netty.buffer.AbstractByteBuf*/.markWriterIndex();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: readerIndex, reason: collision with other method in class */
    public CompositeByteBuf mo79readerIndex(int i) {
        super/*io.netty.buffer.AbstractByteBuf*/.readerIndex(i);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: resetReaderIndex, reason: collision with other method in class */
    public CompositeByteBuf mo80resetReaderIndex() {
        super/*io.netty.buffer.AbstractByteBuf*/.resetReaderIndex();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: resetWriterIndex, reason: collision with other method in class */
    public CompositeByteBuf mo81resetWriterIndex() {
        super/*io.netty.buffer.AbstractByteBuf*/.resetWriterIndex();
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf retain(int i) {
        return mo33retain(i);
    }

    /* JADX INFO: renamed from: setBoolean */
    public CompositeByteBuf mo36setBoolean(int i, boolean z) {
        return mo37setByte(i, z ? 1 : 0);
    }

    /* JADX INFO: renamed from: setChar */
    public CompositeByteBuf mo44setChar(int i, int i2) {
        return mo50setShort(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: setIndex, reason: collision with other method in class */
    public CompositeByteBuf mo82setIndex(int i, int i2) {
        super/*io.netty.buffer.AbstractByteBuf*/.setIndex(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: setZero */
    public CompositeByteBuf mo51setZero(int i, int i2) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.setZero(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: skipBytes */
    public CompositeByteBuf mo52skipBytes(int i) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.skipBytes(i);
        return this;
    }

    /* JADX INFO: renamed from: touch */
    public CompositeByteBuf mo54touch(Object obj) {
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX INFO: renamed from: writeBoolean */
    public CompositeByteBuf mo57writeBoolean(boolean z) throws IllegalReferenceCountException {
        mo58writeByte(z ? 1 : 0);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeChar */
    public CompositeByteBuf mo65writeChar(int i) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeShort(i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeInt */
    public CompositeByteBuf mo68writeInt(int i) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeInt(i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeLong */
    public CompositeByteBuf mo69writeLong(long j) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeLong(j);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeMedium */
    public CompositeByteBuf mo70writeMedium(int i) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeMedium(i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeShort */
    public CompositeByteBuf mo71writeShort(int i) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeShort(i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeZero */
    public CompositeByteBuf mo72writeZero(int i) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeZero(i);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writerIndex, reason: collision with other method in class */
    public CompositeByteBuf mo83writerIndex(int i) {
        super/*io.netty.buffer.AbstractByteBuf*/.writerIndex(i);
        return this;
    }

    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo34retain() {
        return mo32retain();
    }

    /* JADX INFO: renamed from: touch */
    public CompositeByteBuf mo53touch() {
        return this;
    }

    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo35retain(int i) {
        return mo33retain(i);
    }

    public /* bridge */ /* synthetic */ ByteBuf touch(Object obj) {
        return mo54touch(obj);
    }

    public /* bridge */ /* synthetic */ ByteBuf readBytes(ByteBuf byteBuf, int i) {
        return mo26readBytes(byteBuf, i);
    }

    /* JADX INFO: renamed from: retain */
    public CompositeByteBuf mo33retain(int i) {
        super.retain(i);
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf setInt(int i, int i2) {
        return mo47setInt(i, i2);
    }

    public /* bridge */ /* synthetic */ ByteBuf setMedium(int i, int i2) {
        return mo49setMedium(i, i2);
    }

    public /* bridge */ /* synthetic */ ByteBuf setShort(int i, int i2) {
        return mo50setShort(i, i2);
    }

    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo55touch() {
        return mo53touch();
    }

    public /* bridge */ /* synthetic */ ByteBuf writeBytes(ByteBuf byteBuf, int i) {
        return mo60writeBytes(byteBuf, i);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeDouble(double d) {
        return mo66writeDouble(d);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeFloat(float f) {
        return mo67writeFloat(f);
    }

    public /* bridge */ /* synthetic */ ByteBuf readBytes(ByteBuf byteBuf, int i, int i2) {
        return mo27readBytes(byteBuf, i, i2);
    }

    /* JADX INFO: renamed from: retain */
    public CompositeByteBuf mo32retain() {
        super.retain();
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf setDouble(int i, double d) {
        return mo45setDouble(i, d);
    }

    public /* bridge */ /* synthetic */ ByteBuf setFloat(int i, float f) {
        return mo46setFloat(i, f);
    }

    public /* bridge */ /* synthetic */ ByteBuf setLong(int i, long j) {
        return mo48setLong(i, j);
    }

    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo56touch(Object obj) {
        return mo54touch(obj);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeBytes(ByteBuf byteBuf, int i, int i2) {
        return mo61writeBytes(byteBuf, i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    public CompositeByteBuf consolidate(int i, int i2) throws IllegalReferenceCountException {
        checkComponentIndex(i, i2);
        consolidate0(i, i2);
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf readBytes(OutputStream outputStream, int i) throws IOException {
        return mo28readBytes(outputStream, i);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeBytes(ByteBuffer byteBuffer) {
        return mo62writeBytes(byteBuffer);
    }

    public /* bridge */ /* synthetic */ ByteBuf readBytes(ByteBuffer byteBuffer) {
        return mo29readBytes(byteBuffer);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeBytes(byte[] bArr) {
        return mo63writeBytes(bArr);
    }

    public CompositeByteBuf addComponent(int i, ByteBuf byteBuf) {
        return addComponent(false, i, byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBuf readBytes(byte[] bArr) {
        return mo30readBytes(bArr);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeBytes(byte[] bArr, int i, int i2) {
        return mo64writeBytes(bArr, i, i2);
    }

    public CompositeByteBuf addComponent(boolean z, ByteBuf byteBuf) {
        return addComponent(z, this.componentCount, byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBuf readBytes(byte[] bArr, int i, int i2) {
        return mo31readBytes(bArr, i, i2);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeBytes(ByteBuf byteBuf) {
        return mo59writeBytes(byteBuf);
    }

    public CompositeByteBuf addComponent(ByteBuf byteBuf) {
        return addComponent(false, byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBuf readBytes(ByteBuf byteBuf) {
        return mo25readBytes(byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBuf setByte(int i, int i2) {
        return mo37setByte(i, i2);
    }

    public /* bridge */ /* synthetic */ ByteBuf writeByte(int i) {
        return mo58writeByte(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo60writeBytes(ByteBuf byteBuf, int i) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeBytes(byteBuf, i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo26readBytes(ByteBuf byteBuf, int i) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.readBytes(byteBuf, i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo61writeBytes(ByteBuf byteBuf, int i, int i2) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeBytes(byteBuf, i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo27readBytes(ByteBuf byteBuf, int i, int i2) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.readBytes(byteBuf, i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo63writeBytes(byte[] bArr) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeBytes(bArr, 0, bArr.length);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo30readBytes(byte[] bArr) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.readBytes(bArr, 0, bArr.length);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo64writeBytes(byte[] bArr, int i, int i2) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeBytes(bArr, i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo31readBytes(byte[] bArr, int i, int i2) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.readBytes(bArr, i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo62writeBytes(ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.writeBytes(byteBuffer);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo29readBytes(ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.readBytes(byteBuffer);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo28readBytes(OutputStream outputStream, int i) throws IllegalReferenceCountException, IOException {
        super/*io.netty.buffer.AbstractByteBuf*/.readBytes(outputStream, i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    private void checkComponentIndex(int i) throws IllegalReferenceCountException {
        ensureAccessible();
        if (i < 0 || i > this.componentCount) {
            j0.a("cIndex: %d (expected: >= 0 && <= numComponents(%d))", new Object[]{Integer.valueOf(i), Integer.valueOf(this.componentCount)});
        }
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i) {
        this(byteBufAllocator, z, i, 0);
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i, ByteBuf... byteBufArr) {
        this(byteBufAllocator, z, i, byteBufArr, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i, ByteBuf[] byteBufArr, int i2) {
        this(byteBufAllocator, z, i, byteBufArr.length - i2);
        addComponents0(false, 0, byteBufArr, i2);
        consolidateIfNeeded();
        setIndex0(0, capacity());
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i, Iterable<ByteBuf> iterable) {
        this(byteBufAllocator, z, i, iterable instanceof Collection ? ((Collection) iterable).size() : 0);
        addComponents(false, 0, iterable);
        mo82setIndex(0, capacity());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    public <T> CompositeByteBuf(ByteBufAllocator byteBufAllocator, boolean z, int i, CompositeByteBuf$ByteWrapper<T> compositeByteBuf$ByteWrapper, T[] tArr, int i2) throws IllegalReferenceCountException {
        this(byteBufAllocator, z, i, tArr.length - i2);
        addComponents0(false, 0, compositeByteBuf$ByteWrapper, tArr, i2);
        consolidateIfNeeded();
        mo82setIndex(0, capacity());
    }

    public CompositeByteBuf(ByteBufAllocator byteBufAllocator) {
        super(Integer.MAX_VALUE);
        this.alloc = byteBufAllocator;
        this.direct = false;
        this.maxNumComponents = 0;
        this.components = null;
    }

    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, ByteBuf byteBuf, int i2) {
        return mo19getBytes(i, byteBuf, i2);
    }

    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        return mo20getBytes(i, byteBuf, i2, i3);
    }

    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, OutputStream outputStream, int i2) throws IOException {
        return mo21getBytes(i, outputStream, i2);
    }

    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, ByteBuffer byteBuffer) {
        return mo22getBytes(i, byteBuffer);
    }

    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, byte[] bArr) {
        return mo23getBytes(i, bArr);
    }

    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, byte[] bArr, int i2, int i3) {
        return mo24getBytes(i, bArr, i2, i3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo24getBytes(int i, byte[] bArr, int i2, int i3) throws IllegalReferenceCountException {
        checkDstIndex(i, i3, i2, bArr.length);
        if (i3 != 0) {
            int componentIndex0 = toComponentIndex0(i);
            while (i3 > 0) {
                CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
                int iMin = Math.min(i3, compositeByteBuf$Component.endOffset - i);
                compositeByteBuf$Component.buf.getBytes(compositeByteBuf$Component.idx(i), bArr, i2, iMin);
                i += iMin;
                i2 += iMin;
                i3 -= iMin;
                componentIndex0++;
            }
        }
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, ByteBuf byteBuf, int i2) {
        return mo39setBytes(i, byteBuf, i2);
    }

    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        return mo40setBytes(i, byteBuf, i2, i3);
    }

    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, ByteBuffer byteBuffer) {
        return mo41setBytes(i, byteBuffer);
    }

    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, ByteBuf byteBuf) {
        return mo18getBytes(i, byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, byte[] bArr) {
        return mo42setBytes(i, bArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo20getBytes(int i, ByteBuf byteBuf, int i2, int i3) throws IllegalReferenceCountException {
        checkDstIndex(i, i3, i2, byteBuf.capacity());
        if (i3 != 0) {
            int componentIndex0 = toComponentIndex0(i);
            while (i3 > 0) {
                CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
                int iMin = Math.min(i3, compositeByteBuf$Component.endOffset - i);
                compositeByteBuf$Component.buf.getBytes(compositeByteBuf$Component.idx(i), byteBuf, i2, iMin);
                i += iMin;
                i2 += iMin;
                i3 -= iMin;
                componentIndex0++;
            }
        }
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, byte[] bArr, int i2, int i3) {
        return mo43setBytes(i, bArr, i2, i3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo43setBytes(int i, byte[] bArr, int i2, int i3) throws IllegalReferenceCountException {
        checkSrcIndex(i, i3, i2, bArr.length);
        if (i3 != 0) {
            int componentIndex0 = toComponentIndex0(i);
            while (i3 > 0) {
                CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
                int iMin = Math.min(i3, compositeByteBuf$Component.endOffset - i);
                compositeByteBuf$Component.buf.setBytes(compositeByteBuf$Component.idx(i), bArr, i2, iMin);
                i += iMin;
                i2 += iMin;
                i3 -= iMin;
                componentIndex0++;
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
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo41setBytes(int i, ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        checkIndex(i, iRemaining);
        if (iRemaining == 0) {
            return this;
        }
        int componentIndex0 = toComponentIndex0(i);
        while (iRemaining > 0) {
            try {
                CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
                int iMin = Math.min(iRemaining, compositeByteBuf$Component.endOffset - i);
                byteBuffer.limit(byteBuffer.position() + iMin);
                compositeByteBuf$Component.buf.setBytes(compositeByteBuf$Component.idx(i), byteBuffer);
                i += iMin;
                iRemaining -= iMin;
                componentIndex0++;
            } catch (Throwable th) {
                byteBuffer.limit(iLimit);
                throw th;
            }
        }
        byteBuffer.limit(iLimit);
        return this;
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

    public CompositeByteBuf addComponents(Iterable<ByteBuf> iterable) {
        return addComponents(false, iterable);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo21getBytes(int i, OutputStream outputStream, int i2) throws IllegalReferenceCountException, IOException {
        checkIndex(i, i2);
        if (i2 != 0) {
            int componentIndex0 = toComponentIndex0(i);
            while (i2 > 0) {
                CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
                int iMin = Math.min(i2, compositeByteBuf$Component.endOffset - i);
                compositeByteBuf$Component.buf.getBytes(compositeByteBuf$Component.idx(i), outputStream, iMin);
                i += iMin;
                i2 -= iMin;
                componentIndex0++;
            }
        }
        return this;
    }

    public CompositeByteBuf addComponents(boolean z, ByteBuf... byteBufArr) {
        ObjectUtil.checkNotNull(byteBufArr, "buffers");
        addComponents0(z, this.componentCount, byteBufArr, 0);
        consolidateIfNeeded();
        return this;
    }

    public CompositeByteBuf addComponents(boolean z, Iterable<ByteBuf> iterable) {
        return addComponents(z, this.componentCount, iterable);
    }

    public CompositeByteBuf addComponents(int i, ByteBuf... byteBufArr) {
        ObjectUtil.checkNotNull(byteBufArr, "buffers");
        addComponents0(false, i, byteBufArr, 0);
        consolidateIfNeeded();
        return this;
    }

    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo18getBytes(int i, ByteBuf byteBuf) {
        return mo19getBytes(i, byteBuf, byteBuf.writableBytes());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo40setBytes(int i, ByteBuf byteBuf, int i2, int i3) throws IllegalReferenceCountException {
        checkSrcIndex(i, i3, i2, byteBuf.capacity());
        if (i3 != 0) {
            int componentIndex0 = toComponentIndex0(i);
            while (i3 > 0) {
                CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
                int iMin = Math.min(i3, compositeByteBuf$Component.endOffset - i);
                compositeByteBuf$Component.buf.setBytes(compositeByteBuf$Component.idx(i), byteBuf, i2, iMin);
                i += iMin;
                i2 += iMin;
                i3 -= iMin;
                componentIndex0++;
            }
        }
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo19getBytes(int i, ByteBuf byteBuf, int i2) throws IllegalReferenceCountException {
        mo20getBytes(i, byteBuf, byteBuf.writerIndex(), i2);
        byteBuf.writerIndex(byteBuf.writerIndex() + i2);
        return this;
    }

    public CompositeByteBuf addComponents(int i, Iterable<ByteBuf> iterable) {
        return addComponents(false, i, iterable);
    }

    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo23getBytes(int i, byte[] bArr) {
        return mo24getBytes(i, bArr, 0, bArr.length);
    }

    public CompositeByteBuf addComponents(ByteBuf... byteBufArr) {
        return addComponents(false, byteBufArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Code duplicated, block: B:9:0x001e A[PHI: r1 r6 r8
  0x001e: PHI (r1v4 int) = (r1v1 int), (r1v2 int) binds: [B:8:0x001c, B:17:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r6v4 int) = (r6v1 int), (r6v2 int) binds: [B:8:0x001c, B:17:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r8v4 int) = (r8v1 int), (r8v2 int) binds: [B:8:0x001c, B:17:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public int setBytes(int i, InputStream inputStream, int i2) throws IllegalReferenceCountException, IOException {
        checkIndex(i, i2);
        if (i2 == 0) {
            return inputStream.read(EmptyArrays.EMPTY_BYTES);
        }
        int componentIndex0 = toComponentIndex0(i);
        int i3 = 0;
        do {
            CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
            int iMin = Math.min(i2, compositeByteBuf$Component.endOffset - i);
            if (iMin != 0) {
                int bytes = compositeByteBuf$Component.buf.setBytes(compositeByteBuf$Component.idx(i), inputStream, iMin);
                if (bytes < 0) {
                    if (i3 == 0) {
                        return -1;
                    }
                    return i3;
                }
                i += bytes;
                i2 -= bytes;
                i3 += bytes;
                if (bytes == iMin) {
                    componentIndex0++;
                }
            } else {
                componentIndex0++;
            }
        } while (i2 > 0);
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ByteBuffer[] nioBuffers() {
        return nioBuffers(readerIndex(), readableBytes());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Code duplicated, block: B:9:0x001e A[PHI: r1 r6 r8
  0x001e: PHI (r1v4 int) = (r1v1 int), (r1v2 int) binds: [B:8:0x001c, B:19:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r6v4 int) = (r6v1 int), (r6v2 int) binds: [B:8:0x001c, B:19:0x0038] A[DONT_GENERATE, DONT_INLINE]
  0x001e: PHI (r8v4 int) = (r8v1 int), (r8v2 int) binds: [B:8:0x001c, B:19:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public int setBytes(int i, ScatteringByteChannel scatteringByteChannel, int i2) throws IllegalReferenceCountException, IOException {
        checkIndex(i, i2);
        if (i2 == 0) {
            return scatteringByteChannel.read(EMPTY_NIO_BUFFER);
        }
        int componentIndex0 = toComponentIndex0(i);
        int i3 = 0;
        do {
            CompositeByteBuf$Component compositeByteBuf$Component = this.components[componentIndex0];
            int iMin = Math.min(i2, compositeByteBuf$Component.endOffset - i);
            if (iMin != 0) {
                int bytes = compositeByteBuf$Component.buf.setBytes(compositeByteBuf$Component.idx(i), scatteringByteChannel, iMin);
                if (bytes != 0) {
                    if (bytes >= 0) {
                        i += bytes;
                        i2 -= bytes;
                        i3 += bytes;
                        if (bytes == iMin) {
                            componentIndex0++;
                        }
                    } else if (i3 == 0) {
                        return -1;
                    }
                }
                return i3;
            }
            componentIndex0++;
        } while (i2 > 0);
        return i3;
    }

    public int capacity() {
        int i = this.componentCount;
        if (i > 0) {
            return this.components[i - 1].endOffset;
        }
        return 0;
    }

    public /* bridge */ /* synthetic */ ByteBuf capacity(int i) {
        return mo14capacity(i);
    }

    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, ByteBuf byteBuf) {
        return mo38setBytes(i, byteBuf);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo38setBytes(int i, ByteBuf byteBuf) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.setBytes(i, byteBuf, byteBuf.readableBytes());
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo39setBytes(int i, ByteBuf byteBuf, int i2) throws IllegalReferenceCountException {
        super/*io.netty.buffer.AbstractByteBuf*/.setBytes(i, byteBuf, i2);
        return this;
    }

    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo42setBytes(int i, byte[] bArr) {
        return mo43setBytes(i, bArr, 0, bArr.length);
    }

    public /* bridge */ /* synthetic */ ByteBuf discardReadBytes() {
        return mo15discardReadBytes();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    private <T> int addComponents0(boolean z, int i, CompositeByteBuf$ByteWrapper<T> compositeByteBuf$ByteWrapper, T[] tArr, int i2) throws IllegalReferenceCountException {
        int i3;
        checkComponentIndex(i);
        int length = tArr.length;
        while (i2 < length) {
            T t = tArr[i2];
            if (t == null) {
                break;
            }
            if (!compositeByteBuf$ByteWrapper.isEmpty(t) && (i = addComponent0(z, i, compositeByteBuf$ByteWrapper.wrap(t)) + 1) > (i3 = this.componentCount)) {
                i = i3;
            }
            i2++;
        }
        return i;
    }
}
