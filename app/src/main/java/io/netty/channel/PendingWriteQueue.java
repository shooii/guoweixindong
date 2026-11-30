package io.netty.channel;

import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.PromiseCombiner;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class PendingWriteQueue {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private long bytes;
    private final EventExecutor executor;
    private PendingWriteQueue$PendingWrite head;
    private final ChannelOutboundInvoker invoker;
    private int size;
    private PendingWriteQueue$PendingWrite tail;
    private final PendingBytesTracker tracker;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(PendingWriteQueue.class);
    private static final int PENDING_WRITE_OVERHEAD = SystemPropertyUtil.getInt("io.netty.transport.pendingWriteSizeOverhead", 64);

    public PendingWriteQueue(ChannelHandlerContext channelHandlerContext) {
        this.tracker = PendingBytesTracker.newTracker(channelHandlerContext.channel());
        this.invoker = channelHandlerContext;
        this.executor = channelHandlerContext.executor();
    }

    private void recycle(PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite, boolean z) {
        PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWriteAccess$000 = PendingWriteQueue$PendingWrite.access$000(pendingWriteQueue$PendingWrite);
        long jAccess$100 = PendingWriteQueue$PendingWrite.access$100(pendingWriteQueue$PendingWrite);
        if (z) {
            if (pendingWriteQueue$PendingWriteAccess$000 == null) {
                this.tail = null;
                this.head = null;
                this.size = 0;
                this.bytes = 0L;
            } else {
                this.head = pendingWriteQueue$PendingWriteAccess$000;
                this.size--;
                this.bytes -= jAccess$100;
            }
        }
        PendingWriteQueue$PendingWrite.access$400(pendingWriteQueue$PendingWrite);
        this.tracker.decrementPendingOutboundBytes(jAccess$100);
    }

    private static void safeFail(ChannelPromise channelPromise, Throwable th) {
        if ((channelPromise instanceof VoidChannelPromise) || channelPromise.tryFailure(th)) {
            return;
        }
        logger.warn("Failed to mark a promise as failure because it's done already: {}", channelPromise, th);
    }

    private int size(Object obj) {
        int size = this.tracker.size(obj);
        if (size < 0) {
            size = 0;
        }
        return size + PENDING_WRITE_OVERHEAD;
    }

    public void add(Object obj, ChannelPromise channelPromise) {
        ObjectUtil.checkNotNull(obj, "msg");
        ObjectUtil.checkNotNull(channelPromise, "promise");
        int size = size(obj);
        PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWriteNewInstance = PendingWriteQueue$PendingWrite.newInstance(obj, size, channelPromise);
        PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite = this.tail;
        if (pendingWriteQueue$PendingWrite == null) {
            this.head = pendingWriteQueue$PendingWriteNewInstance;
            this.tail = pendingWriteQueue$PendingWriteNewInstance;
        } else {
            PendingWriteQueue$PendingWrite.access$002(pendingWriteQueue$PendingWrite, pendingWriteQueue$PendingWriteNewInstance);
            this.tail = pendingWriteQueue$PendingWriteNewInstance;
        }
        this.size++;
        this.bytes += (long) size;
        this.tracker.incrementPendingOutboundBytes(PendingWriteQueue$PendingWrite.access$100(pendingWriteQueue$PendingWriteNewInstance));
    }

    public long bytes() {
        return this.bytes;
    }

    public Object current() {
        PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite = this.head;
        if (pendingWriteQueue$PendingWrite == null) {
            return null;
        }
        return PendingWriteQueue$PendingWrite.access$200(pendingWriteQueue$PendingWrite);
    }

    public boolean isEmpty() {
        return this.head == null;
    }

    public ChannelPromise remove() {
        PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite = this.head;
        if (pendingWriteQueue$PendingWrite == null) {
            return null;
        }
        ChannelPromise channelPromiseAccess$300 = PendingWriteQueue$PendingWrite.access$300(pendingWriteQueue$PendingWrite);
        ReferenceCountUtil.safeRelease(PendingWriteQueue$PendingWrite.access$200(pendingWriteQueue$PendingWrite));
        recycle(pendingWriteQueue$PendingWrite, true);
        return channelPromiseAccess$300;
    }

    public void removeAndFail(Throwable th) {
        ObjectUtil.checkNotNull(th, "cause");
        PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite = this.head;
        if (pendingWriteQueue$PendingWrite == null) {
            return;
        }
        ReferenceCountUtil.safeRelease(PendingWriteQueue$PendingWrite.access$200(pendingWriteQueue$PendingWrite));
        safeFail(PendingWriteQueue$PendingWrite.access$300(pendingWriteQueue$PendingWrite), th);
        recycle(pendingWriteQueue$PendingWrite, true);
    }

    public void removeAndFailAll(Throwable th) {
        ObjectUtil.checkNotNull(th, "cause");
        while (true) {
            PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite = this.head;
            if (pendingWriteQueue$PendingWrite == null) {
                assertEmpty();
                return;
            }
            this.tail = null;
            this.head = null;
            this.size = 0;
            this.bytes = 0L;
            while (pendingWriteQueue$PendingWrite != null) {
                PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWriteAccess$000 = PendingWriteQueue$PendingWrite.access$000(pendingWriteQueue$PendingWrite);
                ReferenceCountUtil.safeRelease(PendingWriteQueue$PendingWrite.access$200(pendingWriteQueue$PendingWrite));
                ChannelPromise channelPromiseAccess$300 = PendingWriteQueue$PendingWrite.access$300(pendingWriteQueue$PendingWrite);
                recycle(pendingWriteQueue$PendingWrite, false);
                safeFail(channelPromiseAccess$300, th);
                pendingWriteQueue$PendingWrite = pendingWriteQueue$PendingWriteAccess$000;
            }
        }
    }

    public ChannelFuture removeAndWrite() {
        PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite = this.head;
        if (pendingWriteQueue$PendingWrite == null) {
            return null;
        }
        Object objAccess$200 = PendingWriteQueue$PendingWrite.access$200(pendingWriteQueue$PendingWrite);
        ChannelPromise channelPromiseAccess$300 = PendingWriteQueue$PendingWrite.access$300(pendingWriteQueue$PendingWrite);
        recycle(pendingWriteQueue$PendingWrite, true);
        return this.invoker.write(objAccess$200, channelPromiseAccess$300);
    }

    public ChannelFuture removeAndWriteAll() {
        if (isEmpty()) {
            return null;
        }
        ChannelPromise channelPromiseNewPromise = this.invoker.newPromise();
        PromiseCombiner promiseCombiner = new PromiseCombiner(this.executor);
        while (true) {
            try {
                PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite = this.head;
                if (pendingWriteQueue$PendingWrite == null) {
                    break;
                }
                this.tail = null;
                this.head = null;
                this.size = 0;
                this.bytes = 0L;
                while (pendingWriteQueue$PendingWrite != null) {
                    PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWriteAccess$000 = PendingWriteQueue$PendingWrite.access$000(pendingWriteQueue$PendingWrite);
                    Object objAccess$200 = PendingWriteQueue$PendingWrite.access$200(pendingWriteQueue$PendingWrite);
                    ChannelPromise channelPromiseAccess$300 = PendingWriteQueue$PendingWrite.access$300(pendingWriteQueue$PendingWrite);
                    recycle(pendingWriteQueue$PendingWrite, false);
                    if (!(channelPromiseAccess$300 instanceof VoidChannelPromise)) {
                        promiseCombiner.add(channelPromiseAccess$300);
                    }
                    this.invoker.write(objAccess$200, channelPromiseAccess$300);
                    pendingWriteQueue$PendingWrite = pendingWriteQueue$PendingWriteAccess$000;
                }
            } catch (Throwable th) {
                channelPromiseNewPromise.setFailure(th);
            }
        }
        promiseCombiner.finish(channelPromiseNewPromise);
        assertEmpty();
        return channelPromiseNewPromise;
    }

    public int size() {
        return this.size;
    }

    private void assertEmpty() {
    }

    public PendingWriteQueue(Channel channel) {
        this.tracker = PendingBytesTracker.newTracker(channel);
        this.invoker = channel;
        this.executor = channel.eventLoop();
    }
}
