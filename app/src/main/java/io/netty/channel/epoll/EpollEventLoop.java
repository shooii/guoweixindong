package io.netty.channel.epoll;

import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.EventLoopTaskQueueFactory;
import io.netty.channel.SelectStrategy;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.channel.SingleThreadEventLoop$ChannelsReadOnlyIterator;
import io.netty.channel.internal.ChannelUtils;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.IovArray;
import io.netty.util.IntSupplier;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.concurrent.AbstractScheduledEventExecutor;
import io.netty.util.concurrent.RejectedExecutionHandler;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
class EpollEventLoop extends SingleThreadEventLoop {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long AWAKE = -1;
    private static final long MAX_SCHEDULED_TIMERFD_NS = 999999999;
    private static final long NONE = Long.MAX_VALUE;
    private final boolean allowGrowing;
    private final IntObjectMap<AbstractEpollChannel> channels;
    private NativeDatagramPacketArray datagramPacketArray;
    private final FileDescriptor epollFd;
    private final FileDescriptor eventFd;
    private final EpollEventArray events;
    private volatile int ioRatio;
    private IovArray iovArray;
    private final AtomicLong nextWakeupNanos;
    private boolean pendingWakeup;
    private final IntSupplier selectNowSupplier;
    private final SelectStrategy selectStrategy;
    private final FileDescriptor timerFd;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(EpollEventLoop.class);
    private static final long EPOLL_WAIT_MILLIS_THRESHOLD = SystemPropertyUtil.getLong("io.netty.channel.epoll.epollWaitThreshold", 10);

    static {
        Epoll.ensureAvailability();
    }

