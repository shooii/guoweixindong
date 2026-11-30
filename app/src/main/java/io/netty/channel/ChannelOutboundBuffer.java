package io.netty.channel;

import defpackage.uk5;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PromiseNotificationUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ChannelOutboundBuffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Channel channel;
    private volatile Runnable fireChannelWritabilityChangedTask;
    private int flushed;
    private ChannelOutboundBuffer$Entry flushedEntry;
    private boolean inFail;
    private int nioBufferCount;
    private long nioBufferSize;
    private ChannelOutboundBuffer$Entry tailEntry;
    private volatile long totalPendingSize;
    private ChannelOutboundBuffer$Entry unflushedEntry;
    private volatile int unwritable;
    static final int CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD = SystemPropertyUtil.getInt("io.netty.transport.outboundBufferEntrySizeOverhead", 96);
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(ChannelOutboundBuffer.class);
    private static final FastThreadLocal<ByteBuffer[]> NIO_BUFFERS = new ChannelOutboundBuffer$1();
    private static final AtomicLongFieldUpdater<ChannelOutboundBuffer> TOTAL_PENDING_SIZE_UPDATER = AtomicLongFieldUpdater.newUpdater(ChannelOutboundBuffer.class, "totalPendingSize");
    private static final AtomicIntegerFieldUpdater<ChannelOutboundBuffer> UNWRITABLE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(ChannelOutboundBuffer.class, "unwritable");

    public ChannelOutboundBuffer(AbstractChannel abstractChannel) {
        this.channel = abstractChannel;
    }

    private void clearNioBuffers() {
        int i = this.nioBufferCount;
        if (i > 0) {
            this.nioBufferCount = 0;
            Arrays.fill((Object[]) NIO_BUFFERS.get(), 0, i, (Object) null);
        }
    }

    private void clearUserDefinedWritability(int i) {
        int i2;
        int i3;
        int iWritabilityMask = writabilityMask(i);
        do {
            i2 = this.unwritable;
            i3 = i2 | iWritabilityMask;
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i2, i3));
        if (i2 != 0 || i3 == 0) {
            return;
        }
        fireChannelWritabilityChanged(true);
    }

    private void decrementPendingOutboundBytes(long j, boolean z, boolean z2) {
        if (j == 0) {
            return;
        }
        long jAddAndGet = TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, -j);
        if (!z2 || jAddAndGet >= this.channel.config().getWriteBufferLowWaterMark()) {
            return;
        }
        setWritable(z);
    }

    private static ByteBuffer[] expandNioBufferArray(ByteBuffer[] byteBufferArr, int i, int i2) {
        int length = byteBufferArr.length;
        do {
            length <<= 1;
            if (length < 0) {
                mq5.a();
                return null;
            }
        } while (i > length);
        ByteBuffer[] byteBufferArr2 = new ByteBuffer[length];
        System.arraycopy(byteBufferArr, 0, byteBufferArr2, 0, i2);
        return byteBufferArr2;
    }

    private void fireChannelWritabilityChanged(boolean z) {
        ChannelPipeline channelPipelinePipeline = this.channel.pipeline();
        if (!z) {
            channelPipelinePipeline.fireChannelWritabilityChanged();
            return;
        }
        Runnable channelOutboundBuffer$2 = this.fireChannelWritabilityChangedTask;
        if (channelOutboundBuffer$2 == null) {
            channelOutboundBuffer$2 = new ChannelOutboundBuffer$2(this, channelPipelinePipeline);
            this.fireChannelWritabilityChangedTask = channelOutboundBuffer$2;
        }
        this.channel.eventLoop().execute(channelOutboundBuffer$2);
    }

    private void incrementPendingOutboundBytes(long j, boolean z) {
        if (j != 0 && TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, j) > this.channel.config().getWriteBufferHighWaterMark()) {
            setUnwritable(z);
        }
    }

    private boolean isFlushedEntry(ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry) {
        return (channelOutboundBuffer$Entry == null || channelOutboundBuffer$Entry == this.unflushedEntry) ? false : true;
    }

    private boolean remove0(Throwable th, boolean z) {
        ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry = this.flushedEntry;
        if (channelOutboundBuffer$Entry == null) {
            clearNioBuffers();
            return false;
        }
        Object obj = channelOutboundBuffer$Entry.msg;
        ChannelPromise channelPromise = channelOutboundBuffer$Entry.promise;
        int i = channelOutboundBuffer$Entry.pendingSize;
        removeEntry(channelOutboundBuffer$Entry);
        if (!channelOutboundBuffer$Entry.cancelled) {
            ReferenceCountUtil.safeRelease(obj);
            safeFail(channelPromise, th);
            decrementPendingOutboundBytes(i, false, z);
        }
        channelOutboundBuffer$Entry.recycle();
        return true;
    }

    private void removeEntry(ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry) {
        int i = this.flushed - 1;
        this.flushed = i;
        if (i != 0) {
            this.flushedEntry = channelOutboundBuffer$Entry.next;
            return;
        }
        this.flushedEntry = null;
        if (channelOutboundBuffer$Entry == this.tailEntry) {
            this.tailEntry = null;
            this.unflushedEntry = null;
        }
    }

    private static void safeFail(ChannelPromise channelPromise, Throwable th) {
        PromiseNotificationUtil.tryFailure(channelPromise, th, channelPromise instanceof VoidChannelPromise ? null : logger);
    }

    private static void safeSuccess(ChannelPromise channelPromise) {
        PromiseNotificationUtil.trySuccess(channelPromise, (Object) null, channelPromise instanceof VoidChannelPromise ? null : logger);
    }

    private void setUnwritable(boolean z) {
        int i;
        do {
            i = this.unwritable;
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i, i | 1));
        if (i == 0) {
            fireChannelWritabilityChanged(z);
        }
    }

    private void setUserDefinedWritability(int i) {
        int i2;
        int i3;
        int i4 = ~writabilityMask(i);
        do {
            i2 = this.unwritable;
            i3 = i2 & i4;
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i2, i3));
        if (i2 == 0 || i3 != 0) {
            return;
        }
        fireChannelWritabilityChanged(true);
    }

    private void setWritable(boolean z) {
        int i;
        int i2;
        do {
            i = this.unwritable;
            i2 = i & (-2);
        } while (!UNWRITABLE_UPDATER.compareAndSet(this, i, i2));
        if (i == 0 || i2 != 0) {
            return;
        }
        fireChannelWritabilityChanged(z);
    }

    private static long total(Object obj) {
        if (obj instanceof ByteBuf) {
            return ((ByteBuf) obj).readableBytes();
        }
        if (obj instanceof FileRegion) {
            return ((FileRegion) obj).count();
        }
        if (obj instanceof ByteBufHolder) {
            return ((ByteBufHolder) obj).content().readableBytes();
        }
        return -1L;
    }

    private static int writabilityMask(int i) {
        if (i >= 1 && i <= 31) {
            return 1 << i;
        }
        ym5.a("index: ", i, " (expected: 1~31)");
        return 0;
    }

    public void addFlush() {
        ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry = this.unflushedEntry;
        if (channelOutboundBuffer$Entry != null) {
            if (this.flushedEntry == null) {
                this.flushedEntry = channelOutboundBuffer$Entry;
            }
            do {
                this.flushed++;
                if (!channelOutboundBuffer$Entry.promise.setUncancellable()) {
                    decrementPendingOutboundBytes(channelOutboundBuffer$Entry.cancel(), false, true);
                }
                channelOutboundBuffer$Entry = channelOutboundBuffer$Entry.next;
            } while (channelOutboundBuffer$Entry != null);
            this.unflushedEntry = null;
        }
    }

    public void addMessage(Object obj, int i, ChannelPromise channelPromise) {
        ChannelOutboundBuffer$Entry channelOutboundBuffer$EntryNewInstance = ChannelOutboundBuffer$Entry.newInstance(obj, i, total(obj), channelPromise);
        ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry = this.tailEntry;
        if (channelOutboundBuffer$Entry == null) {
            this.flushedEntry = null;
        } else {
            channelOutboundBuffer$Entry.next = channelOutboundBuffer$EntryNewInstance;
        }
        this.tailEntry = channelOutboundBuffer$EntryNewInstance;
        if (this.unflushedEntry == null) {
            this.unflushedEntry = channelOutboundBuffer$EntryNewInstance;
        }
        incrementPendingOutboundBytes(channelOutboundBuffer$EntryNewInstance.pendingSize, false);
    }

    public long bytesBeforeUnwritable() {
        long writeBufferHighWaterMark = ((long) this.channel.config().getWriteBufferHighWaterMark()) - this.totalPendingSize;
        if (writeBufferHighWaterMark <= 0 || !isWritable()) {
            return 0L;
        }
        return writeBufferHighWaterMark;
    }

    public long bytesBeforeWritable() {
        long writeBufferLowWaterMark = this.totalPendingSize - ((long) this.channel.config().getWriteBufferLowWaterMark());
        if (writeBufferLowWaterMark <= 0 || isWritable()) {
            return 0L;
        }
        return writeBufferLowWaterMark;
    }

    public void close(Throwable th, boolean z) {
        if (this.inFail) {
            this.channel.eventLoop().execute(new ChannelOutboundBuffer$3(this, th, z));
            return;
        }
        this.inFail = true;
        if (!z && this.channel.isOpen()) {
            uk5.a("close() must be invoked after the channel is closed.");
            return;
        }
        if (!isEmpty()) {
            uk5.a("close() must be invoked after all flushed writes are handled.");
            return;
        }
        try {
            for (ChannelOutboundBuffer$Entry channelOutboundBuffer$EntryRecycleAndGetNext = this.unflushedEntry; channelOutboundBuffer$EntryRecycleAndGetNext != null; channelOutboundBuffer$EntryRecycleAndGetNext = channelOutboundBuffer$EntryRecycleAndGetNext.recycleAndGetNext()) {
                TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, -channelOutboundBuffer$EntryRecycleAndGetNext.pendingSize);
                if (!channelOutboundBuffer$EntryRecycleAndGetNext.cancelled) {
                    ReferenceCountUtil.safeRelease(channelOutboundBuffer$EntryRecycleAndGetNext.msg);
                    safeFail(channelOutboundBuffer$EntryRecycleAndGetNext.promise, th);
                }
            }
            this.inFail = false;
            clearNioBuffers();
        } catch (Throwable th2) {
            this.inFail = false;
            throw th2;
        }
    }

    public Object current() {
        ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry = this.flushedEntry;
        if (channelOutboundBuffer$Entry == null) {
            return null;
        }
        return channelOutboundBuffer$Entry.msg;
    }

    public long currentProgress() {
        ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry = this.flushedEntry;
        if (channelOutboundBuffer$Entry == null) {
            return 0L;
        }
        return channelOutboundBuffer$Entry.progress;
    }

    public void failFlushed(Throwable th, boolean z) {
        if (this.inFail) {
            return;
        }
        try {
            this.inFail = true;
            do {
            } while (remove0(th, z));
        } finally {
            this.inFail = false;
        }
    }

    public void forEachFlushedMessage(ChannelOutboundBuffer$MessageProcessor channelOutboundBuffer$MessageProcessor) throws Exception {
        ObjectUtil.checkNotNull(channelOutboundBuffer$MessageProcessor, "processor");
        ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry = this.flushedEntry;
        if (channelOutboundBuffer$Entry == null) {
            return;
        }
        do {
            if (!channelOutboundBuffer$Entry.cancelled && !channelOutboundBuffer$MessageProcessor.processMessage(channelOutboundBuffer$Entry.msg)) {
                return;
            } else {
                channelOutboundBuffer$Entry = channelOutboundBuffer$Entry.next;
            }
        } while (isFlushedEntry(channelOutboundBuffer$Entry));
    }

    public boolean getUserDefinedWritability(int i) {
        return (this.unwritable & writabilityMask(i)) == 0;
    }

    public boolean isEmpty() {
        return this.flushed == 0;
    }

    public boolean isWritable() {
        return this.unwritable == 0;
    }

    public int nioBufferCount() {
        return this.nioBufferCount;
    }

    public long nioBufferSize() {
        return this.nioBufferSize;
    }

    public ByteBuffer[] nioBuffers(int i, long j) {
        ByteBuf byteBuf;
        int i2;
        int iWriterIndex;
        InternalThreadLocalMap internalThreadLocalMap = InternalThreadLocalMap.get();
        ByteBuffer[] byteBufferArrExpandNioBufferArray = (ByteBuffer[]) NIO_BUFFERS.get(internalThreadLocalMap);
        long j2 = 0;
        int iNioBuffers = 0;
        for (ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry = this.flushedEntry; isFlushedEntry(channelOutboundBuffer$Entry); channelOutboundBuffer$Entry = channelOutboundBuffer$Entry.next) {
            Object obj = channelOutboundBuffer$Entry.msg;
            if (!(obj instanceof ByteBuf)) {
                break;
            }
            if (!channelOutboundBuffer$Entry.cancelled && (iWriterIndex = byteBuf.writerIndex() - (i2 = (byteBuf = (ByteBuf) obj).readerIndex())) > 0) {
                long j3 = iWriterIndex;
                if (j - j3 < j2 && iNioBuffers != 0) {
                    break;
                }
                j2 += j3;
                int iNioBufferCount = channelOutboundBuffer$Entry.count;
                if (iNioBufferCount == -1) {
                    iNioBufferCount = byteBuf.nioBufferCount();
                    channelOutboundBuffer$Entry.count = iNioBufferCount;
                }
                int iMin = Math.min(i, iNioBuffers + iNioBufferCount);
                if (iMin > byteBufferArrExpandNioBufferArray.length) {
                    byteBufferArrExpandNioBufferArray = expandNioBufferArray(byteBufferArrExpandNioBufferArray, iMin, iNioBuffers);
                    NIO_BUFFERS.set(internalThreadLocalMap, byteBufferArrExpandNioBufferArray);
                }
                if (iNioBufferCount == 1) {
                    ByteBuffer byteBufferInternalNioBuffer = channelOutboundBuffer$Entry.buf;
                    if (byteBufferInternalNioBuffer == null) {
                        byteBufferInternalNioBuffer = byteBuf.internalNioBuffer(i2, iWriterIndex);
                        channelOutboundBuffer$Entry.buf = byteBufferInternalNioBuffer;
                    }
                    byteBufferArrExpandNioBufferArray[iNioBuffers] = byteBufferInternalNioBuffer;
                    iNioBuffers++;
                } else {
                    iNioBuffers = nioBuffers(channelOutboundBuffer$Entry, byteBuf, byteBufferArrExpandNioBufferArray, iNioBuffers, i);
                }
                if (iNioBuffers >= i) {
                    break;
                }
            }
        }
        this.nioBufferCount = iNioBuffers;
        this.nioBufferSize = j2;
        return byteBufferArrExpandNioBufferArray;
    }

    public void progress(long j) {
        ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry = this.flushedEntry;
        ChannelProgressivePromise channelProgressivePromise = channelOutboundBuffer$Entry.promise;
        long j2 = channelOutboundBuffer$Entry.progress + j;
        channelOutboundBuffer$Entry.progress = j2;
        if (channelProgressivePromise instanceof ChannelProgressivePromise) {
            channelProgressivePromise.tryProgress(j2, channelOutboundBuffer$Entry.total);
        }
    }

    public boolean remove() {
        ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry = this.flushedEntry;
        if (channelOutboundBuffer$Entry == null) {
            clearNioBuffers();
            return false;
        }
        Object obj = channelOutboundBuffer$Entry.msg;
        ChannelPromise channelPromise = channelOutboundBuffer$Entry.promise;
        int i = channelOutboundBuffer$Entry.pendingSize;
        removeEntry(channelOutboundBuffer$Entry);
        if (!channelOutboundBuffer$Entry.cancelled) {
            ReferenceCountUtil.safeRelease(obj);
            safeSuccess(channelPromise);
            decrementPendingOutboundBytes(i, false, true);
        }
        channelOutboundBuffer$Entry.recycle();
        return true;
    }

    public void removeBytes(long j) {
        while (true) {
            Object objCurrent = current();
            if (!(objCurrent instanceof ByteBuf)) {
                break;
            }
            ByteBuf byteBuf = (ByteBuf) objCurrent;
            int i = byteBuf.readerIndex();
            long jWriterIndex = byteBuf.writerIndex() - i;
            if (jWriterIndex > j) {
                if (j == 0) {
                    break;
                }
                byteBuf.readerIndex(i + ((int) j));
                progress(j);
                break;
            }
            if (j != 0) {
                progress(jWriterIndex);
                j -= jWriterIndex;
            }
            remove();
        }
        clearNioBuffers();
    }

    public int size() {
        return this.flushed;
    }

    public long totalPendingWriteBytes() {
        return this.totalPendingSize;
    }

    @Deprecated
    public void recycle() {
    }

    public void setUserDefinedWritability(int i, boolean z) {
        if (z) {
            setUserDefinedWritability(i);
        } else {
            clearUserDefinedWritability(i);
        }
    }

    public void incrementPendingOutboundBytes(long j) {
        incrementPendingOutboundBytes(j, true);
    }

    public void decrementPendingOutboundBytes(long j) {
        decrementPendingOutboundBytes(j, true, true);
    }

    public boolean remove(Throwable th) {
        return remove0(th, true);
    }

    public void close(ClosedChannelException closedChannelException) {
        close(closedChannelException, false);
    }

    public ByteBuffer[] nioBuffers() {
        return nioBuffers(Integer.MAX_VALUE, 2147483647L);
    }

    private static int nioBuffers(ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry, ByteBuf byteBuf, ByteBuffer[] byteBufferArr, int i, int i2) {
        ByteBuffer byteBuffer;
        ByteBuffer[] byteBufferArrNioBuffers = channelOutboundBuffer$Entry.bufs;
        if (byteBufferArrNioBuffers == null) {
            byteBufferArrNioBuffers = byteBuf.nioBuffers();
            channelOutboundBuffer$Entry.bufs = byteBufferArrNioBuffers;
        }
        for (int i3 = 0; i3 < byteBufferArrNioBuffers.length && i < i2 && (byteBuffer = byteBufferArrNioBuffers[i3]) != null; i3++) {
            if (byteBuffer.hasRemaining()) {
                byteBufferArr[i] = byteBuffer;
                i++;
            }
        }
        return i;
    }
}
