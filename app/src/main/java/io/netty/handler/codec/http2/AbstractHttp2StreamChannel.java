package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.Channel$Unsafe;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelId;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundInvoker;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelPipeline;
import io.netty.channel.EventLoop;
import io.netty.channel.RecvByteBufAllocator$Handle;
import io.netty.util.DefaultAttributeMap;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
abstract class AbstractHttp2StreamChannel extends DefaultAttributeMap implements Http2StreamChannel {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MIN_HTTP2_FRAME_SIZE = 9;
    private final ChannelId channelId;
    private final ChannelPromise closePromise;
    private Runnable fireChannelWritabilityChangedTask;
    private boolean firstFrameWritten;
    private int flowControlledBytes;
    private Queue<Object> inboundBuffer;
    private boolean outboundClosed;
    private final ChannelPipeline pipeline;
    private boolean readCompletePending;
    private volatile boolean registered;
    private final Http2FrameCodec$DefaultHttp2FrameStream stream;
    private volatile long totalPendingSize;
    private volatile int unwritable;
    static final Http2FrameStreamVisitor WRITABLE_VISITOR = new AbstractHttp2StreamChannel$1();
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) AbstractHttp2StreamChannel.class);
    private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
    private static final AtomicLongFieldUpdater<AbstractHttp2StreamChannel> TOTAL_PENDING_SIZE_UPDATER = AtomicLongFieldUpdater.newUpdater(AbstractHttp2StreamChannel.class, "totalPendingSize");
    private static final AtomicIntegerFieldUpdater<AbstractHttp2StreamChannel> UNWRITABLE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(AbstractHttp2StreamChannel.class, "unwritable");
    private final ChannelFutureListener windowUpdateFrameWriteListener = new AbstractHttp2StreamChannel$2(this);
    private final AbstractHttp2StreamChannel$Http2StreamChannelConfig config = new AbstractHttp2StreamChannel$Http2StreamChannelConfig(this);
    private final AbstractHttp2StreamChannel$Http2ChannelUnsafe unsafe = new AbstractHttp2StreamChannel$Http2ChannelUnsafe(this, null);
    private AbstractHttp2StreamChannel$ReadStatus readStatus = AbstractHttp2StreamChannel$ReadStatus.IDLE;

    public AbstractHttp2StreamChannel(Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream, int i, ChannelHandler channelHandler) {
        this.stream = http2FrameCodec$DefaultHttp2FrameStream;
        http2FrameCodec$DefaultHttp2FrameStream.attachment = this;
        DefaultChannelPipeline abstractHttp2StreamChannel$3 = new AbstractHttp2StreamChannel$3(this, this);
        this.pipeline = abstractHttp2StreamChannel$3;
        this.closePromise = abstractHttp2StreamChannel$3.newPromise();
        this.channelId = new Http2StreamChannelId(parent().id(), i);
        if (channelHandler != null) {
            abstractHttp2StreamChannel$3.addLast(channelHandler);
        }
    }

    public static /* synthetic */ void access$000(ChannelFuture channelFuture, Channel channel) {
        windowUpdateFrameWriteComplete(channelFuture, channel);
    }

    public static /* synthetic */ ChannelPipeline access$1000(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.pipeline;
    }

    public static /* synthetic */ InternalLogger access$1200() {
        return logger;
    }

    public static /* synthetic */ AbstractHttp2StreamChannel$ReadStatus access$1300(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.readStatus;
    }

    public static /* synthetic */ AbstractHttp2StreamChannel$ReadStatus access$1302(AbstractHttp2StreamChannel abstractHttp2StreamChannel, AbstractHttp2StreamChannel$ReadStatus abstractHttp2StreamChannel$ReadStatus) {
        abstractHttp2StreamChannel.readStatus = abstractHttp2StreamChannel$ReadStatus;
        return abstractHttp2StreamChannel$ReadStatus;
    }

    public static /* synthetic */ AbstractHttp2StreamChannel$Http2ChannelUnsafe access$1400(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.unsafe;
    }

    public static /* synthetic */ void access$1500(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        abstractHttp2StreamChannel.maybeAddChannelToReadCompletePendingQueue();
    }

    public static /* synthetic */ int access$1600(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.flowControlledBytes;
    }

    public static /* synthetic */ int access$1602(AbstractHttp2StreamChannel abstractHttp2StreamChannel, int i) {
        abstractHttp2StreamChannel.flowControlledBytes = i;
        return i;
    }

    public static /* synthetic */ ChannelFutureListener access$1700(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.windowUpdateFrameWriteListener;
    }

    public static /* synthetic */ boolean access$1800(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.firstFrameWritten;
    }

    public static /* synthetic */ boolean access$1802(AbstractHttp2StreamChannel abstractHttp2StreamChannel, boolean z) {
        abstractHttp2StreamChannel.firstFrameWritten = z;
        return z;
    }

    public static /* synthetic */ void access$200(AbstractHttp2StreamChannel abstractHttp2StreamChannel, long j, boolean z) {
        abstractHttp2StreamChannel.incrementPendingOutboundBytes(j, z);
    }

    public static /* synthetic */ AbstractHttp2StreamChannel$Http2StreamChannelConfig access$2200(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.config;
    }

    public static /* synthetic */ void access$300(AbstractHttp2StreamChannel abstractHttp2StreamChannel, long j, boolean z) {
        abstractHttp2StreamChannel.decrementPendingOutboundBytes(j, z);
    }

    public static /* synthetic */ boolean access$400(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.registered;
    }

    public static /* synthetic */ boolean access$402(AbstractHttp2StreamChannel abstractHttp2StreamChannel, boolean z) {
        abstractHttp2StreamChannel.registered = z;
        return z;
    }

    public static /* synthetic */ ChannelPromise access$500(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.closePromise;
    }

    public static /* synthetic */ boolean access$600(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.readCompletePending;
    }

    public static /* synthetic */ boolean access$602(AbstractHttp2StreamChannel abstractHttp2StreamChannel, boolean z) {
        abstractHttp2StreamChannel.readCompletePending = z;
        return z;
    }

    public static /* synthetic */ Http2FrameCodec$DefaultHttp2FrameStream access$700(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.stream;
    }

    public static /* synthetic */ Queue access$800(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.inboundBuffer;
    }

    public static /* synthetic */ Queue access$802(AbstractHttp2StreamChannel abstractHttp2StreamChannel, Queue queue) {
        abstractHttp2StreamChannel.inboundBuffer = queue;
        return queue;
    }

    public static /* synthetic */ boolean access$900(AbstractHttp2StreamChannel abstractHttp2StreamChannel) {
        return abstractHttp2StreamChannel.outboundClosed;
    }

    public static /* synthetic */ boolean access$902(AbstractHttp2StreamChannel abstractHttp2StreamChannel, boolean z) {
        abstractHttp2StreamChannel.outboundClosed = z;
        return z;
    }

    private void decrementPendingOutboundBytes(long j, boolean z) {
        if (j != 0 && TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, -j) < config().getWriteBufferLowWaterMark() && parent().isWritable()) {
            setWritable(z);
        }
    }

    private void fireChannelWritabilityChanged(boolean z) {
        ChannelPipeline channelPipelinePipeline = pipeline();
        if (!z) {
            channelPipelinePipeline.fireChannelWritabilityChanged();
            return;
        }
        Runnable abstractHttp2StreamChannel$4 = this.fireChannelWritabilityChangedTask;
        if (abstractHttp2StreamChannel$4 == null) {
            abstractHttp2StreamChannel$4 = new AbstractHttp2StreamChannel$4(this, channelPipelinePipeline);
            this.fireChannelWritabilityChangedTask = abstractHttp2StreamChannel$4;
        }
        eventLoop().execute(abstractHttp2StreamChannel$4);
    }

    private void incrementPendingOutboundBytes(long j, boolean z) {
        if (j != 0 && TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, j) > config().getWriteBufferHighWaterMark()) {
            setUnwritable(z);
        }
    }

    private void maybeAddChannelToReadCompletePendingQueue() {
        if (this.readCompletePending) {
            return;
        }
        this.readCompletePending = true;
        addChannelToReadCompletePendingQueue();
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

    private static void windowUpdateFrameWriteComplete(ChannelFuture channelFuture, Channel channel) {
        Throwable cause;
        Throwable thCause = channelFuture.cause();
        if (thCause != null) {
            if ((thCause instanceof Http2FrameStreamException) && (cause = thCause.getCause()) != null) {
                thCause = cause;
            }
            channel.pipeline().fireExceptionCaught(thCause);
            channel.unsafe().close(channel.unsafe().voidPromise());
        }
    }

    public abstract void addChannelToReadCompletePendingQueue();

    @Override // io.netty.channel.Channel
    public ByteBufAllocator alloc() {
        return config().getAllocator();
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture bind(SocketAddress socketAddress) {
        return pipeline().bind(socketAddress);
    }

    @Override // io.netty.channel.Channel
    public long bytesBeforeUnwritable() {
        long writeBufferHighWaterMark = ((long) config().getWriteBufferHighWaterMark()) - this.totalPendingSize;
        if (writeBufferHighWaterMark <= 0 || !isWritable()) {
            return 0L;
        }
        return writeBufferHighWaterMark;
    }

    @Override // io.netty.channel.Channel
    public long bytesBeforeWritable() {
        long writeBufferLowWaterMark = this.totalPendingSize - ((long) config().getWriteBufferLowWaterMark());
        if (writeBufferLowWaterMark <= 0 || isWritable()) {
            return 0L;
        }
        return writeBufferLowWaterMark;
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture close() {
        return pipeline().close();
    }

    @Override // io.netty.channel.Channel
    public ChannelFuture closeFuture() {
        return this.closePromise;
    }

    public void closeOutbound() {
        this.outboundClosed = true;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(Channel channel) {
        if (this == channel) {
            return 0;
        }
        return id().compareTo(channel.id());
    }

    @Override // io.netty.channel.Channel
    public ChannelConfig config() {
        return this.config;
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture connect(SocketAddress socketAddress) {
        return pipeline().connect(socketAddress);
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture deregister() {
        return pipeline().deregister();
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture disconnect() {
        return pipeline().disconnect();
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    @Override // io.netty.channel.Channel
    public EventLoop eventLoop() {
        return parent().eventLoop();
    }

    public void fireChildRead(Http2Frame http2Frame) {
        if (!isActive()) {
            ReferenceCountUtil.release(http2Frame);
            return;
        }
        if (this.readStatus == AbstractHttp2StreamChannel$ReadStatus.IDLE) {
            Queue arrayDeque = this.inboundBuffer;
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque(4);
                this.inboundBuffer = arrayDeque;
            }
            arrayDeque.add(http2Frame);
            return;
        }
        RecvByteBufAllocator$Handle recvByteBufAllocator$HandleRecvBufAllocHandle = this.unsafe.recvBufAllocHandle();
        this.unsafe.doRead0(http2Frame, recvByteBufAllocator$HandleRecvBufAllocHandle);
        if (recvByteBufAllocator$HandleRecvBufAllocHandle.continueReading()) {
            maybeAddChannelToReadCompletePendingQueue();
        } else {
            this.unsafe.notifyReadComplete(recvByteBufAllocator$HandleRecvBufAllocHandle, true);
        }
    }

    public void fireChildReadComplete() {
        AbstractHttp2StreamChannel$Http2ChannelUnsafe abstractHttp2StreamChannel$Http2ChannelUnsafe = this.unsafe;
        abstractHttp2StreamChannel$Http2ChannelUnsafe.notifyReadComplete(abstractHttp2StreamChannel$Http2ChannelUnsafe.recvBufAllocHandle(), false);
    }

    @Override // io.netty.channel.Channel, io.netty.channel.ChannelOutboundInvoker
    public Channel flush() {
        pipeline().flush();
        return this;
    }

    public void flush0(ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.flush();
    }

    public int hashCode() {
        return id().hashCode();
    }

    @Override // io.netty.channel.Channel
    public ChannelId id() {
        return this.channelId;
    }

    @Override // io.netty.channel.Channel
    public boolean isActive() {
        return isOpen();
    }

    @Override // io.netty.channel.Channel
    public boolean isOpen() {
        return !this.closePromise.isDone();
    }

    public abstract boolean isParentReadInProgress();

    @Override // io.netty.channel.Channel
    public boolean isRegistered() {
        return this.registered;
    }

    @Override // io.netty.channel.Channel
    public boolean isWritable() {
        return this.unwritable == 0;
    }

    @Override // io.netty.channel.Channel
    public SocketAddress localAddress() {
        return parent().localAddress();
    }

    @Override // io.netty.channel.Channel
    public ChannelMetadata metadata() {
        return METADATA;
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture newFailedFuture(Throwable th) {
        return pipeline().newFailedFuture(th);
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelProgressivePromise newProgressivePromise() {
        return pipeline().newProgressivePromise();
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelPromise newPromise() {
        return pipeline().newPromise();
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture newSucceededFuture() {
        return pipeline().newSucceededFuture();
    }

    @Override // io.netty.channel.Channel
    public Channel parent() {
        return parentContext().channel();
    }

    public abstract ChannelHandlerContext parentContext();

    @Override // io.netty.channel.Channel
    public ChannelPipeline pipeline() {
        return this.pipeline;
    }

    @Override // io.netty.channel.Channel, io.netty.channel.ChannelOutboundInvoker
    public Channel read() {
        pipeline().read();
        return this;
    }

    @Override // io.netty.channel.Channel
    public SocketAddress remoteAddress() {
        return parent().remoteAddress();
    }

    @Override // io.netty.handler.codec.http2.Http2StreamChannel
    public Http2FrameStream stream() {
        return this.stream;
    }

    public void streamClosed() {
        this.unsafe.readEOS();
        this.unsafe.doBeginRead();
    }

    public String toString() {
        return parent().toString() + "(H2 - " + this.stream + ')';
    }

    public final void trySetWritable() {
        if (this.totalPendingSize < config().getWriteBufferLowWaterMark()) {
            setWritable(false);
        }
    }

    @Override // io.netty.channel.Channel
    public Channel$Unsafe unsafe() {
        return this.unsafe;
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelPromise voidPromise() {
        return pipeline().voidPromise();
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture write(Object obj) {
        return pipeline().write(obj);
    }

    public ChannelFuture write0(ChannelHandlerContext channelHandlerContext, Object obj) {
        ChannelPromise channelPromiseNewPromise = channelHandlerContext.newPromise();
        channelHandlerContext.write(obj, channelPromiseNewPromise);
        return channelPromiseNewPromise;
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture writeAndFlush(Object obj, ChannelPromise channelPromise) {
        return pipeline().writeAndFlush(obj, channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public /* bridge */ /* synthetic */ ChannelOutboundInvoker flush() {
        return flush();
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public /* bridge */ /* synthetic */ ChannelOutboundInvoker read() {
        return read();
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
        return pipeline().bind(socketAddress, channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture close(ChannelPromise channelPromise) {
        return pipeline().close(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2) {
        return pipeline().connect(socketAddress, socketAddress2);
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture deregister(ChannelPromise channelPromise) {
        return pipeline().deregister(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture disconnect(ChannelPromise channelPromise) {
        return pipeline().disconnect(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture write(Object obj, ChannelPromise channelPromise) {
        return pipeline().write(obj, channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture writeAndFlush(Object obj) {
        return pipeline().writeAndFlush(obj);
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture connect(SocketAddress socketAddress, ChannelPromise channelPromise) {
        return pipeline().connect(socketAddress, channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundInvoker
    public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        return pipeline().connect(socketAddress, socketAddress2, channelPromise);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Channel channel) {
        return compareTo2(channel);
    }
}