    public EpollEventLoop(EventLoopGroup eventLoopGroup, Executor executor, int i, SelectStrategy selectStrategy, RejectedExecutionHandler rejectedExecutionHandler, EventLoopTaskQueueFactory eventLoopTaskQueueFactory, EventLoopTaskQueueFactory eventLoopTaskQueueFactory2) throws Throwable {
        Throwable th;
        FileDescriptor fileDescriptor;
        FileDescriptor fileDescriptorNewEventFd;
        super(eventLoopGroup, executor, false, newTaskQueue(eventLoopTaskQueueFactory), newTaskQueue(eventLoopTaskQueueFactory2), rejectedExecutionHandler);
        this.channels = new IntObjectHashMap(ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD);
        this.selectNowSupplier = new EpollEventLoop$1(this);
        this.nextWakeupNanos = new AtomicLong(AWAKE);
        this.ioRatio = 50;
        this.selectStrategy = (SelectStrategy) ObjectUtil.checkNotNull(selectStrategy, "strategy");
        if (i == 0) {
            this.allowGrowing = true;
            this.events = new EpollEventArray(ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD);
        } else {
            this.allowGrowing = false;
            this.events = new EpollEventArray(i);
        }
        FileDescriptor fileDescriptorNewTimerFd = null;
        try {
            FileDescriptor fileDescriptorNewEpollCreate = Native.newEpollCreate();
            try {
                this.epollFd = fileDescriptorNewEpollCreate;
                fileDescriptorNewEventFd = Native.newEventFd();
                try {
                    this.eventFd = fileDescriptorNewEventFd;
                    try {
                        int iIntValue = fileDescriptorNewEpollCreate.intValue();
                        int iIntValue2 = fileDescriptorNewEventFd.intValue();
                        int i2 = Native.EPOLLIN;
                        int i3 = Native.EPOLLET;
                        Native.epollCtlAdd(iIntValue, iIntValue2, i2 | i3);
                        fileDescriptorNewTimerFd = Native.newTimerFd();
                        this.timerFd = fileDescriptorNewTimerFd;
                        try {
                            Native.epollCtlAdd(fileDescriptorNewEpollCreate.intValue(), fileDescriptorNewTimerFd.intValue(), i2 | i3);
                        } catch (IOException e) {
                            throw new IllegalStateException("Unable to add timerFd filedescriptor to epoll", e);
                        }
                    } catch (IOException e2) {
                        throw new IllegalStateException("Unable to add eventFd filedescriptor to epoll", e2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileDescriptor = fileDescriptorNewTimerFd;
                    fileDescriptorNewTimerFd = fileDescriptorNewEpollCreate;
                    if (fileDescriptorNewTimerFd != null) {
                        try {
                            fileDescriptorNewTimerFd.close();
                        } catch (Exception unused) {
                        }
                    }
                    if (fileDescriptorNewEventFd != null) {
                        try {
                            fileDescriptorNewEventFd.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (fileDescriptor == null) {
                        throw th;
                    }
                    try {
                        fileDescriptor.close();
                        throw th;
                    } catch (Exception unused3) {
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileDescriptorNewEventFd = null;
                fileDescriptorNewTimerFd = fileDescriptorNewEpollCreate;
                fileDescriptor = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileDescriptor = null;
            fileDescriptorNewEventFd = null;
        }
    }

    public static /* synthetic */ int access$000(EpollEventLoop epollEventLoop) throws IOException {
        return epollEventLoop.epollWaitNow();
    }

    private void closeAll() {
        for (AbstractEpollChannel abstractEpollChannel : (AbstractEpollChannel[]) this.channels.values().toArray(new AbstractEpollChannel[0])) {
            abstractEpollChannel.unsafe().close(abstractEpollChannel.unsafe().voidPromise());
        }
    }

    private int epollBusyWait() throws IOException {
        return Native.epollBusyWait(this.epollFd, this.events);
    }

    private long epollWait(long j) throws IOException {
        if (j == NONE) {
            return Native.epollWait(this.epollFd, this.events, this.timerFd, Integer.MAX_VALUE, 0, EPOLL_WAIT_MILLIS_THRESHOLD);
        }
        long jDeadlineToDelayNanos = AbstractScheduledEventExecutor.deadlineToDelayNanos(j);
        int iMin = (int) Math.min(jDeadlineToDelayNanos / 1000000000, 2147483647L);
        return Native.epollWait(this.epollFd, this.events, this.timerFd, iMin, (int) Math.min(jDeadlineToDelayNanos - (((long) iMin) * 1000000000), MAX_SCHEDULED_TIMERFD_NS), EPOLL_WAIT_MILLIS_THRESHOLD);
    }

    private int epollWaitNoTimerChange() throws IOException {
        return Native.epollWait(this.epollFd, this.events, false);
    }

    private int epollWaitNow() throws IOException {
        return Native.epollWait(this.epollFd, this.events, true);
    }

    private int epollWaitTimeboxed() throws IOException {
        return Native.epollWait(this.epollFd, this.events, 1000);
    }

    private static Queue<Runnable> newTaskQueue(EventLoopTaskQueueFactory eventLoopTaskQueueFactory) {
        return eventLoopTaskQueueFactory == null ? newTaskQueue0(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS) : eventLoopTaskQueueFactory.newTaskQueue(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS);
    }

    private static Queue<Runnable> newTaskQueue0(int i) {
        return i == Integer.MAX_VALUE ? PlatformDependent.newMpscQueue() : PlatformDependent.newMpscQueue(i);
    }

    private boolean processReady(EpollEventArray epollEventArray, int i) {
        boolean z = false;
        for (int i2 = 0; i2 < i; i2++) {
            int iFd = epollEventArray.fd(i2);
            if (iFd == this.eventFd.intValue()) {
                this.pendingWakeup = false;
            } else if (iFd == this.timerFd.intValue()) {
                z = true;
            } else {
                long jEvents = epollEventArray.events(i2);
                AbstractEpollChannel abstractEpollChannel = (AbstractEpollChannel) this.channels.get(iFd);
                if (abstractEpollChannel != null) {
                    AbstractEpollChannel$AbstractEpollUnsafe abstractEpollChannel$AbstractEpollUnsafe = (AbstractEpollChannel$AbstractEpollUnsafe) abstractEpollChannel.unsafe();
                    int i3 = Native.EPOLLERR;
                    if ((((long) (Native.EPOLLOUT | i3)) & jEvents) != 0) {
                        abstractEpollChannel$AbstractEpollUnsafe.epollOutReady();
                    }
                    if ((((long) (i3 | Native.EPOLLIN)) & jEvents) != 0) {
                        abstractEpollChannel$AbstractEpollUnsafe.epollInReady();
                    }
                    if ((jEvents & ((long) Native.EPOLLRDHUP)) != 0) {
                        abstractEpollChannel$AbstractEpollUnsafe.epollRdHupReady();
                    }
                } else {
                    try {
                        Native.epollCtlDel(this.epollFd.intValue(), iFd);
                    } catch (IOException unused) {
                    }
                }
            }
        }
        return z;
    }

    public void add(AbstractEpollChannel abstractEpollChannel) throws IOException {
        int iIntValue = abstractEpollChannel.socket.intValue();
        Native.epollCtlAdd(this.epollFd.intValue(), iIntValue, abstractEpollChannel.flags);
    }

    public boolean afterScheduledTaskSubmitted(long j) {
        return j < this.nextWakeupNanos.get();
    }

    public boolean beforeScheduledTaskSubmitted(long j) {
        return j < this.nextWakeupNanos.get();
    }

    public NativeDatagramPacketArray cleanDatagramPacketArray() {
        NativeDatagramPacketArray nativeDatagramPacketArray = this.datagramPacketArray;
        if (nativeDatagramPacketArray == null) {
            this.datagramPacketArray = new NativeDatagramPacketArray();
        } else {
            nativeDatagramPacketArray.clear();
        }
        return this.datagramPacketArray;
    }

    public IovArray cleanIovArray() {
        IovArray iovArray = this.iovArray;
        if (iovArray == null) {
            this.iovArray = new IovArray();
        } else {
            iovArray.clear();
        }
        return this.iovArray;
    }

    public void cleanup() {
        while (this.pendingWakeup) {
            try {
                try {
                    int iEpollWaitTimeboxed = epollWaitTimeboxed();
                    if (iEpollWaitTimeboxed == 0) {
                        break;
                    }
                    for (int i = 0; i < iEpollWaitTimeboxed; i++) {
                        if (this.events.fd(i) == this.eventFd.intValue()) {
                            this.pendingWakeup = false;
                            break;
                        }
                    }
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                IovArray iovArray = this.iovArray;
                if (iovArray != null) {
                    iovArray.release();
                    this.iovArray = null;
                }
                NativeDatagramPacketArray nativeDatagramPacketArray = this.datagramPacketArray;
                if (nativeDatagramPacketArray != null) {
                    nativeDatagramPacketArray.release();
                    this.datagramPacketArray = null;
                }
                this.events.free();
                throw th;
            }
        }
        try {
            this.eventFd.close();
        } catch (IOException e) {
            logger.warn("Failed to close the event fd.", e);
        }
        try {
            this.timerFd.close();
        } catch (IOException e2) {
            logger.warn("Failed to close the timer fd.", e2);
        }
        try {
            this.epollFd.close();
        } catch (IOException e3) {
            logger.warn("Failed to close the epoll fd.", e3);
        }
        IovArray iovArray2 = this.iovArray;
        if (iovArray2 != null) {
            iovArray2.release();
            this.iovArray = null;
        }
        NativeDatagramPacketArray nativeDatagramPacketArray2 = this.datagramPacketArray;
        if (nativeDatagramPacketArray2 != null) {
            nativeDatagramPacketArray2.release();
            this.datagramPacketArray = null;
        }
        this.events.free();
    }

    public int getIoRatio() {
        return this.ioRatio;
    }

    public void handleLoopException(Throwable th) {
        logger.warn("Unexpected exception in the selector loop.", th);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException unused) {
        }
    }

    public void modify(AbstractEpollChannel abstractEpollChannel) throws IOException {
        Native.epollCtlMod(this.epollFd.intValue(), abstractEpollChannel.socket.intValue(), abstractEpollChannel.flags);
    }

    public int registeredChannels() {
        return this.channels.size();
    }

    public Iterator<Channel> registeredChannelsIterator() {
        IntObjectMap<AbstractEpollChannel> intObjectMap = this.channels;
        return intObjectMap.isEmpty() ? SingleThreadEventLoop$ChannelsReadOnlyIterator.empty() : new SingleThreadEventLoop$ChannelsReadOnlyIterator(intObjectMap.values());
    }

    public void remove(AbstractEpollChannel abstractEpollChannel) throws IOException {
        int iIntValue = abstractEpollChannel.socket.intValue();
        AbstractEpollChannel abstractEpollChannel2 = (AbstractEpollChannel) this.channels.remove(iIntValue);
        if (abstractEpollChannel2 != null && abstractEpollChannel2 != abstractEpollChannel) {
            this.channels.put(iIntValue, abstractEpollChannel2);
        } else if (abstractEpollChannel.isOpen()) {
            Native.epollCtlDel(this.epollFd.intValue(), iIntValue);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0041 A[Catch: all -> 0x003b, Error -> 0x003e, PHI: r4
  0x0041: PHI (r4v13 int) = (r4v4 int), (r4v19 int) binds: [B:11:0x001f, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE], TryCatch #12 {Error -> 0x003e, all -> 0x003b, blocks: (B:3:0x0006, B:59:0x00bf, B:69:0x00d6, B:80:0x010d, B:82:0x0111, B:84:0x0119, B:67:0x00d2, B:68:0x00d5, B:71:0x00dc, B:75:0x00e9, B:77:0x00f9, B:78:0x0107, B:79:0x0108, B:10:0x001d, B:12:0x0021, B:15:0x0029, B:22:0x0041, B:25:0x004c, B:38:0x0074, B:40:0x007e, B:42:0x0088, B:43:0x008b, B:45:0x0095, B:48:0x00a1, B:47:0x009f, B:58:0x00bb), top: B:128:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:27:0x0052, B:31:0x005c, B:34:0x0063), top: B:113:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:27:0x0052, B:31:0x005c, B:34:0x0063), top: B:113:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088 A[Catch: all -> 0x003b, Error -> 0x003e, TryCatch #12 {Error -> 0x003e, all -> 0x003b, blocks: (B:3:0x0006, B:59:0x00bf, B:69:0x00d6, B:80:0x010d, B:82:0x0111, B:84:0x0119, B:67:0x00d2, B:68:0x00d5, B:71:0x00dc, B:75:0x00e9, B:77:0x00f9, B:78:0x0107, B:79:0x0108, B:10:0x001d, B:12:0x0021, B:15:0x0029, B:22:0x0041, B:25:0x004c, B:38:0x0074, B:40:0x007e, B:42:0x0088, B:43:0x008b, B:45:0x0095, B:48:0x00a1, B:47:0x009f, B:58:0x00bb), top: B:128:0x0006 }] */
    public void run() {
        long jNextScheduledTaskDeadlineNanos;
        long jEpollWait;
        long j = Long.MAX_VALUE;
        while (true) {
            try {
                int iCalculateStrategy = this.selectStrategy.calculateStrategy(this.selectNowSupplier, hasTasks());
                try {
                    try {
                        if (iCalculateStrategy == -3) {
                            iCalculateStrategy = epollBusyWait();
                        } else if (iCalculateStrategy == -2) {
                            try {
                                if (isShuttingDown()) {
                                    closeAll();
                                    if (confirmShutdown()) {
                                        return;
                                    }
                                } else {
                                    continue;
                                }
                            } catch (Error e) {
                                throw e;
                            }
                        } else if (iCalculateStrategy == -1) {
                            if (this.pendingWakeup) {
                                iCalculateStrategy = epollWaitTimeboxed();
                                if (iCalculateStrategy == 0) {
                                    logger.warn("Missed eventfd write (not seen after > 1 second)");
                                    this.pendingWakeup = false;
                                    if (!hasTasks()) {
                                        jNextScheduledTaskDeadlineNanos = nextScheduledTaskDeadlineNanos();
                                        if (jNextScheduledTaskDeadlineNanos == AWAKE) {
                                            jNextScheduledTaskDeadlineNanos = Long.MAX_VALUE;
                                        }
                                        this.nextWakeupNanos.set(jNextScheduledTaskDeadlineNanos);
                                        if (!hasTasks()) {
                                            if (jNextScheduledTaskDeadlineNanos == j) {
                                                iCalculateStrategy = epollWaitNoTimerChange();
                                            } else {
                                                jEpollWait = epollWait(jNextScheduledTaskDeadlineNanos);
                                                iCalculateStrategy = Native.epollReady(jEpollWait);
                                                if (Native.epollTimerWasUsed(jEpollWait)) {
                                                    j = jNextScheduledTaskDeadlineNanos;
                                                } else {
                                                    j = Long.MAX_VALUE;
                                                }
                                            }
                                        }
                                        if (this.nextWakeupNanos.get() != AWAKE) {
                                            this.pendingWakeup = true;
                                        } else {
                                            this.pendingWakeup = true;
                                        }
                                    }
                                }
                            } else {
                                jNextScheduledTaskDeadlineNanos = nextScheduledTaskDeadlineNanos();
                                if (jNextScheduledTaskDeadlineNanos == AWAKE) {
                                    jNextScheduledTaskDeadlineNanos = Long.MAX_VALUE;
                                }
                                this.nextWakeupNanos.set(jNextScheduledTaskDeadlineNanos);
                                try {
                                    if (!hasTasks()) {
                                        if (jNextScheduledTaskDeadlineNanos == j) {
                                            iCalculateStrategy = epollWaitNoTimerChange();
                                        } else {
                                            jEpollWait = epollWait(jNextScheduledTaskDeadlineNanos);
                                            iCalculateStrategy = Native.epollReady(jEpollWait);
                                            if (Native.epollTimerWasUsed(jEpollWait)) {
                                                j = jNextScheduledTaskDeadlineNanos;
                                            } else {
                                                j = Long.MAX_VALUE;
                                            }
                                        }
                                    }
                                    if (this.nextWakeupNanos.get() != AWAKE || this.nextWakeupNanos.getAndSet(AWAKE) == AWAKE) {
                                        this.pendingWakeup = true;
                                    }
                                } catch (Throwable th) {
                                    if (this.nextWakeupNanos.get() == AWAKE || this.nextWakeupNanos.getAndSet(AWAKE) == AWAKE) {
                                        this.pendingWakeup = true;
                                    }
                                    throw th;
                                }
                            }
                        }
                        if (isShuttingDown()) {
                            closeAll();
                            if (confirmShutdown()) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    } catch (Error e2) {
                        throw e2;
                    }
                } catch (Throwable th2) {
                    handleLoopException(th2);
                }
                int i = this.ioRatio;
                if (i == 100) {
                    if (iCalculateStrategy > 0) {
                        try {
                            if (processReady(this.events, iCalculateStrategy)) {
                                j = Long.MAX_VALUE;
                            }
                        } catch (Throwable th3) {
                            runAllTasks();
                            throw th3;
                        }
                    }
                    runAllTasks();
                } else if (iCalculateStrategy > 0) {
                    long jNanoTime = System.nanoTime();
                    try {
                        if (processReady(this.events, iCalculateStrategy)) {
                            j = Long.MAX_VALUE;
                        }
                        runAllTasks(((System.nanoTime() - jNanoTime) * ((long) (100 - i))) / ((long) i));
                    } catch (Throwable th4) {
                        runAllTasks(((System.nanoTime() - jNanoTime) * ((long) (100 - i))) / ((long) i));
                        throw th4;
                    }
                } else {
                    runAllTasks(0L);
                }
                if (this.allowGrowing && iCalculateStrategy == this.events.length()) {
                    this.events.increase();
                }
            } catch (Error e3) {
                throw e3;
            } catch (Throwable th5) {
                try {
                    handleLoopException(th5);
                    try {
                        if (isShuttingDown()) {
                            closeAll();
                            if (confirmShutdown()) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    } catch (Error e4) {
                        throw e4;
                    }
                } catch (Throwable th6) {
                    try {
                        if (isShuttingDown()) {
                            closeAll();
                            if (confirmShutdown()) {
                                return;
                            }
                        }
                    } catch (Error e5) {
                        throw e5;
                    } catch (Throwable th7) {
                        handleLoopException(th7);
                    }
                    throw th6;
                }
            }
        }
    }

    public void setIoRatio(int i) {
        if (i <= 0 || i > 100) {
            ym5.a("ioRatio: ", i, " (expected: 0 < ioRatio <= 100)");
        } else {
            this.ioRatio = i;
        }
    }

    public void wakeup(boolean z) {
        if (z || this.nextWakeupNanos.getAndSet(AWAKE) == AWAKE) {
            return;
        }
        Native.eventFdWrite(this.eventFd.intValue(), 1L);
    }

    public Queue<Runnable> newTaskQueue(int i) {
        return newTaskQueue0(i);
    }
}
