package io.netty.channel.nio;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.Channel$Unsafe;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.concurrent.Future;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AbstractNioChannel extends AbstractChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(AbstractNioChannel.class);
    private final SelectableChannel ch;
    private final Runnable clearReadPendingRunnable;
    private ChannelPromise connectPromise;
    private Future<?> connectTimeoutFuture;
    protected final int readInterestOp;
    boolean readPending;
    private SocketAddress requestedRemoteAddress;
    volatile SelectionKey selectionKey;

    public AbstractNioChannel(Channel channel, SelectableChannel selectableChannel, int i) {
        super(channel);
        this.clearReadPendingRunnable = new AbstractNioChannel$1(this);
        this.ch = selectableChannel;
        this.readInterestOp = i;
        try {
            selectableChannel.configureBlocking(false);
        } catch (IOException e) {
            try {
                selectableChannel.close();
            } catch (IOException e2) {
                logger.warn("Failed to close a partially initialized socket.", e2);
            }
            throw new ChannelException("Failed to enter non-blocking mode.", e);
        }
    }

    public static /* synthetic */ void access$000(AbstractNioChannel abstractNioChannel) {
        abstractNioChannel.clearReadPending0();
    }

    public static /* synthetic */ void access$100(AbstractNioChannel abstractNioChannel, boolean z) {
        abstractNioChannel.setReadPending0(z);
    }

    public static /* synthetic */ ChannelPromise access$200(AbstractNioChannel abstractNioChannel) {
        return abstractNioChannel.connectPromise;
    }

    public static /* synthetic */ ChannelPromise access$202(AbstractNioChannel abstractNioChannel, ChannelPromise channelPromise) {
        abstractNioChannel.connectPromise = channelPromise;
        return channelPromise;
    }

    public static /* synthetic */ SocketAddress access$300(AbstractNioChannel abstractNioChannel) {
        return abstractNioChannel.requestedRemoteAddress;
    }

    public static /* synthetic */ SocketAddress access$302(AbstractNioChannel abstractNioChannel, SocketAddress socketAddress) {
        abstractNioChannel.requestedRemoteAddress = socketAddress;
        return socketAddress;
    }

    public static /* synthetic */ Future access$400(AbstractNioChannel abstractNioChannel) {
        return abstractNioChannel.connectTimeoutFuture;
    }

    public static /* synthetic */ Future access$402(AbstractNioChannel abstractNioChannel, Future future) {
        abstractNioChannel.connectTimeoutFuture = future;
        return future;
    }

    private void clearReadPending0() {
        this.readPending = false;
        ((AbstractNioChannel$AbstractNioUnsafe) unsafe()).removeReadOp();
    }

    private void setReadPending0(boolean z) {
        this.readPending = z;
        if (z) {
            return;
        }
        ((AbstractNioChannel$AbstractNioUnsafe) unsafe()).removeReadOp();
    }

    public final void clearReadPending() {
        if (!isRegistered()) {
            this.readPending = false;
            return;
        }
        SingleThreadEventLoop singleThreadEventLoopM166eventLoop = m166eventLoop();
        if (singleThreadEventLoopM166eventLoop.inEventLoop()) {
            clearReadPending0();
        } else {
            singleThreadEventLoopM166eventLoop.execute(this.clearReadPendingRunnable);
        }
    }

    @Override // io.netty.channel.AbstractChannel
    public void doBeginRead() throws Exception {
        SelectionKey selectionKey = this.selectionKey;
        if (selectionKey.isValid()) {
            this.readPending = true;
            int iInterestOps = selectionKey.interestOps();
            int i = this.readInterestOp;
            if ((iInterestOps & i) == 0) {
                selectionKey.interestOps(i | iInterestOps);
            }
        }
    }

    @Override // io.netty.channel.AbstractChannel
    public void doClose() throws Exception {
        ChannelPromise channelPromise = this.connectPromise;
        if (channelPromise != null) {
            channelPromise.tryFailure(new ClosedChannelException());
            this.connectPromise = null;
        }
        Future<?> future = this.connectTimeoutFuture;
        if (future != null) {
            future.cancel(false);
            this.connectTimeoutFuture = null;
        }
    }

    public abstract boolean doConnect(SocketAddress socketAddress, SocketAddress socketAddress2) throws Exception;

    @Override // io.netty.channel.AbstractChannel
    public void doDeregister() throws Exception {
        m166eventLoop().cancel(selectionKey());
    }

    public abstract void doFinishConnect() throws Exception;

    @Override // io.netty.channel.AbstractChannel
    public void doRegister() throws Exception {
        boolean z = false;
        while (true) {
            try {
                this.selectionKey = javaChannel().register(m166eventLoop().unwrappedSelector(), 0, this);
                return;
            } catch (CancelledKeyException e) {
                if (z) {
                    throw e;
                }
                m166eventLoop().selectNow();
                z = true;
            }
        }
    }

    /* JADX INFO: renamed from: eventLoop, reason: collision with other method in class */
    public NioEventLoop m166eventLoop() {
        return (NioEventLoop) super.eventLoop();
    }

    @Override // io.netty.channel.AbstractChannel
    public boolean isCompatible(EventLoop eventLoop) {
        return eventLoop instanceof NioEventLoop;
    }

    public boolean isOpen() {
        return this.ch.isOpen();
    }

    @Deprecated
    public boolean isReadPending() {
        return this.readPending;
    }

    public SelectableChannel javaChannel() {
        return this.ch;
    }

    public final ByteBuf newDirectBuffer(ReferenceCounted referenceCounted, ByteBuf byteBuf) {
        int i = byteBuf.readableBytes();
        if (i == 0) {
            ReferenceCountUtil.safeRelease(referenceCounted);
            return Unpooled.EMPTY_BUFFER;
        }
        ByteBufAllocator byteBufAllocatorAlloc = alloc();
        if (byteBufAllocatorAlloc.isDirectBufferPooled()) {
            ByteBuf byteBufDirectBuffer = byteBufAllocatorAlloc.directBuffer(i);
            byteBufDirectBuffer.writeBytes(byteBuf, byteBuf.readerIndex(), i);
            ReferenceCountUtil.safeRelease(referenceCounted);
            return byteBufDirectBuffer;
        }
        ByteBuf byteBufThreadLocalDirectBuffer = ByteBufUtil.threadLocalDirectBuffer();
        if (byteBufThreadLocalDirectBuffer != null) {
            byteBufThreadLocalDirectBuffer.writeBytes(byteBuf, byteBuf.readerIndex(), i);
            ReferenceCountUtil.safeRelease(referenceCounted);
            return byteBufThreadLocalDirectBuffer;
        }
        if (referenceCounted != byteBuf) {
            byteBuf.retain();
            ReferenceCountUtil.safeRelease(referenceCounted);
        }
        return byteBuf;
    }

    public SelectionKey selectionKey() {
        return this.selectionKey;
    }

    @Deprecated
    public void setReadPending(boolean z) {
        if (!isRegistered()) {
            this.readPending = z;
            return;
        }
        SingleThreadEventLoop singleThreadEventLoopM166eventLoop = m166eventLoop();
        if (singleThreadEventLoopM166eventLoop.inEventLoop()) {
            setReadPending0(z);
        } else {
            singleThreadEventLoopM166eventLoop.execute(new AbstractNioChannel$2(this, z));
        }
    }

    @Override // io.netty.channel.AbstractChannel
    public AbstractNioChannel$NioUnsafe unsafe() {
        return (AbstractNioChannel$NioUnsafe) super.unsafe();
    }

    @Override // io.netty.channel.AbstractChannel
    public /* bridge */ /* synthetic */ EventLoop eventLoop() {
        return m166eventLoop();
    }

    @Override // io.netty.channel.AbstractChannel
    public /* bridge */ /* synthetic */ Channel$Unsafe unsafe() {
        return unsafe();
    }

    public final ByteBuf newDirectBuffer(ByteBuf byteBuf) {
        int i = byteBuf.readableBytes();
        if (i == 0) {
            ReferenceCountUtil.safeRelease(byteBuf);
            return Unpooled.EMPTY_BUFFER;
        }
        ByteBufAllocator byteBufAllocatorAlloc = alloc();
        if (byteBufAllocatorAlloc.isDirectBufferPooled()) {
            ByteBuf byteBufDirectBuffer = byteBufAllocatorAlloc.directBuffer(i);
            byteBufDirectBuffer.writeBytes(byteBuf, byteBuf.readerIndex(), i);
            ReferenceCountUtil.safeRelease(byteBuf);
            return byteBufDirectBuffer;
        }
        ByteBuf byteBufThreadLocalDirectBuffer = ByteBufUtil.threadLocalDirectBuffer();
        if (byteBufThreadLocalDirectBuffer == null) {
            return byteBuf;
        }
        byteBufThreadLocalDirectBuffer.writeBytes(byteBuf, byteBuf.readerIndex(), i);
        ReferenceCountUtil.safeRelease(byteBuf);
        return byteBufThreadLocalDirectBuffer;
    }
}
