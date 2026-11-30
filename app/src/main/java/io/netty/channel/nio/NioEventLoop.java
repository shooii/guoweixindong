package io.netty.channel.nio;

import defpackage.k0;
import defpackage.uk5;
import defpackage.xm5;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.EventLoopException;
import io.netty.channel.EventLoopTaskQueueFactory;
import io.netty.channel.SelectStrategy;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.channel.SingleThreadEventLoop$ChannelsReadOnlyIterator;
import io.netty.util.IntSupplier;
import io.netty.util.concurrent.AbstractScheduledEventExecutor;
import io.netty.util.concurrent.RejectedExecutionHandler;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelector;
import java.nio.channels.spi.SelectorProvider;
import java.security.AccessController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class NioEventLoop extends SingleThreadEventLoop {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long AWAKE = -1;
    private static final int CLEANUP_INTERVAL = 256;
    private static final boolean DISABLE_KEY_SET_OPTIMIZATION;
    private static final int MIN_PREMATURE_SELECTOR_RETURNS = 3;
    private static final long NONE = Long.MAX_VALUE;
    private static final int SELECTOR_AUTO_REBUILD_THRESHOLD;
    private static final InternalLogger logger;
    private int cancelledKeys;
    private volatile int ioRatio;
    private boolean needsToSelectAgain;
    private final AtomicLong nextWakeupNanos;
    private final SelectorProvider provider;
    private final IntSupplier selectNowSupplier;
    private final SelectStrategy selectStrategy;
    private SelectedSelectionKeySet selectedKeys;
    private Selector selector;
    private Selector unwrappedSelector;

    static {
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance(NioEventLoop.class);
        logger = internalLoggerFactory;
        DISABLE_KEY_SET_OPTIMIZATION = SystemPropertyUtil.getBoolean("io.netty.noKeySetOptimization", false);
        if (PlatformDependent.javaVersion() < 7 && SystemPropertyUtil.get("sun.nio.ch.bugLevel") == null) {
            try {
                AccessController.doPrivileged(new NioEventLoop$2());
            } catch (SecurityException e) {
                InternalLogger internalLogger = logger;
                internalLogger.debug("Unable to get/set System Property: sun.nio.ch.bugLevel", e);
                internalLoggerFactory = internalLogger;
            }
        }
        int i = SystemPropertyUtil.getInt("io.netty.selectorAutoRebuildThreshold", 512);
        int i2 = i >= 3 ? i : 0;
        SELECTOR_AUTO_REBUILD_THRESHOLD = i2;
        if (internalLoggerFactory.isDebugEnabled()) {
            internalLoggerFactory.debug("-Dio.netty.noKeySetOptimization: {}", Boolean.valueOf(DISABLE_KEY_SET_OPTIMIZATION));
            internalLoggerFactory.debug("-Dio.netty.selectorAutoRebuildThreshold: {}", Integer.valueOf(i2));
        }
    }

    public NioEventLoop(NioEventLoopGroup nioEventLoopGroup, Executor executor, SelectorProvider selectorProvider, SelectStrategy selectStrategy, RejectedExecutionHandler rejectedExecutionHandler, EventLoopTaskQueueFactory eventLoopTaskQueueFactory, EventLoopTaskQueueFactory eventLoopTaskQueueFactory2) {
        super(nioEventLoopGroup, executor, false, newTaskQueue(eventLoopTaskQueueFactory), newTaskQueue(eventLoopTaskQueueFactory2), rejectedExecutionHandler);
        this.selectNowSupplier = new NioEventLoop$1(this);
        this.nextWakeupNanos = new AtomicLong(AWAKE);
        this.ioRatio = 50;
        this.provider = (SelectorProvider) ObjectUtil.checkNotNull(selectorProvider, "selectorProvider");
        this.selectStrategy = (SelectStrategy) ObjectUtil.checkNotNull(selectStrategy, "selectStrategy");
        NioEventLoop$SelectorTuple nioEventLoop$SelectorTupleOpenSelector = openSelector();
        this.selector = nioEventLoop$SelectorTupleOpenSelector.selector;
        this.unwrappedSelector = nioEventLoop$SelectorTupleOpenSelector.unwrappedSelector;
    }

    public static /* synthetic */ void access$000(NioEventLoop nioEventLoop, SelectableChannel selectableChannel, int i, NioTask nioTask) {
        nioEventLoop.register0(selectableChannel, i, nioTask);
    }

    public static /* synthetic */ void access$100(NioEventLoop nioEventLoop) {
        nioEventLoop.rebuildSelector0();
    }

    private void closeAll() {
        selectAgain();
        Set<SelectionKey> setKeys = this.selector.keys();
        ArrayList arrayList = new ArrayList(setKeys.size());
        for (SelectionKey selectionKey : setKeys) {
            Object objAttachment = selectionKey.attachment();
            if (objAttachment instanceof AbstractNioChannel) {
                arrayList.add((AbstractNioChannel) objAttachment);
            } else {
                selectionKey.cancel();
                invokeChannelUnregistered((NioTask) objAttachment, selectionKey, null);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            AbstractNioChannel abstractNioChannel = (AbstractNioChannel) obj;
            abstractNioChannel.unsafe().close(abstractNioChannel.unsafe().voidPromise());
        }
    }

    private static void handleLoopException(Throwable th) {
        logger.warn("Unexpected exception in the selector loop.", th);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException unused) {
        }
    }

    private static void invokeChannelUnregistered(NioTask<SelectableChannel> nioTask, SelectionKey selectionKey, Throwable th) {
        try {
            nioTask.channelUnregistered(selectionKey.channel(), th);
        } catch (Exception e) {
            logger.warn("Unexpected exception while running NioTask.channelUnregistered()", e);
        }
    }

    private static Queue<Runnable> newTaskQueue(EventLoopTaskQueueFactory eventLoopTaskQueueFactory) {
        return eventLoopTaskQueueFactory == null ? newTaskQueue0(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS) : eventLoopTaskQueueFactory.newTaskQueue(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS);
    }

    private static Queue<Runnable> newTaskQueue0(int i) {
        return i == Integer.MAX_VALUE ? PlatformDependent.newMpscQueue() : PlatformDependent.newMpscQueue(i);
    }

    private NioEventLoop$SelectorTuple openSelector() {
        try {
            AbstractSelector abstractSelectorOpenSelector = this.provider.openSelector();
            if (DISABLE_KEY_SET_OPTIMIZATION) {
                return new NioEventLoop$SelectorTuple(abstractSelectorOpenSelector);
            }
            Object objDoPrivileged = AccessController.doPrivileged(new NioEventLoop$3(this));
            if (objDoPrivileged instanceof Class) {
                Class cls = (Class) objDoPrivileged;
                if (cls.isAssignableFrom(abstractSelectorOpenSelector.getClass())) {
                    SelectedSelectionKeySet selectedSelectionKeySet = new SelectedSelectionKeySet();
                    Object objDoPrivileged2 = AccessController.doPrivileged(new NioEventLoop$4(this, cls, abstractSelectorOpenSelector, selectedSelectionKeySet));
                    if (!(objDoPrivileged2 instanceof Exception)) {
                        this.selectedKeys = selectedSelectionKeySet;
                        logger.trace("instrumented a special java.util.Set into: {}", abstractSelectorOpenSelector);
                        return new NioEventLoop$SelectorTuple(abstractSelectorOpenSelector, new SelectedSelectionKeySetSelector(abstractSelectorOpenSelector, selectedSelectionKeySet));
                    }
                    this.selectedKeys = null;
                    logger.trace("failed to instrument a special java.util.Set into: {}", abstractSelectorOpenSelector, (Exception) objDoPrivileged2);
                    return new NioEventLoop$SelectorTuple(abstractSelectorOpenSelector);
                }
            }
            if (objDoPrivileged instanceof Throwable) {
                logger.trace("failed to instrument a special java.util.Set into: {}", abstractSelectorOpenSelector, (Throwable) objDoPrivileged);
            }
            return new NioEventLoop$SelectorTuple(abstractSelectorOpenSelector);
        } catch (IOException e) {
            throw new ChannelException("failed to open a new selector", e);
        }
    }

    private void processSelectedKey(SelectionKey selectionKey, AbstractNioChannel abstractNioChannel) {
        AbstractNioChannel$NioUnsafe abstractNioChannel$NioUnsafeUnsafe = abstractNioChannel.unsafe();
        if (!selectionKey.isValid()) {
            try {
                if (abstractNioChannel.m166eventLoop() == this) {
                    abstractNioChannel$NioUnsafeUnsafe.close(abstractNioChannel$NioUnsafeUnsafe.voidPromise());
                    return;
                }
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        try {
            int i = selectionKey.readyOps();
            if ((i & 8) != 0) {
                selectionKey.interestOps(selectionKey.interestOps() & (-9));
                abstractNioChannel$NioUnsafeUnsafe.finishConnect();
            }
            if ((i & 4) != 0) {
                abstractNioChannel$NioUnsafeUnsafe.forceFlush();
            }
            if ((i & 17) == 0 && i != 0) {
                return;
            }
            abstractNioChannel$NioUnsafeUnsafe.read();
        } catch (CancelledKeyException unused2) {
            abstractNioChannel$NioUnsafeUnsafe.close(abstractNioChannel$NioUnsafeUnsafe.voidPromise());
        }
    }

    private void processSelectedKeys() {
        if (this.selectedKeys != null) {
            processSelectedKeysOptimized();
        } else {
            processSelectedKeysPlain(this.selector.selectedKeys());
        }
    }

    private void processSelectedKeysOptimized() {
        int i = 0;
        while (true) {
            SelectedSelectionKeySet selectedSelectionKeySet = this.selectedKeys;
            if (i >= selectedSelectionKeySet.size) {
                return;
            }
            SelectionKey[] selectionKeyArr = selectedSelectionKeySet.keys;
            SelectionKey selectionKey = selectionKeyArr[i];
            selectionKeyArr[i] = null;
            Object objAttachment = selectionKey.attachment();
            if (objAttachment instanceof AbstractNioChannel) {
                processSelectedKey(selectionKey, (AbstractNioChannel) objAttachment);
            } else {
                processSelectedKey(selectionKey, (NioTask<SelectableChannel>) objAttachment);
            }
            if (this.needsToSelectAgain) {
                this.selectedKeys.reset(i + 1);
                selectAgain();
                i = -1;
            }
            i++;
        }
    }

    private void processSelectedKeysPlain(Set<SelectionKey> set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator<SelectionKey> it = set.iterator();
        while (true) {
            SelectionKey next = it.next();
            Object objAttachment = next.attachment();
            it.remove();
            if (objAttachment instanceof AbstractNioChannel) {
                processSelectedKey(next, (AbstractNioChannel) objAttachment);
            } else {
                processSelectedKey(next, (NioTask<SelectableChannel>) objAttachment);
            }
            if (!it.hasNext()) {
                return;
            }
            if (this.needsToSelectAgain) {
                selectAgain();
                Set<SelectionKey> setSelectedKeys = this.selector.selectedKeys();
                if (setSelectedKeys.isEmpty()) {
                    return;
                } else {
                    it = setSelectedKeys.iterator();
                }
            }
        }
    }

    private void rebuildSelector0() {
        Selector selector = this.selector;
        if (selector == null) {
            return;
        }
        try {
            NioEventLoop$SelectorTuple nioEventLoop$SelectorTupleOpenSelector = openSelector();
            int i = 0;
            for (SelectionKey selectionKey : selector.keys()) {
                Object objAttachment = selectionKey.attachment();
                try {
                    if (selectionKey.isValid() && selectionKey.channel().keyFor(nioEventLoop$SelectorTupleOpenSelector.unwrappedSelector) == null) {
                        int iInterestOps = selectionKey.interestOps();
                        selectionKey.cancel();
                        SelectionKey selectionKeyRegister = selectionKey.channel().register(nioEventLoop$SelectorTupleOpenSelector.unwrappedSelector, iInterestOps, objAttachment);
                        if (objAttachment instanceof AbstractNioChannel) {
                            ((AbstractNioChannel) objAttachment).selectionKey = selectionKeyRegister;
                        }
                        i++;
                    }
                } catch (Exception e) {
                    logger.warn("Failed to re-register a Channel to the new Selector.", e);
                    if (objAttachment instanceof AbstractNioChannel) {
                        AbstractNioChannel abstractNioChannel = (AbstractNioChannel) objAttachment;
                        abstractNioChannel.unsafe().close(abstractNioChannel.unsafe().voidPromise());
                    } else {
                        invokeChannelUnregistered((NioTask) objAttachment, selectionKey, e);
                    }
                }
            }
            this.selector = nioEventLoop$SelectorTupleOpenSelector.selector;
            this.unwrappedSelector = nioEventLoop$SelectorTupleOpenSelector.unwrappedSelector;
            try {
                selector.close();
            } catch (Throwable th) {
                if (logger.isWarnEnabled()) {
                    logger.warn("Failed to close the old Selector.", th);
                }
            }
            InternalLogger internalLogger = logger;
            if (internalLogger.isInfoEnabled()) {
                internalLogger.info("Migrated " + i + " channel(s) to the new Selector.");
            }
        } catch (Exception e2) {
            logger.warn("Failed to create a new Selector.", e2);
        }
    }

    private void register0(SelectableChannel selectableChannel, int i, NioTask<?> nioTask) {
        try {
            selectableChannel.register(this.unwrappedSelector, i, nioTask);
        } catch (Exception e) {
            throw new EventLoopException("failed to register a channel", e);
        }
    }

    private int select(long j) throws IOException {
        if (j == NONE) {
            return this.selector.select();
        }
        long jDeadlineToDelayNanos = AbstractScheduledEventExecutor.deadlineToDelayNanos(j + 995000) / 1000000;
        Selector selector = this.selector;
        return jDeadlineToDelayNanos <= 0 ? selector.selectNow() : selector.select(jDeadlineToDelayNanos);
    }

    private void selectAgain() {
        this.needsToSelectAgain = false;
        try {
            this.selector.selectNow();
        } catch (Throwable th) {
            logger.warn("Failed to update SelectionKeys.", th);
        }
    }

    private boolean unexpectedSelectorWakeup(int i) {
        if (Thread.interrupted()) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("Selector.select() returned prematurely because Thread.currentThread().interrupt() was called. Use NioEventLoop.shutdownGracefully() to shutdown the NioEventLoop.");
            }
            return true;
        }
        int i2 = SELECTOR_AUTO_REBUILD_THRESHOLD;
        if (i2 <= 0 || i < i2) {
            return false;
        }
        logger.warn("Selector.select() returned prematurely {} times in a row; rebuilding Selector {}.", Integer.valueOf(i), this.selector);
        rebuildSelector();
        return true;
    }

    public boolean afterScheduledTaskSubmitted(long j) {
        return j < this.nextWakeupNanos.get();
    }

    public boolean beforeScheduledTaskSubmitted(long j) {
        return j < this.nextWakeupNanos.get();
    }

    public void cancel(SelectionKey selectionKey) {
        selectionKey.cancel();
        int i = this.cancelledKeys + 1;
        this.cancelledKeys = i;
        if (i >= 256) {
            this.cancelledKeys = 0;
            this.needsToSelectAgain = true;
        }
    }

    public void cleanup() {
        try {
            this.selector.close();
        } catch (IOException e) {
            logger.warn("Failed to close a selector.", e);
        }
    }

    public int getIoRatio() {
        return this.ioRatio;
    }

    public void rebuildSelector() {
        if (inEventLoop()) {
            rebuildSelector0();
        } else {
            execute(new NioEventLoop$6(this));
        }
    }

    public void register(SelectableChannel selectableChannel, int i, NioTask<?> nioTask) {
        ObjectUtil.checkNotNull(selectableChannel, "ch");
        if (i == 0) {
            xm5.a("interestOps must be non-zero.");
            return;
        }
        if (((~selectableChannel.validOps()) & i) != 0) {
            k0.a("invalid interestOps: ", i, "(validOps: ", selectableChannel.validOps());
            return;
        }
        ObjectUtil.checkNotNull(nioTask, "task");
        if (isShutdown()) {
            uk5.a("event loop shut down");
        } else {
            if (inEventLoop()) {
                register0(selectableChannel, i, nioTask);
                return;
            }
            try {
                submit(new NioEventLoop$5(this, selectableChannel, i, nioTask)).sync();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public int registeredChannels() {
        return this.selector.keys().size() - this.cancelledKeys;
    }

    public Iterator<Channel> registeredChannelsIterator() {
        Set<SelectionKey> setKeys = this.selector.keys();
        return setKeys.isEmpty() ? SingleThreadEventLoop$ChannelsReadOnlyIterator.empty() : new NioEventLoop$7(this, setKeys);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0127 A[Catch: all -> 0x0131, Error -> 0x0133, TRY_LEAVE, TryCatch #17 {Error -> 0x0133, all -> 0x0131, blocks: (B:103:0x0121, B:105:0x0127), top: B:158:0x0121 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0140 A[Catch: all -> 0x0135, TRY_LEAVE, TryCatch #18 {all -> 0x0135, blocks: (B:102:0x011e, B:115:0x0138, B:117:0x0140, B:114:0x0137, B:4:0x0002, B:33:0x0059, B:48:0x0077, B:60:0x00b0, B:65:0x00bb, B:67:0x00c3, B:40:0x006a, B:41:0x006d, B:50:0x007e, B:52:0x0085, B:54:0x0096, B:55:0x00a4, B:56:0x00a5, B:21:0x0030, B:24:0x003f, B:31:0x0052, B:85:0x00f3, B:86:0x00f8, B:87:0x00f9, B:88:0x00fc), top: B:143:0x011e, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0162 A[Catch: all -> 0x016c, Error -> 0x016f, TRY_LEAVE, TryCatch #21 {Error -> 0x016f, all -> 0x016c, blocks: (B:118:0x015c, B:120:0x0162), top: B:152:0x015c }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0001 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0001 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x007e A[Catch: all -> 0x006e, Error -> 0x0071, CancelledKeyException -> 0x0074, TRY_LEAVE, TryCatch #2 {Error -> 0x0071, blocks: (B:4:0x0002, B:33:0x0059, B:48:0x0077, B:60:0x00b0, B:65:0x00bb, B:67:0x00c3, B:40:0x006a, B:41:0x006d, B:50:0x007e, B:52:0x0085, B:54:0x0096, B:55:0x00a4, B:56:0x00a5, B:21:0x0030, B:24:0x003f, B:31:0x0052, B:85:0x00f3, B:86:0x00f8, B:87:0x00f9, B:88:0x00fc), top: B:137:0x0002, outer: #18 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5 A[Catch: all -> 0x006e, Error -> 0x0071, CancelledKeyException -> 0x0074, TryCatch #2 {Error -> 0x0071, blocks: (B:4:0x0002, B:33:0x0059, B:48:0x0077, B:60:0x00b0, B:65:0x00bb, B:67:0x00c3, B:40:0x006a, B:41:0x006d, B:50:0x007e, B:52:0x0085, B:54:0x0096, B:55:0x00a4, B:56:0x00a5, B:21:0x0030, B:24:0x003f, B:31:0x0052, B:85:0x00f3, B:86:0x00f8, B:87:0x00f9, B:88:0x00fc), top: B:137:0x0002, outer: #18 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb A[Catch: all -> 0x006e, Error -> 0x0071, CancelledKeyException -> 0x0074, TryCatch #2 {Error -> 0x0071, blocks: (B:4:0x0002, B:33:0x0059, B:48:0x0077, B:60:0x00b0, B:65:0x00bb, B:67:0x00c3, B:40:0x006a, B:41:0x006d, B:50:0x007e, B:52:0x0085, B:54:0x0096, B:55:0x00a4, B:56:0x00a5, B:21:0x0030, B:24:0x003f, B:31:0x0052, B:85:0x00f3, B:86:0x00f8, B:87:0x00f9, B:88:0x00fc), top: B:137:0x0002, outer: #18 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3 A[Catch: all -> 0x006e, Error -> 0x0071, CancelledKeyException -> 0x0074, TRY_LEAVE, TryCatch #2 {Error -> 0x0071, blocks: (B:4:0x0002, B:33:0x0059, B:48:0x0077, B:60:0x00b0, B:65:0x00bb, B:67:0x00c3, B:40:0x006a, B:41:0x006d, B:50:0x007e, B:52:0x0085, B:54:0x0096, B:55:0x00a4, B:56:0x00a5, B:21:0x0030, B:24:0x003f, B:31:0x0052, B:85:0x00f3, B:86:0x00f8, B:87:0x00f9, B:88:0x00fc), top: B:137:0x0002, outer: #18 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5 A[Catch: all -> 0x00e0, Error -> 0x00e7, TRY_LEAVE, TryCatch #24 {Error -> 0x00e7, all -> 0x00e0, blocks: (B:69:0x00cf, B:71:0x00d5), top: B:146:0x00cf }] */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x0140, please report this as an issue */
    public void run() {
        int i;
        Throwable th;
        CancelledKeyException e;
        InternalLogger internalLogger;
        int i2;
        boolean zRunAllTasks;
        long jNanoTime;
        InternalLogger internalLogger2;
        long jNextScheduledTaskDeadlineNanos;
        while (true) {
            int i3 = 0;
            while (true) {
                try {
                    try {
                        try {
                            int iCalculateStrategy = this.selectStrategy.calculateStrategy(this.selectNowSupplier, hasTasks());
                            try {
                                try {
                                    try {
                                        if (iCalculateStrategy != -3) {
                                            if (iCalculateStrategy != -2) {
                                                if (iCalculateStrategy == -1) {
                                                }
                                                i = i3 + 1;
                                                this.cancelledKeys = 0;
                                                this.needsToSelectAgain = false;
                                                i2 = this.ioRatio;
                                                if (i2 == 100) {
                                                    if (iCalculateStrategy > 0) {
                                                        try {
                                                            processSelectedKeys();
                                                        } catch (Throwable th2) {
                                                            runAllTasks();
                                                            throw th2;
                                                        }
                                                    }
                                                    zRunAllTasks = runAllTasks();
                                                } else if (iCalculateStrategy > 0) {
                                                    jNanoTime = System.nanoTime();
                                                    try {
                                                        processSelectedKeys();
                                                        zRunAllTasks = runAllTasks(((System.nanoTime() - jNanoTime) * ((long) (100 - i2))) / ((long) i2));
                                                    } catch (Throwable th3) {
                                                        runAllTasks(((System.nanoTime() - jNanoTime) * ((long) (100 - i2))) / ((long) i2));
                                                        throw th3;
                                                    }
                                                } else {
                                                    zRunAllTasks = runAllTasks(0L);
                                                }
                                                if (zRunAllTasks && iCalculateStrategy <= 0) {
                                                    if (unexpectedSelectorWakeup(i)) {
                                                    }
                                                    if (isShuttingDown()) {
                                                        closeAll();
                                                        if (confirmShutdown()) {
                                                            return;
                                                        }
                                                    }
                                                    i3 = i;
                                                } else if (i > 3) {
                                                    internalLogger2 = logger;
                                                    if (internalLogger2.isDebugEnabled()) {
                                                        internalLogger2.debug("Selector.select() returned prematurely {} times in a row for Selector {}.", Integer.valueOf(i3), this.selector);
                                                    }
                                                }
                                                i = 0;
                                                if (isShuttingDown()) {
                                                    closeAll();
                                                    if (confirmShutdown()) {
                                                        return;
                                                    }
                                                }
                                                i3 = i;
                                            } else {
                                                try {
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
                                                } catch (Throwable th4) {
                                                    handleLoopException(th4);
                                                }
                                            }
                                        }
                                        if (isShuttingDown()) {
                                            closeAll();
                                            if (confirmShutdown()) {
                                                return;
                                            }
                                        }
                                    } catch (Error e3) {
                                        throw e3;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        handleLoopException(th);
                                    }
                                    this.cancelledKeys = 0;
                                    this.needsToSelectAgain = false;
                                    i2 = this.ioRatio;
                                    if (i2 == 100) {
                                        if (iCalculateStrategy > 0) {
                                            processSelectedKeys();
                                        }
                                        zRunAllTasks = runAllTasks();
                                    } else if (iCalculateStrategy > 0) {
                                        jNanoTime = System.nanoTime();
                                        processSelectedKeys();
                                        zRunAllTasks = runAllTasks(((System.nanoTime() - jNanoTime) * ((long) (100 - i2))) / ((long) i2));
                                    } else {
                                        zRunAllTasks = runAllTasks(0L);
                                    }
                                    if (zRunAllTasks) {
                                        if (i > 3) {
                                            internalLogger2 = logger;
                                            if (internalLogger2.isDebugEnabled()) {
                                                internalLogger2.debug("Selector.select() returned prematurely {} times in a row for Selector {}.", Integer.valueOf(i3), this.selector);
                                            }
                                        }
                                        i = 0;
                                    } else {
                                        if (i > 3) {
                                            internalLogger2 = logger;
                                            if (internalLogger2.isDebugEnabled()) {
                                                internalLogger2.debug("Selector.select() returned prematurely {} times in a row for Selector {}.", Integer.valueOf(i3), this.selector);
                                            }
                                        }
                                        i = 0;
                                    }
                                } catch (CancelledKeyException e4) {
                                    e = e4;
                                    internalLogger = logger;
                                    if (internalLogger.isDebugEnabled()) {
                                        internalLogger.debug(CancelledKeyException.class.getSimpleName() + " raised by a Selector {} - JDK bug?", this.selector, e);
                                    }
                                    try {
                                        if (isShuttingDown()) {
                                            closeAll();
                                            if (confirmShutdown()) {
                                                return;
                                            }
                                        }
                                    } catch (Error e5) {
                                        throw e5;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        handleLoopException(th);
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    try {
                                        handleLoopException(th);
                                        try {
                                            if (isShuttingDown()) {
                                                closeAll();
                                                if (confirmShutdown()) {
                                                    return;
                                                }
                                            }
                                        } catch (Error e6) {
                                            throw e6;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            handleLoopException(th);
                                        }
                                    } catch (Throwable th9) {
                                        try {
                                            if (isShuttingDown()) {
                                                closeAll();
                                                if (confirmShutdown()) {
                                                    return;
                                                }
                                            }
                                        } catch (Error e7) {
                                            throw e7;
                                        } catch (Throwable th10) {
                                            handleLoopException(th10);
                                        }
                                        throw th9;
                                    }
                                }
                                if (!hasTasks()) {
                                    iCalculateStrategy = select(jNextScheduledTaskDeadlineNanos);
                                }
                                this.nextWakeupNanos.lazySet(AWAKE);
                                i = i3 + 1;
                            } catch (Throwable th11) {
                                this.nextWakeupNanos.lazySet(AWAKE);
                                throw th11;
                            }
                            jNextScheduledTaskDeadlineNanos = nextScheduledTaskDeadlineNanos();
                            if (jNextScheduledTaskDeadlineNanos == AWAKE) {
                                jNextScheduledTaskDeadlineNanos = NONE;
                            }
                            this.nextWakeupNanos.set(jNextScheduledTaskDeadlineNanos);
                        } catch (Error e8) {
                            throw e8;
                        }
                    } catch (IOException e9) {
                        rebuildSelector0();
                        try {
                            handleLoopException(e9);
                            if (isShuttingDown()) {
                                closeAll();
                                if (confirmShutdown()) {
                                    return;
                                }
                            } else {
                                continue;
                            }
                        } catch (CancelledKeyException e10) {
                            e = e10;
                            i = 0;
                            internalLogger = logger;
                            if (internalLogger.isDebugEnabled()) {
                                internalLogger.debug(CancelledKeyException.class.getSimpleName() + " raised by a Selector {} - JDK bug?", this.selector, e);
                            }
                            if (isShuttingDown()) {
                                closeAll();
                                if (confirmShutdown()) {
                                    return;
                                }
                            }
                            i3 = i;
                        } catch (Throwable th12) {
                            th = th12;
                            i = 0;
                            handleLoopException(th);
                            if (isShuttingDown()) {
                                closeAll();
                                if (confirmShutdown()) {
                                    return;
                                }
                            }
                            i3 = i;
                        }
                    }
                } catch (CancelledKeyException e11) {
                    i = i3;
                    e = e11;
                } catch (Throwable th13) {
                    i = i3;
                    th = th13;
                }
                i3 = i;
            }
            try {
                if (isShuttingDown()) {
                    closeAll();
                    if (confirmShutdown()) {
                        return;
                    }
                } else {
                    continue;
                }
            } catch (Error e12) {
                throw e12;
            } catch (Throwable th14) {
                handleLoopException(th14);
            }
        }
    }

    public int selectNow() throws IOException {
        return this.selector.selectNow();
    }

    public SelectorProvider selectorProvider() {
        return this.provider;
    }

    public void setIoRatio(int i) {
        if (i <= 0 || i > 100) {
            ym5.a("ioRatio: ", i, " (expected: 0 < ioRatio <= 100)");
        } else {
            this.ioRatio = i;
        }
    }

    public Selector unwrappedSelector() {
        return this.unwrappedSelector;
    }

    public void wakeup(boolean z) {
        if (z || this.nextWakeupNanos.getAndSet(AWAKE) == AWAKE) {
            return;
        }
        this.selector.wakeup();
    }

    public Queue<Runnable> newTaskQueue(int i) {
        return newTaskQueue0(i);
    }

    private static void processSelectedKey(SelectionKey selectionKey, NioTask<SelectableChannel> nioTask) {
        try {
            try {
                nioTask.channelReady(selectionKey.channel(), selectionKey);
                if (selectionKey.isValid()) {
                    return;
                }
                invokeChannelUnregistered(nioTask, selectionKey, null);
            } catch (Exception e) {
                selectionKey.cancel();
                invokeChannelUnregistered(nioTask, selectionKey, e);
            }
        } catch (Throwable th) {
            selectionKey.cancel();
            invokeChannelUnregistered(nioTask, selectionKey, null);
            throw th;
        }
    }
}
