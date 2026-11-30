package io.netty.channel.epoll;

import defpackage.nv3;
import defpackage.xm5;
import io.netty.buffer.ByteBuf;
import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultFileRegion;
import io.netty.channel.FileRegion;
import io.netty.channel.socket.DuplexChannel;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.IovArray;
import io.netty.channel.unix.UnixChannelUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.OrderedEventExecutor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.WritableByteChannel;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AbstractEpollStreamChannel extends AbstractEpollChannel implements DuplexChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private WritableByteChannel byteChannel;
    private final Runnable flushTask;
    private FileDescriptor pipeIn;
    private FileDescriptor pipeOut;
    private volatile Queue<AbstractEpollStreamChannel$SpliceInTask> spliceQueue;
    private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
    private static final String EXPECTED_TYPES = " (expected: " + StringUtil.simpleClassName(ByteBuf.class) + ", " + StringUtil.simpleClassName(DefaultFileRegion.class) + ')';
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(AbstractEpollStreamChannel.class);

    public AbstractEpollStreamChannel(Channel channel, LinuxSocket linuxSocket) {
        super(channel, linuxSocket, true);
        this.flushTask = new AbstractEpollStreamChannel$1(this);
        this.flags |= Native.EPOLLRDHUP;
    }

    public static /* synthetic */ void access$000(AbstractEpollStreamChannel abstractEpollStreamChannel) {
        abstractEpollStreamChannel.clearSpliceQueue();
    }

    public static /* synthetic */ void access$100(AbstractEpollStreamChannel abstractEpollStreamChannel, ChannelPromise channelPromise) {
        abstractEpollStreamChannel.shutdownInput0(channelPromise);
    }

    public static /* synthetic */ void access$200(AbstractEpollStreamChannel abstractEpollStreamChannel, ChannelFuture channelFuture, ChannelPromise channelPromise) {
        abstractEpollStreamChannel.shutdownOutputDone(channelFuture, channelPromise);
    }

    public static /* synthetic */ void access$300(ChannelFuture channelFuture, ChannelFuture channelFuture2, ChannelPromise channelPromise) {
        shutdownDone(channelFuture, channelFuture2, channelPromise);
    }

    public static /* synthetic */ Queue access$400(AbstractEpollStreamChannel abstractEpollStreamChannel) {
        return abstractEpollStreamChannel.spliceQueue;
    }

    public static /* synthetic */ FileDescriptor access$500(AbstractEpollStreamChannel abstractEpollStreamChannel) {
        return abstractEpollStreamChannel.pipeOut;
    }

    public static /* synthetic */ FileDescriptor access$502(AbstractEpollStreamChannel abstractEpollStreamChannel, FileDescriptor fileDescriptor) {
        abstractEpollStreamChannel.pipeOut = fileDescriptor;
        return fileDescriptor;
    }

    public static /* synthetic */ FileDescriptor access$600(AbstractEpollStreamChannel abstractEpollStreamChannel) {
        return abstractEpollStreamChannel.pipeIn;
    }

    public static /* synthetic */ FileDescriptor access$602(AbstractEpollStreamChannel abstractEpollStreamChannel, FileDescriptor fileDescriptor) {
        abstractEpollStreamChannel.pipeIn = fileDescriptor;
        return fileDescriptor;
    }

    public static /* synthetic */ void access$700(FileDescriptor fileDescriptor) {
        safeClosePipe(fileDescriptor);
    }

    private void addToSpliceQueue(AbstractEpollStreamChannel$SpliceInTask abstractEpollStreamChannel$SpliceInTask) {
        Queue<AbstractEpollStreamChannel$SpliceInTask> queueNewMpscQueue = this.spliceQueue;
        if (queueNewMpscQueue == null) {
            synchronized (this) {
                try {
                    queueNewMpscQueue = this.spliceQueue;
                    if (queueNewMpscQueue == null) {
                        queueNewMpscQueue = PlatformDependent.newMpscQueue();
                        this.spliceQueue = queueNewMpscQueue;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        queueNewMpscQueue.add(abstractEpollStreamChannel$SpliceInTask);
    }

    private void adjustMaxBytesPerGatheringWrite(long j, long j2, long j3) {
        if (j == j2) {
            long j4 = j << 1;
            if (j4 > j3) {
                mo155config().setMaxBytesPerGatheringWrite(j4);
                return;
            }
            return;
        }
        if (j > 4096) {
            long j5 = j >>> 1;
            if (j2 < j5) {
                mo155config().setMaxBytesPerGatheringWrite(j5);
            }
        }
    }

    private void clearSpliceQueue() {
        Queue<AbstractEpollStreamChannel$SpliceInTask> queue = this.spliceQueue;
        if (queue == null) {
            return;
        }
        ClosedChannelException closedChannelException = null;
        while (true) {
            AbstractEpollStreamChannel$SpliceInTask abstractEpollStreamChannel$SpliceInTaskPoll = queue.poll();
            if (abstractEpollStreamChannel$SpliceInTaskPoll == null) {
                return;
            }
            if (closedChannelException == null) {
                closedChannelException = new ClosedChannelException();
            }
            abstractEpollStreamChannel$SpliceInTaskPoll.promise.tryFailure(closedChannelException);
        }
    }

    private int doWriteMultiple(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        long maxBytesPerGatheringWrite = mo155config().getMaxBytesPerGatheringWrite();
        IovArray iovArrayCleanIovArray = ((EpollEventLoop) eventLoop()).cleanIovArray();
        iovArrayCleanIovArray.maxBytes(maxBytesPerGatheringWrite);
        channelOutboundBuffer.forEachFlushedMessage(iovArrayCleanIovArray);
        if (iovArrayCleanIovArray.count() >= 1) {
            return writeBytesMultiple(channelOutboundBuffer, iovArrayCleanIovArray);
        }
        channelOutboundBuffer.removeBytes(0L);
        return 0;
    }

    private void failSpliceIfClosed(ChannelPromise channelPromise) {
        if (isOpen() || !channelPromise.tryFailure(new ClosedChannelException())) {
            return;
        }
        eventLoop().execute(new AbstractEpollStreamChannel$2(this));
    }

    private static void safeClosePipe(FileDescriptor fileDescriptor) {
        if (fileDescriptor != null) {
            try {
                fileDescriptor.close();
            } catch (IOException e) {
                logger.warn("Error while closing a pipe", e);
            }
        }
    }

    private static void shutdownDone(ChannelFuture channelFuture, ChannelFuture channelFuture2, ChannelPromise channelPromise) {
        Throwable thCause = channelFuture.cause();
        Throwable thCause2 = channelFuture2.cause();
        if (thCause != null) {
            if (thCause2 != null) {
                logger.debug("Exception suppressed because a previous exception occurred.", thCause2);
            }
            channelPromise.setFailure(thCause);
        } else if (thCause2 != null) {
            channelPromise.setFailure(thCause2);
        } else {
            channelPromise.setSuccess();
        }
    }

    private void shutdownInput0(ChannelPromise channelPromise) {
        try {
            this.socket.shutdown(true, false);
            channelPromise.setSuccess();
        } catch (Throwable th) {
            channelPromise.setFailure(th);
        }
    }

    private void shutdownOutputDone(ChannelFuture channelFuture, ChannelPromise channelPromise) {
        ChannelFuture channelFutureShutdownInput = shutdownInput();
        if (channelFutureShutdownInput.isDone()) {
            shutdownDone(channelFuture, channelFutureShutdownInput, channelPromise);
        } else {
            channelFutureShutdownInput.addListener((GenericFutureListener<? extends Future<? super Void>>) new AbstractEpollStreamChannel$7(this, channelFuture, channelPromise));
        }
    }

    private int writeBytes(ChannelOutboundBuffer channelOutboundBuffer, ByteBuf byteBuf) throws Exception {
        int i = byteBuf.readableBytes();
        if (i == 0) {
            channelOutboundBuffer.remove();
            return 0;
        }
        if (byteBuf.hasMemoryAddress() || byteBuf.nioBufferCount() == 1) {
            return doWriteBytes(channelOutboundBuffer, byteBuf);
        }
        ByteBuffer[] byteBufferArrNioBuffers = byteBuf.nioBuffers();
        return writeBytesMultiple(channelOutboundBuffer, byteBufferArrNioBuffers, byteBufferArrNioBuffers.length, i, mo155config().getMaxBytesPerGatheringWrite());
    }

    private int writeBytesMultiple(ChannelOutboundBuffer channelOutboundBuffer, IovArray iovArray) throws IOException {
        long size = iovArray.size();
        long jWritevAddresses = this.socket.writevAddresses(iovArray.memoryAddress(0), iovArray.count());
        if (jWritevAddresses <= 0) {
            return Integer.MAX_VALUE;
        }
        adjustMaxBytesPerGatheringWrite(size, jWritevAddresses, iovArray.maxBytes());
        channelOutboundBuffer.removeBytes(jWritevAddresses);
        return 1;
    }

    private int writeDefaultFileRegion(ChannelOutboundBuffer channelOutboundBuffer, DefaultFileRegion defaultFileRegion) throws Exception {
        long jTransferred = defaultFileRegion.transferred();
        long jCount = defaultFileRegion.count();
        if (jTransferred >= jCount) {
            channelOutboundBuffer.remove();
            return 0;
        }
        long jSendFile = this.socket.sendFile(defaultFileRegion, defaultFileRegion.position(), jTransferred, jCount - jTransferred);
        if (jSendFile <= 0) {
            if (jSendFile != 0) {
                return Integer.MAX_VALUE;
            }
            validateFileRegion(defaultFileRegion, jTransferred);
            return Integer.MAX_VALUE;
        }
        channelOutboundBuffer.progress(jSendFile);
        if (defaultFileRegion.transferred() < jCount) {
            return 1;
        }
        channelOutboundBuffer.remove();
        return 1;
    }

    private int writeFileRegion(ChannelOutboundBuffer channelOutboundBuffer, FileRegion fileRegion) throws Exception {
        if (fileRegion.transferred() >= fileRegion.count()) {
            channelOutboundBuffer.remove();
            return 0;
        }
        WritableByteChannel abstractEpollStreamChannel$EpollSocketWritableByteChannel = this.byteChannel;
        if (abstractEpollStreamChannel$EpollSocketWritableByteChannel == null) {
            abstractEpollStreamChannel$EpollSocketWritableByteChannel = new AbstractEpollStreamChannel$EpollSocketWritableByteChannel(this);
            this.byteChannel = abstractEpollStreamChannel$EpollSocketWritableByteChannel;
        }
        long jTransferTo = fileRegion.transferTo(abstractEpollStreamChannel$EpollSocketWritableByteChannel, fileRegion.transferred());
        if (jTransferTo <= 0) {
            return Integer.MAX_VALUE;
        }
        channelOutboundBuffer.progress(jTransferTo);
        if (fileRegion.transferred() < fileRegion.count()) {
            return 1;
        }
        channelOutboundBuffer.remove();
        return 1;
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel, io.netty.channel.AbstractChannel
    public void doClose() throws Exception {
        try {
            super.doClose();
        } finally {
            safeClosePipe(this.pipeIn);
            safeClosePipe(this.pipeOut);
            clearSpliceQueue();
        }
    }

    @Override // io.netty.channel.AbstractChannel
    public final void doShutdownOutput() throws Exception {
        this.socket.shutdown(false, true);
    }

    @Override // io.netty.channel.AbstractChannel
    public void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        int iDoWriteSingle;
        int writeSpinCount = mo155config().getWriteSpinCount();
        do {
            int size = channelOutboundBuffer.size();
            if (size > 1 && (channelOutboundBuffer.current() instanceof ByteBuf)) {
                iDoWriteSingle = doWriteMultiple(channelOutboundBuffer);
            } else {
                if (size == 0) {
                    clearFlag(Native.EPOLLOUT);
                    return;
                }
                iDoWriteSingle = doWriteSingle(channelOutboundBuffer);
            }
            writeSpinCount -= iDoWriteSingle;
        } while (writeSpinCount > 0);
        if (writeSpinCount != 0) {
            setFlag(Native.EPOLLOUT);
        } else {
            clearFlag(Native.EPOLLOUT);
            eventLoop().execute(this.flushTask);
        }
    }

    public int doWriteSingle(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        Object objCurrent = channelOutboundBuffer.current();
        if (objCurrent instanceof ByteBuf) {
            return writeBytes(channelOutboundBuffer, (ByteBuf) objCurrent);
        }
        if (objCurrent instanceof DefaultFileRegion) {
            return writeDefaultFileRegion(channelOutboundBuffer, (DefaultFileRegion) objCurrent);
        }
        if (objCurrent instanceof FileRegion) {
            return writeFileRegion(channelOutboundBuffer, (FileRegion) objCurrent);
        }
        if (!(objCurrent instanceof AbstractEpollStreamChannel$SpliceOutTask)) {
            nv3.a();
            return 0;
        }
        if (!((AbstractEpollStreamChannel$SpliceOutTask) objCurrent).spliceOut()) {
            return Integer.MAX_VALUE;
        }
        channelOutboundBuffer.remove();
        return 1;
    }

    @Override // io.netty.channel.AbstractChannel
    public Object filterOutboundMessage(Object obj) {
        if (obj instanceof ByteBuf) {
            ByteBuf byteBuf = (ByteBuf) obj;
            return UnixChannelUtil.isBufferCopyNeededForWrite(byteBuf) ? newDirectBuffer(byteBuf) : byteBuf;
        }
        if ((obj instanceof FileRegion) || (obj instanceof AbstractEpollStreamChannel$SpliceOutTask)) {
            return obj;
        }
        sg2.a("unsupported message type: ", StringUtil.simpleClassName(obj), EXPECTED_TYPES);
        return null;
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel
    public /* bridge */ /* synthetic */ boolean isActive() {
        return super.isActive();
    }

    @Override // io.netty.channel.socket.DuplexChannel
    public boolean isInputShutdown() {
        return this.socket.isInputShutdown();
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel
    public /* bridge */ /* synthetic */ boolean isOpen() {
        return super.isOpen();
    }

    @Override // io.netty.channel.socket.DuplexChannel
    public boolean isOutputShutdown() {
        return this.socket.isOutputShutdown();
    }

    @Override // io.netty.channel.socket.DuplexChannel
    public boolean isShutdown() {
        return this.socket.isShutdown();
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel
    public ChannelMetadata metadata() {
        return METADATA;
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel, io.netty.channel.AbstractChannel
    public AbstractEpollChannel$AbstractEpollUnsafe newUnsafe() {
        return new AbstractEpollStreamChannel$EpollStreamUnsafe(this);
    }

    @Override // io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdown(ChannelPromise channelPromise) {
        ChannelFuture channelFutureShutdownOutput = shutdownOutput();
        if (channelFutureShutdownOutput.isDone()) {
            shutdownOutputDone(channelFutureShutdownOutput, channelPromise);
            return channelPromise;
        }
        channelFutureShutdownOutput.addListener((GenericFutureListener<? extends Future<? super Void>>) new AbstractEpollStreamChannel$6(this, channelPromise));
        return channelPromise;
    }

    @Override // io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdownInput(ChannelPromise channelPromise) {
        Executor executorPrepareToClose = ((AbstractEpollStreamChannel$EpollStreamUnsafe) unsafe()).prepareToClose();
        if (executorPrepareToClose != null) {
            executorPrepareToClose.execute(new AbstractEpollStreamChannel$4(this, channelPromise));
            return channelPromise;
        }
        OrderedEventExecutor orderedEventExecutorEventLoop = eventLoop();
        if (orderedEventExecutorEventLoop.inEventLoop()) {
            shutdownInput0(channelPromise);
            return channelPromise;
        }
        orderedEventExecutorEventLoop.execute(new AbstractEpollStreamChannel$5(this, channelPromise));
        return channelPromise;
    }

    @Override // io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdownOutput(ChannelPromise channelPromise) {
        OrderedEventExecutor orderedEventExecutorEventLoop = eventLoop();
        if (orderedEventExecutorEventLoop.inEventLoop()) {
            ((AbstractChannel$AbstractUnsafe) unsafe()).shutdownOutput(channelPromise);
            return channelPromise;
        }
        orderedEventExecutorEventLoop.execute(new AbstractEpollStreamChannel$3(this, channelPromise));
        return channelPromise;
    }

    public final ChannelFuture spliceTo(AbstractEpollStreamChannel abstractEpollStreamChannel, int i, ChannelPromise channelPromise) {
        if (abstractEpollStreamChannel.eventLoop() != eventLoop()) {
            xm5.a("EventLoops are not the same.");
            return null;
        }
        ObjectUtil.checkPositiveOrZero(i, "len");
        EpollMode epollMode = abstractEpollStreamChannel.mo155config().getEpollMode();
        EpollMode epollMode2 = EpollMode.LEVEL_TRIGGERED;
        if (epollMode != epollMode2 || mo155config().getEpollMode() != epollMode2) {
            qh4.a("spliceTo() supported only when using ", epollMode2);
            return null;
        }
        ObjectUtil.checkNotNull(channelPromise, "promise");
        if (!isOpen()) {
            channelPromise.tryFailure(new ClosedChannelException());
            return channelPromise;
        }
        addToSpliceQueue(new AbstractEpollStreamChannel$SpliceInChannelTask(this, abstractEpollStreamChannel, i, channelPromise));
        failSpliceIfClosed(channelPromise);
        return channelPromise;
    }

    @Override // io.netty.channel.epoll.AbstractEpollChannel, io.netty.channel.AbstractChannel
    public /* bridge */ /* synthetic */ AbstractChannel$AbstractUnsafe newUnsafe() {
        return newUnsafe();
    }

    public AbstractEpollStreamChannel(int i) {
        this(new LinuxSocket(i));
    }

    public AbstractEpollStreamChannel(LinuxSocket linuxSocket) {
        this(linuxSocket, AbstractEpollChannel.isSoErrorZero(linuxSocket));
    }

    public AbstractEpollStreamChannel(Channel channel, int i) {
        this(channel, new LinuxSocket(i));
    }

    public AbstractEpollStreamChannel(Channel channel, LinuxSocket linuxSocket, SocketAddress socketAddress) {
        super(channel, linuxSocket, socketAddress);
        this.flushTask = new AbstractEpollStreamChannel$1(this);
        this.flags |= Native.EPOLLRDHUP;
    }

    @Override // io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdown() {
        return shutdown(newPromise());
    }

    public AbstractEpollStreamChannel(LinuxSocket linuxSocket, boolean z) {
        super((Channel) null, linuxSocket, z);
        this.flushTask = new AbstractEpollStreamChannel$1(this);
        this.flags |= Native.EPOLLRDHUP;
    }

    @Override // io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdownOutput() {
        return shutdownOutput(newPromise());
    }

    private int writeBytesMultiple(ChannelOutboundBuffer channelOutboundBuffer, ByteBuffer[] byteBufferArr, int i, long j, long j2) throws IOException {
        long j3 = j > j2 ? j2 : j;
        long jWritev = this.socket.writev(byteBufferArr, 0, i, j3);
        if (jWritev <= 0) {
            return Integer.MAX_VALUE;
        }
        adjustMaxBytesPerGatheringWrite(j3, jWritev, j2);
        channelOutboundBuffer.removeBytes(jWritev);
        return 1;
    }

    @Override // io.netty.channel.socket.DuplexChannel
    public ChannelFuture shutdownInput() {
        return shutdownInput(newPromise());
    }

    public final ChannelFuture spliceTo(AbstractEpollStreamChannel abstractEpollStreamChannel, int i) {
        return spliceTo(abstractEpollStreamChannel, i, newPromise());
    }

    public final ChannelFuture spliceTo(FileDescriptor fileDescriptor, int i, int i2) {
        return spliceTo(fileDescriptor, i, i2, newPromise());
    }

    public final ChannelFuture spliceTo(FileDescriptor fileDescriptor, int i, int i2, ChannelPromise channelPromise) {
        ObjectUtil.checkPositiveOrZero(i2, "len");
        ObjectUtil.checkPositiveOrZero(i, "offset");
        EpollMode epollMode = mo155config().getEpollMode();
        EpollMode epollMode2 = EpollMode.LEVEL_TRIGGERED;
        if (epollMode == epollMode2) {
            ObjectUtil.checkNotNull(channelPromise, "promise");
            if (!isOpen()) {
                channelPromise.tryFailure(new ClosedChannelException());
                return channelPromise;
            }
            addToSpliceQueue(new AbstractEpollStreamChannel$SpliceFdTask(this, fileDescriptor, i, i2, channelPromise));
            failSpliceIfClosed(channelPromise);
            return channelPromise;
        }
        qh4.a("spliceTo() supported only when using ", epollMode2);
        return null;
    }
}
