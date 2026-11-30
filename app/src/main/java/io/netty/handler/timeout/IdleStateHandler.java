package io.netty.handler.timeout;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;
import io.netty.util.internal.ObjectUtil;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class IdleStateHandler extends ChannelDuplexHandler {
    private static final long MIN_TIMEOUT_NANOS = 1000000;
    private final long allIdleTimeNanos;
    private Future<?> allIdleTimeout;
    private boolean firstAllIdleEvent;
    private boolean firstReaderIdleEvent;
    private boolean firstWriterIdleEvent;
    private long lastChangeCheckTimeStamp;
    private long lastFlushProgress;
    private int lastMessageHashCode;
    private long lastPendingWriteBytes;
    private long lastReadTime;
    private long lastWriteTime;
    private final boolean observeOutput;
    private final long readerIdleTimeNanos;
    private Future<?> readerIdleTimeout;
    private boolean reading;
    private byte state;
    private final ChannelFutureListener writeListener;
    private final long writerIdleTimeNanos;
    private Future<?> writerIdleTimeout;

    public IdleStateHandler(boolean z, long j, long j2, long j3, TimeUnit timeUnit) {
        this.writeListener = new IdleStateHandler$1(this);
        this.firstReaderIdleEvent = true;
        this.firstWriterIdleEvent = true;
        this.firstAllIdleEvent = true;
        ObjectUtil.checkNotNull(timeUnit, "unit");
        this.observeOutput = z;
        if (j <= 0) {
            this.readerIdleTimeNanos = 0L;
        } else {
            this.readerIdleTimeNanos = Math.max(timeUnit.toNanos(j), MIN_TIMEOUT_NANOS);
        }
        if (j2 <= 0) {
            this.writerIdleTimeNanos = 0L;
        } else {
            this.writerIdleTimeNanos = Math.max(timeUnit.toNanos(j2), MIN_TIMEOUT_NANOS);
        }
        if (j3 <= 0) {
            this.allIdleTimeNanos = 0L;
        } else {
            this.allIdleTimeNanos = Math.max(timeUnit.toNanos(j3), MIN_TIMEOUT_NANOS);
        }
    }

    public static /* synthetic */ long access$000(IdleStateHandler idleStateHandler) {
        return idleStateHandler.lastWriteTime;
    }

    public static /* synthetic */ long access$002(IdleStateHandler idleStateHandler, long j) {
        idleStateHandler.lastWriteTime = j;
        return j;
    }

    public static /* synthetic */ boolean access$100(IdleStateHandler idleStateHandler) {
        return idleStateHandler.firstWriterIdleEvent;
    }

    public static /* synthetic */ boolean access$1000(IdleStateHandler idleStateHandler, ChannelHandlerContext channelHandlerContext, boolean z) {
        return idleStateHandler.hasOutputChanged(channelHandlerContext, z);
    }

    public static /* synthetic */ boolean access$102(IdleStateHandler idleStateHandler, boolean z) {
        idleStateHandler.firstWriterIdleEvent = z;
        return z;
    }

    public static /* synthetic */ long access$1100(IdleStateHandler idleStateHandler) {
        return idleStateHandler.allIdleTimeNanos;
    }

    public static /* synthetic */ Future access$1202(IdleStateHandler idleStateHandler, Future future) {
        idleStateHandler.allIdleTimeout = future;
        return future;
    }

    public static /* synthetic */ boolean access$200(IdleStateHandler idleStateHandler) {
        return idleStateHandler.firstAllIdleEvent;
    }

    public static /* synthetic */ boolean access$202(IdleStateHandler idleStateHandler, boolean z) {
        idleStateHandler.firstAllIdleEvent = z;
        return z;
    }

    public static /* synthetic */ long access$300(IdleStateHandler idleStateHandler) {
        return idleStateHandler.readerIdleTimeNanos;
    }

    public static /* synthetic */ boolean access$400(IdleStateHandler idleStateHandler) {
        return idleStateHandler.reading;
    }

    public static /* synthetic */ long access$500(IdleStateHandler idleStateHandler) {
        return idleStateHandler.lastReadTime;
    }

    public static /* synthetic */ Future access$602(IdleStateHandler idleStateHandler, Future future) {
        idleStateHandler.readerIdleTimeout = future;
        return future;
    }

    public static /* synthetic */ boolean access$700(IdleStateHandler idleStateHandler) {
        return idleStateHandler.firstReaderIdleEvent;
    }

    public static /* synthetic */ boolean access$702(IdleStateHandler idleStateHandler, boolean z) {
        idleStateHandler.firstReaderIdleEvent = z;
        return z;
    }

    public static /* synthetic */ long access$800(IdleStateHandler idleStateHandler) {
        return idleStateHandler.writerIdleTimeNanos;
    }

    public static /* synthetic */ Future access$902(IdleStateHandler idleStateHandler, Future future) {
        idleStateHandler.writerIdleTimeout = future;
        return future;
    }

    private void destroy() {
        this.state = (byte) 2;
        Future<?> future = this.readerIdleTimeout;
        if (future != null) {
            future.cancel(false);
            this.readerIdleTimeout = null;
        }
        Future<?> future2 = this.writerIdleTimeout;
        if (future2 != null) {
            future2.cancel(false);
            this.writerIdleTimeout = null;
        }
        Future<?> future3 = this.allIdleTimeout;
        if (future3 != null) {
            future3.cancel(false);
            this.allIdleTimeout = null;
        }
    }

    private boolean hasOutputChanged(ChannelHandlerContext channelHandlerContext, boolean z) {
        if (!this.observeOutput) {
            return false;
        }
        long j = this.lastChangeCheckTimeStamp;
        long j2 = this.lastWriteTime;
        if (j != j2) {
            this.lastChangeCheckTimeStamp = j2;
            if (!z) {
                return true;
            }
        }
        ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = channelHandlerContext.channel().unsafe().outboundBuffer();
        if (channelOutboundBufferOutboundBuffer == null) {
            return false;
        }
        int iIdentityHashCode = System.identityHashCode(channelOutboundBufferOutboundBuffer.current());
        long j3 = channelOutboundBufferOutboundBuffer.totalPendingWriteBytes();
        if (iIdentityHashCode != this.lastMessageHashCode || j3 != this.lastPendingWriteBytes) {
            this.lastMessageHashCode = iIdentityHashCode;
            this.lastPendingWriteBytes = j3;
            if (!z) {
                return true;
            }
        }
        long jCurrentProgress = channelOutboundBufferOutboundBuffer.currentProgress();
        if (jCurrentProgress == this.lastFlushProgress) {
            return false;
        }
        this.lastFlushProgress = jCurrentProgress;
        return !z;
    }

    private void initOutputChanged(ChannelHandlerContext channelHandlerContext) {
        ChannelOutboundBuffer channelOutboundBufferOutboundBuffer;
        if (!this.observeOutput || (channelOutboundBufferOutboundBuffer = channelHandlerContext.channel().unsafe().outboundBuffer()) == null) {
            return;
        }
        this.lastMessageHashCode = System.identityHashCode(channelOutboundBufferOutboundBuffer.current());
        this.lastPendingWriteBytes = channelOutboundBufferOutboundBuffer.totalPendingWriteBytes();
        this.lastFlushProgress = channelOutboundBufferOutboundBuffer.currentProgress();
    }

    private void initialize(ChannelHandlerContext channelHandlerContext) {
        IdleStateHandler idleStateHandler;
        ChannelHandlerContext channelHandlerContext2;
        byte b = this.state;
        if (b == 1 || b == 2) {
            return;
        }
        this.state = (byte) 1;
        initOutputChanged(channelHandlerContext);
        long jTicksInNanos = ticksInNanos();
        this.lastWriteTime = jTicksInNanos;
        this.lastReadTime = jTicksInNanos;
        if (this.readerIdleTimeNanos > 0) {
            idleStateHandler = this;
            channelHandlerContext2 = channelHandlerContext;
            idleStateHandler.readerIdleTimeout = idleStateHandler.schedule(channelHandlerContext2, new IdleStateHandler$ReaderIdleTimeoutTask(this, channelHandlerContext), this.readerIdleTimeNanos, TimeUnit.NANOSECONDS);
        } else {
            idleStateHandler = this;
            channelHandlerContext2 = channelHandlerContext;
        }
        if (idleStateHandler.writerIdleTimeNanos > 0) {
            idleStateHandler.writerIdleTimeout = idleStateHandler.schedule(channelHandlerContext2, new IdleStateHandler$WriterIdleTimeoutTask(idleStateHandler, channelHandlerContext2), idleStateHandler.writerIdleTimeNanos, TimeUnit.NANOSECONDS);
        }
        if (idleStateHandler.allIdleTimeNanos > 0) {
            idleStateHandler.allIdleTimeout = idleStateHandler.schedule(channelHandlerContext2, new IdleStateHandler$AllIdleTimeoutTask(idleStateHandler, channelHandlerContext2), idleStateHandler.allIdleTimeNanos, TimeUnit.NANOSECONDS);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        initialize(channelHandlerContext);
        super/*io.netty.channel.ChannelInboundHandlerAdapter*/.channelActive(channelHandlerContext);
    }

    public void channelIdle(ChannelHandlerContext channelHandlerContext, IdleStateEvent idleStateEvent) throws Exception {
        channelHandlerContext.fireUserEventTriggered(idleStateEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        destroy();
        super/*io.netty.channel.ChannelInboundHandlerAdapter*/.channelInactive(channelHandlerContext);
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (this.readerIdleTimeNanos > 0 || this.allIdleTimeNanos > 0) {
            this.reading = true;
            this.firstAllIdleEvent = true;
            this.firstReaderIdleEvent = true;
        }
        channelHandlerContext.fireChannelRead(obj);
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if ((this.readerIdleTimeNanos > 0 || this.allIdleTimeNanos > 0) && this.reading) {
            this.lastReadTime = ticksInNanos();
            this.reading = false;
        }
        channelHandlerContext.fireChannelReadComplete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void channelRegistered(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (channelHandlerContext.channel().isActive()) {
            initialize(channelHandlerContext);
        }
        super/*io.netty.channel.ChannelInboundHandlerAdapter*/.channelRegistered(channelHandlerContext);
    }

    public long getAllIdleTimeInMillis() {
        return this.allIdleTimeNanos / 1000000;
    }

    public long getReaderIdleTimeInMillis() {
        return this.readerIdleTimeNanos / 1000000;
    }

    public long getWriterIdleTimeInMillis() {
        return this.writerIdleTimeNanos / 1000000;
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (channelHandlerContext.channel().isActive() && channelHandlerContext.channel().isRegistered()) {
            initialize(channelHandlerContext);
        }
    }

    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        destroy();
    }

    public IdleStateEvent newIdleStateEvent(IdleState idleState, boolean z) {
        int i = IdleStateHandler$2.$SwitchMap$io$netty$handler$timeout$IdleState[idleState.ordinal()];
        if (i == 1) {
            return z ? IdleStateEvent.FIRST_ALL_IDLE_STATE_EVENT : IdleStateEvent.ALL_IDLE_STATE_EVENT;
        }
        if (i == 2) {
            return z ? IdleStateEvent.FIRST_READER_IDLE_STATE_EVENT : IdleStateEvent.READER_IDLE_STATE_EVENT;
        }
        if (i == 3) {
            return z ? IdleStateEvent.FIRST_WRITER_IDLE_STATE_EVENT : IdleStateEvent.WRITER_IDLE_STATE_EVENT;
        }
        throw new IllegalArgumentException("Unhandled: state=" + idleState + ", first=" + z);
    }

    public Future<?> schedule(ChannelHandlerContext channelHandlerContext, Runnable runnable, long j, TimeUnit timeUnit) {
        return channelHandlerContext.executor().schedule(runnable, j, timeUnit);
    }

    public long ticksInNanos() {
        return System.nanoTime();
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if (this.writerIdleTimeNanos > 0 || this.allIdleTimeNanos > 0) {
            channelHandlerContext.write(obj, channelPromise.unvoid()).addListener(this.writeListener);
        } else {
            channelHandlerContext.write(obj, channelPromise);
        }
    }

    public IdleStateHandler(long j, long j2, long j3, TimeUnit timeUnit) {
        this(false, j, j2, j3, timeUnit);
    }

    public IdleStateHandler(int i, int i2, int i3) {
        this(i, i2, i3, TimeUnit.SECONDS);
    }
}
