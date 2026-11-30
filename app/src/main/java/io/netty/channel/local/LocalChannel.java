package io.netty.channel.local;

import io.netty.channel.AbstractChannel;
import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.EventLoop;
import io.netty.channel.PreferHeapByteBufAllocator;
import io.netty.channel.RecvByteBufAllocator$Handle;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.OrderedEventExecutor;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NotYetConnectedException;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalChannel extends AbstractChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_READER_STACK_DEPTH = 8;
    private final ChannelConfig config;
    private volatile ChannelPromise connectPromise;
    private volatile Future<?> finishReadFuture;
    final Queue<Object> inboundBuffer;
    private volatile LocalAddress localAddress;
    private volatile LocalChannel peer;
    private volatile boolean readInProgress;
    private final Runnable readTask;
    private volatile LocalAddress remoteAddress;
    private final Runnable shutdownHook;
    private volatile LocalChannel$State state;
    private volatile boolean writeInProgress;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(LocalChannel.class);
    private static final AtomicReferenceFieldUpdater<LocalChannel, Future> FINISH_READ_FUTURE_UPDATER = AtomicReferenceFieldUpdater.newUpdater(LocalChannel.class, Future.class, "finishReadFuture");
    private static final ChannelMetadata METADATA = new ChannelMetadata(false);

    public LocalChannel(LocalServerChannel localServerChannel, LocalChannel localChannel) {
        super(localServerChannel);
        DefaultChannelConfig defaultChannelConfig = new DefaultChannelConfig(this);
        this.config = defaultChannelConfig;
        this.inboundBuffer = PlatformDependent.newSpscQueue();
        this.readTask = new LocalChannel$1(this);
        this.shutdownHook = new LocalChannel$2(this);
        config().setAllocator(new PreferHeapByteBufAllocator(defaultChannelConfig.getAllocator()));
        this.peer = localChannel;
        this.localAddress = localServerChannel.localAddress();
        this.remoteAddress = localChannel.localAddress();
    }

    public static /* synthetic */ void access$000(LocalChannel localChannel) {
        localChannel.readInbound();
    }

    public static /* synthetic */ ChannelPromise access$200(LocalChannel localChannel) {
        return localChannel.connectPromise;
    }

    public static /* synthetic */ ChannelPromise access$202(LocalChannel localChannel, ChannelPromise channelPromise) {
        localChannel.connectPromise = channelPromise;
        return channelPromise;
    }

    public static /* synthetic */ void access$300(LocalChannel localChannel, boolean z) {
        localChannel.tryClose(z);
    }

    public static /* synthetic */ void access$400(LocalChannel localChannel, LocalChannel localChannel2) {
        localChannel.finishPeerRead0(localChannel2);
    }

    public static /* synthetic */ LocalChannel$State access$500(LocalChannel localChannel) {
        return localChannel.state;
    }

    public static /* synthetic */ LocalChannel access$602(LocalChannel localChannel, LocalChannel localChannel2) {
        localChannel.peer = localChannel2;
        return localChannel2;
    }

    private void finishPeerRead(LocalChannel localChannel) {
        if (localChannel.eventLoop() != eventLoop() || localChannel.writeInProgress) {
            runFinishPeerReadTask(localChannel);
        } else {
            finishPeerRead0(localChannel);
        }
    }

    private void finishPeerRead0(LocalChannel localChannel) {
        Future<?> future = localChannel.finishReadFuture;
        if (future != null) {
            if (!future.isDone()) {
                runFinishPeerReadTask(localChannel);
                return;
            }
            j1.a(FINISH_READ_FUTURE_UPDATER, localChannel, future, (Object) null);
        }
        if (!localChannel.readInProgress || localChannel.inboundBuffer.isEmpty()) {
            return;
        }
        localChannel.readInProgress = false;
        localChannel.readInbound();
    }

    private void readInbound() {
        RecvByteBufAllocator$Handle recvByteBufAllocator$HandleRecvBufAllocHandle = unsafe().recvBufAllocHandle();
        recvByteBufAllocator$HandleRecvBufAllocHandle.reset(config());
        ChannelPipeline channelPipelinePipeline = pipeline();
        do {
            Object objPoll = this.inboundBuffer.poll();
            if (objPoll == null) {
                break;
            } else {
                channelPipelinePipeline.fireChannelRead(objPoll);
            }
        } while (recvByteBufAllocator$HandleRecvBufAllocHandle.continueReading());
        recvByteBufAllocator$HandleRecvBufAllocHandle.readComplete();
        channelPipelinePipeline.fireChannelReadComplete();
    }

    private void releaseInboundBuffers() {
        this.readInProgress = false;
        Queue<Object> queue = this.inboundBuffer;
        while (true) {
            Object objPoll = queue.poll();
            if (objPoll == null) {
                return;
            } else {
                ReferenceCountUtil.release(objPoll);
            }
        }
    }

    private void runFinishPeerReadTask(LocalChannel localChannel) {
        Runnable localChannel$5 = new LocalChannel$5(this, localChannel);
        try {
            if (localChannel.writeInProgress) {
                localChannel.finishReadFuture = localChannel.eventLoop().submit(localChannel$5);
            } else {
                localChannel.eventLoop().execute(localChannel$5);
            }
        } catch (Throwable th) {
            logger.warn("Closing Local channels {}-{} because exception occurred!", new Object[]{this, localChannel, th});
            close();
            localChannel.close();
            PlatformDependent.throwException(th);
        }
    }

    private void tryClose(boolean z) {
        if (z) {
            unsafe().close(unsafe().voidPromise());
        } else {
            releaseInboundBuffers();
        }
    }

    public ChannelConfig config() {
        return this.config;
    }

    @Override // io.netty.channel.AbstractChannel
    public void doBeginRead() throws Exception {
        if (this.readInProgress) {
            return;
        }
        if (this.inboundBuffer.isEmpty()) {
            this.readInProgress = true;
            return;
        }
        InternalThreadLocalMap internalThreadLocalMap = InternalThreadLocalMap.get();
        int iLocalChannelReaderStackDepth = internalThreadLocalMap.localChannelReaderStackDepth();
        if (iLocalChannelReaderStackDepth < 8) {
            internalThreadLocalMap.setLocalChannelReaderStackDepth(iLocalChannelReaderStackDepth + 1);
            try {
                readInbound();
                return;
            } finally {
                internalThreadLocalMap.setLocalChannelReaderStackDepth(iLocalChannelReaderStackDepth);
            }
        }
        try {
            eventLoop().execute(this.readTask);
        } catch (Throwable th) {
            logger.warn("Closing Local channels {}-{} because exception occurred!", new Object[]{this, this.peer, th});
            close();
            this.peer.close();
            PlatformDependent.throwException(th);
        }
    }

    @Override // io.netty.channel.AbstractChannel
    public void doBind(SocketAddress socketAddress) throws Exception {
        this.localAddress = LocalChannelRegistry.register(this, this.localAddress, socketAddress);
        this.state = LocalChannel$State.BOUND;
    }

    @Override // io.netty.channel.AbstractChannel
    public void doClose() throws Exception {
        LocalChannel localChannel = this.peer;
        LocalChannel$State localChannel$State = this.state;
        try {
            LocalChannel$State localChannel$State2 = LocalChannel$State.CLOSED;
            if (localChannel$State != localChannel$State2) {
                if (this.localAddress != null) {
                    if (parent() == null) {
                        LocalChannelRegistry.unregister(this.localAddress);
                    }
                    this.localAddress = null;
                }
                this.state = localChannel$State2;
                if (this.writeInProgress && localChannel != null) {
                    finishPeerRead(localChannel);
                }
                ChannelPromise channelPromise = this.connectPromise;
                if (channelPromise != null) {
                    channelPromise.tryFailure(new ClosedChannelException());
                    this.connectPromise = null;
                }
            }
            if (localChannel != null) {
                this.peer = null;
                OrderedEventExecutor orderedEventExecutorEventLoop = localChannel.eventLoop();
                try {
                    orderedEventExecutorEventLoop.execute(new LocalChannel$4(this, localChannel, localChannel.isActive()));
                } catch (Throwable th) {
                    logger.warn("Releasing Inbound Queues for channels {}-{} because exception occurred!", new Object[]{this, localChannel, th});
                    if (orderedEventExecutorEventLoop.inEventLoop()) {
                        localChannel.releaseInboundBuffers();
                    } else {
                        localChannel.close();
                    }
                    PlatformDependent.throwException(th);
                }
            }
            if (localChannel$State == null || localChannel$State == LocalChannel$State.CLOSED) {
                return;
            }
            releaseInboundBuffers();
        } catch (Throwable th2) {
            if (localChannel$State != null && localChannel$State != LocalChannel$State.CLOSED) {
                releaseInboundBuffers();
            }
            throw th2;
        }
    }

    @Override // io.netty.channel.AbstractChannel
    public void doDeregister() throws Exception {
        eventLoop().removeShutdownHook(this.shutdownHook);
    }

    @Override // io.netty.channel.AbstractChannel
    public void doDisconnect() throws Exception {
        doClose();
    }

    @Override // io.netty.channel.AbstractChannel
    public void doRegister() throws Exception {
        if (this.peer != null && parent() != null) {
            LocalChannel localChannel = this.peer;
            LocalChannel$State localChannel$State = LocalChannel$State.CONNECTED;
            this.state = localChannel$State;
            localChannel.remoteAddress = parent() == null ? null : parent().localAddress();
            localChannel.state = localChannel$State;
            localChannel.eventLoop().execute(new LocalChannel$3(this, localChannel));
        }
        eventLoop().addShutdownHook(this.shutdownHook);
    }

    @Override // io.netty.channel.AbstractChannel
    public void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception {
        int i = LocalChannel$6.$SwitchMap$io$netty$channel$local$LocalChannel$State[this.state.ordinal()];
        if (i == 1 || i == 2) {
            throw new NotYetConnectedException();
        }
        if (i == 3) {
            throw new ClosedChannelException();
        }
        LocalChannel localChannel = this.peer;
        this.writeInProgress = true;
        ClosedChannelException closedChannelException = null;
        while (true) {
            try {
                Object objCurrent = channelOutboundBuffer.current();
                if (objCurrent == null) {
                    this.writeInProgress = false;
                    finishPeerRead(localChannel);
                    return;
                }
                try {
                    if (localChannel.state == LocalChannel$State.CONNECTED) {
                        localChannel.inboundBuffer.add(ReferenceCountUtil.retain(objCurrent));
                        channelOutboundBuffer.remove();
                    } else {
                        if (closedChannelException == null) {
                            closedChannelException = new ClosedChannelException();
                        }
                        channelOutboundBuffer.remove(closedChannelException);
                    }
                } catch (Throwable th) {
                    channelOutboundBuffer.remove(th);
                }
            } catch (Throwable th2) {
                this.writeInProgress = false;
                throw th2;
            }
        }
    }

    public boolean isActive() {
        return this.state == LocalChannel$State.CONNECTED;
    }

    @Override // io.netty.channel.AbstractChannel
    public boolean isCompatible(EventLoop eventLoop) {
        return eventLoop instanceof SingleThreadEventLoop;
    }

    public boolean isOpen() {
        return this.state != LocalChannel$State.CLOSED;
    }

    @Override // io.netty.channel.AbstractChannel, io.netty.channel.socket.DatagramChannel
    public LocalAddress localAddress() {
        return (LocalAddress) super.localAddress();
    }

    @Override // io.netty.channel.AbstractChannel
    public SocketAddress localAddress0() {
        return this.localAddress;
    }

    public ChannelMetadata metadata() {
        return METADATA;
    }

    @Override // io.netty.channel.AbstractChannel
    public AbstractChannel$AbstractUnsafe newUnsafe() {
        return new LocalChannel$LocalUnsafe(this, null);
    }

    @Override // io.netty.channel.AbstractChannel
    public LocalServerChannel parent() {
        return (LocalServerChannel) super.parent();
    }

    @Override // io.netty.channel.AbstractChannel
    public LocalAddress remoteAddress() {
        return (LocalAddress) super.remoteAddress();
    }

    @Override // io.netty.channel.AbstractChannel
    public SocketAddress remoteAddress0() {
        return this.remoteAddress;
    }

    @Override // io.netty.channel.AbstractChannel, io.netty.channel.socket.DatagramChannel
    public /* bridge */ /* synthetic */ SocketAddress localAddress() {
        return localAddress();
    }

    @Override // io.netty.channel.AbstractChannel
    public /* bridge */ /* synthetic */ Channel parent() {
        return parent();
    }

    @Override // io.netty.channel.AbstractChannel
    public /* bridge */ /* synthetic */ SocketAddress remoteAddress() {
        return remoteAddress();
    }

    public LocalChannel() {
        super(null);
        DefaultChannelConfig defaultChannelConfig = new DefaultChannelConfig(this);
        this.config = defaultChannelConfig;
        this.inboundBuffer = PlatformDependent.newSpscQueue();
        this.readTask = new LocalChannel$1(this);
        this.shutdownHook = new LocalChannel$2(this);
        config().setAllocator(new PreferHeapByteBufAllocator(defaultChannelConfig.getAllocator()));
    }
}
