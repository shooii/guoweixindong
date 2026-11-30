package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.channel.unix.UnixChannel;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.UnsupportedMessageTypeException;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.ImmediateExecutor;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.PromiseNotifier;
import io.netty.util.concurrent.ScheduledFuture;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SocketChannel;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLEngineResult$HandshakeStatus;
import javax.net.ssl.SSLEngineResult$Status;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler extends ByteToMessageDecoder implements ChannelOutboundHandler {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_PLAINTEXT_LENGTH = 16384;
    private static final int STATE_CLOSE_NOTIFY = 64;
    private static final int STATE_FIRE_CHANNEL_READ = 256;
    private static final int STATE_FLUSHED_BEFORE_HANDSHAKE = 2;
    private static final int STATE_HANDSHAKE_STARTED = 8;
    private static final int STATE_NEEDS_FLUSH = 16;
    private static final int STATE_OUTBOUND_CLOSED = 32;
    private static final int STATE_PROCESS_TASK = 128;
    private static final int STATE_READ_DURING_HANDSHAKE = 4;
    private static final int STATE_SENT_FIRST_MESSAGE = 1;
    private static final int STATE_UNWRAP_REENTRY = 512;
    private volatile long closeNotifyFlushTimeoutMillis;
    private volatile long closeNotifyReadTimeoutMillis;
    private volatile ChannelHandlerContext ctx;
    private final Executor delegatedTaskExecutor;
    private final SSLEngine engine;
    private final SslHandler$SslEngineType engineType;
    private Promise<Channel> handshakePromise;
    private volatile long handshakeTimeoutMillis;
    private final boolean jdkCompatibilityMode;
    private int packetLength;
    private SslHandler$SslHandlerCoalescingBufferQueue pendingUnencryptedWrites;
    private final ByteBuffer[] singleBuffer;
    private final SslHandler$LazyChannelPromise sslClosePromise;
    private final SslHandler$SslTasksRunner sslTaskRunner;
    private final SslHandler$SslTasksRunner sslTaskRunnerForUnwrap;
    private final boolean startTls;
    private short state;
    volatile int wrapDataSize;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) SslHandler.class);
    private static final Pattern IGNORABLE_CLASS_IN_STACK = Pattern.compile("^.*(?:Socket|Datagram|Sctp|Udt)Channel.*$");
    private static final Pattern IGNORABLE_ERROR_MESSAGE = Pattern.compile("^.*(?:connection.*(?:reset|closed|abort|broken)|broken.*pipe).*$", 2);

    public SslHandler(SSLEngine sSLEngine, boolean z, Executor executor) {
        this.singleBuffer = new ByteBuffer[1];
        this.sslTaskRunnerForUnwrap = new SslHandler$SslTasksRunner(this, true);
        this.sslTaskRunner = new SslHandler$SslTasksRunner(this, false);
        this.handshakePromise = new SslHandler$LazyChannelPromise(this, null);
        this.sslClosePromise = new SslHandler$LazyChannelPromise(this, null);
        this.handshakeTimeoutMillis = 10000L;
        this.closeNotifyFlushTimeoutMillis = 3000L;
        this.wrapDataSize = 16384;
        this.engine = (SSLEngine) ObjectUtil.checkNotNull(sSLEngine, "engine");
        this.delegatedTaskExecutor = (Executor) ObjectUtil.checkNotNull(executor, "delegatedTaskExecutor");
        SslHandler$SslEngineType sslHandler$SslEngineTypeForEngine = SslHandler$SslEngineType.forEngine(sSLEngine);
        this.engineType = sslHandler$SslEngineTypeForEngine;
        this.startTls = z;
        this.jdkCompatibilityMode = sslHandler$SslEngineTypeForEngine.jdkCompatibilityMode(sSLEngine);
        setCumulator(sslHandler$SslEngineTypeForEngine.cumulator);
    }

    public static /* synthetic */ SSLEngine access$100(SslHandler sslHandler) {
        return sslHandler.engine;
    }

    public static /* synthetic */ void access$1000(SslHandler sslHandler, ChannelHandlerContext channelHandlerContext, Throwable th) throws Throwable {
        sslHandler.handleUnwrapThrowable(channelHandlerContext, th);
    }

    public static /* synthetic */ void access$1100(SslHandler sslHandler, ChannelHandlerContext channelHandlerContext, Throwable th) {
        sslHandler.setHandshakeFailure(channelHandlerContext, th);
    }

    public static /* synthetic */ void access$1200(SslHandler sslHandler, ChannelHandlerContext channelHandlerContext) {
        sslHandler.forceFlush(channelHandlerContext);
    }

    public static /* synthetic */ void access$1300(SslHandler sslHandler, ChannelHandlerContext channelHandlerContext) {
        sslHandler.channelReadComplete0(channelHandlerContext);
    }

    public static /* synthetic */ void access$1400(SslHandler sslHandler, int i) {
        sslHandler.clearState(i);
    }

    public static /* synthetic */ void access$1500(SslHandler sslHandler, SslHandler$SslTasksRunner sslHandler$SslTasksRunner) {
        sslHandler.executeDelegatedTask(sslHandler$SslTasksRunner);
    }

    public static /* synthetic */ boolean access$1600(SslHandler sslHandler) {
        return sslHandler.setHandshakeSuccess();
    }

    public static /* synthetic */ void access$1700(SslHandler sslHandler, ChannelHandlerContext channelHandlerContext, boolean z) throws Throwable {
        sslHandler.wrap(channelHandlerContext, z);
    }

    public static /* synthetic */ int access$1800(SslHandler sslHandler, ChannelHandlerContext channelHandlerContext) throws SSLException {
        return sslHandler.unwrapNonAppData(channelHandlerContext);
    }

    public static /* synthetic */ boolean access$1900(SslHandler sslHandler, ChannelHandlerContext channelHandlerContext, boolean z) throws SSLException {
        return sslHandler.wrapNonAppData(channelHandlerContext, z);
    }

    public static /* synthetic */ ByteBuffer[] access$200(SslHandler sslHandler) {
        return sslHandler.singleBuffer;
    }

    public static /* synthetic */ void access$2200(SslHandler sslHandler, Promise promise) {
        sslHandler.renegotiateOnEventLoop(promise);
    }

    public static /* synthetic */ void access$2300(SslHandler sslHandler, ChannelHandlerContext channelHandlerContext, Throwable th) {
        sslHandler.releaseAndFailAll(channelHandlerContext, th);
    }

    public static /* synthetic */ InternalLogger access$2400() {
        return logger;
    }

    public static /* synthetic */ void access$2500(ChannelFuture channelFuture, ChannelPromise channelPromise) {
        addCloseListener(channelFuture, channelPromise);
    }

    public static /* synthetic */ long access$2600(SslHandler sslHandler) {
        return sslHandler.closeNotifyReadTimeoutMillis;
    }

    public static /* synthetic */ SslHandler$LazyChannelPromise access$2700(SslHandler sslHandler) {
        return sslHandler.sslClosePromise;
    }

    public static /* synthetic */ boolean access$2800(ByteBuf byteBuf, ByteBuf byteBuf2, int i) {
        return attemptCopyToCumulation(byteBuf, byteBuf2, i);
    }

    public static /* synthetic */ SslHandler$SslEngineType access$2900(SslHandler sslHandler) {
        return sslHandler.engineType;
    }

    public static /* synthetic */ ByteBuffer access$300(ByteBuf byteBuf, int i, int i2) {
        return toByteBuffer(byteBuf, i, i2);
    }

    public static /* synthetic */ void access$500(SslHandler sslHandler, ChannelPromise channelPromise) {
        sslHandler.closeOutbound0(channelPromise);
    }

    public static /* synthetic */ void access$600(SslHandler sslHandler, ChannelHandlerContext channelHandlerContext, Throwable th) {
        sslHandler.setHandshakeFailureTransportFailure(channelHandlerContext, th);
    }

    public static /* synthetic */ void access$700(SslHandler sslHandler, Throwable th) {
        sslHandler.notifyClosePromise(th);
    }

    public static /* synthetic */ SslHandler$SslTasksRunner access$800(SslHandler sslHandler, boolean z) {
        return sslHandler.getTaskRunner(z);
    }

    public static /* synthetic */ ChannelHandlerContext access$900(SslHandler sslHandler) {
        return sslHandler.ctx;
    }

    private static void addCloseListener(ChannelFuture channelFuture, ChannelPromise channelPromise) {
        PromiseNotifier.cascade(false, channelFuture, channelPromise);
    }

    private ByteBuf allocate(ChannelHandlerContext channelHandlerContext, int i) {
        ByteBufAllocator byteBufAllocatorAlloc = channelHandlerContext.alloc();
        return this.engineType.wantsDirectBuffer ? byteBufAllocatorAlloc.directBuffer(i) : byteBufAllocatorAlloc.buffer(i);
    }

    private ByteBuf allocateOutNetBuf(ChannelHandlerContext channelHandlerContext, int i, int i2) {
        return this.engineType.allocateWrapBuffer(this, channelHandlerContext.alloc(), i, i2);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void applyHandshakeTimeout() {
        Promise<Channel> promise = this.handshakePromise;
        long j = this.handshakeTimeoutMillis;
        if (j <= 0 || promise.isDone()) {
            return;
        }
        promise.addListener(new SslHandler$8(this, this.ctx.executor().schedule((Runnable) new SslHandler$7(this, promise, j), j, TimeUnit.MILLISECONDS)));
    }

    private static boolean attemptCopyToCumulation(ByteBuf byteBuf, ByteBuf byteBuf2, int i) {
        int i2 = byteBuf2.readableBytes();
        int iCapacity = byteBuf.capacity();
        if (i - byteBuf.readableBytes() < i2 || ((!byteBuf.isWritable(i2) || iCapacity < i) && (iCapacity >= i || !ByteBufUtil.ensureWritableSuccess(byteBuf.ensureWritable(i2, false))))) {
            return false;
        }
        byteBuf.writeBytes(byteBuf2);
        byteBuf2.release();
        return true;
    }

    private void channelReadComplete0(ChannelHandlerContext channelHandlerContext) {
        discardSomeReadBytes();
        flushIfNeeded(channelHandlerContext);
        readIfNeeded(channelHandlerContext);
        clearState(256);
        channelHandlerContext.fireChannelReadComplete();
    }

    private void clearState(int i) {
        this.state = (short) ((~i) & this.state);
    }

    private void closeOutbound0(ChannelPromise channelPromise) {
        setState(32);
        this.engine.closeOutbound();
        try {
            flush(this.ctx, channelPromise);
        } catch (Exception e) {
            if (channelPromise.tryFailure(e)) {
                return;
            }
            logger.warn("{} flush() raised a masked exception.", this.ctx.channel(), e);
        }
    }

    private void closeOutboundAndChannel(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise, boolean z) throws Exception {
        setState(32);
        this.engine.closeOutbound();
        if (!channelHandlerContext.channel().isActive()) {
            if (z) {
                channelHandlerContext.disconnect(channelPromise);
                return;
            } else {
                channelHandlerContext.close(channelPromise);
                return;
            }
        }
        ChannelPromise channelPromiseNewPromise = channelHandlerContext.newPromise();
        try {
            flush(channelHandlerContext, channelPromiseNewPromise);
        } finally {
            if (isStateSet(64)) {
                this.sslClosePromise.addListener((GenericFutureListener) new SslHandler$5(this, channelPromise));
            } else {
                setState(64);
                safeClose(channelHandlerContext, channelPromiseNewPromise, (ChannelPromise) PromiseNotifier.cascade(false, channelHandlerContext.newPromise(), channelPromise));
            }
        }
    }

    private void decodeJdkCompatible(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Throwable {
        int i = this.packetLength;
        if (i <= 0) {
            int i2 = byteBuf.readableBytes();
            if (i2 < 5) {
                return;
            }
            int encryptedPacketLength = SslUtils.getEncryptedPacketLength(byteBuf, byteBuf.readerIndex());
            if (encryptedPacketLength == -2) {
                NotSslRecordException notSslRecordException = new NotSslRecordException("not an SSL/TLS record: " + ByteBufUtil.hexDump(byteBuf));
                byteBuf.skipBytes(byteBuf.readableBytes());
                setHandshakeFailure(channelHandlerContext, notSslRecordException);
                throw notSslRecordException;
            }
            if (encryptedPacketLength > i2) {
                this.packetLength = encryptedPacketLength;
                return;
            }
            i = encryptedPacketLength;
        } else if (byteBuf.readableBytes() < i) {
            return;
        }
        this.packetLength = 0;
        try {
            unwrap(channelHandlerContext, byteBuf, i);
        } catch (Throwable th) {
            handleUnwrapThrowable(channelHandlerContext, th);
        }
    }

    private void decodeNonJdkCompatible(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) throws Throwable {
        try {
            unwrap(channelHandlerContext, byteBuf, byteBuf.readableBytes());
        } catch (Throwable th) {
            handleUnwrapThrowable(channelHandlerContext, th);
        }
    }

    private void executeChannelRead(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf) {
        try {
            channelHandlerContext.executor().execute(new SslHandler$4(this, channelHandlerContext, byteBuf));
        } catch (RejectedExecutionException e) {
            byteBuf.release();
            throw e;
        }
    }

    private void executeDelegatedTask(SslHandler$SslTasksRunner sslHandler$SslTasksRunner) {
        setState(128);
        try {
            this.delegatedTaskExecutor.execute(sslHandler$SslTasksRunner);
        } catch (RejectedExecutionException e) {
            clearState(128);
            throw e;
        }
    }

    private void executeNotifyClosePromise(ChannelHandlerContext channelHandlerContext) {
        try {
            channelHandlerContext.executor().execute(new SslHandler$3(this));
        } catch (RejectedExecutionException e) {
            notifyClosePromise(e);
        }
    }

    private void flushIfNeeded(ChannelHandlerContext channelHandlerContext) {
        if (isStateSet(16)) {
            forceFlush(channelHandlerContext);
        }
    }

    private void forceFlush(ChannelHandlerContext channelHandlerContext) {
        clearState(16);
        channelHandlerContext.flush();
    }

    private SslHandler$SslTasksRunner getTaskRunner(boolean z) {
        return z ? this.sslTaskRunnerForUnwrap : this.sslTaskRunner;
    }

    private void handleUnwrapThrowable(ChannelHandlerContext channelHandlerContext, Throwable th) throws Throwable {
        SslHandler sslHandler;
        ChannelHandlerContext channelHandlerContext2;
        Throwable th2;
        try {
            if (this.handshakePromise.tryFailure(th)) {
                channelHandlerContext.fireUserEventTriggered(new SslHandshakeCompletionEvent(th));
            }
            if (this.pendingUnencryptedWrites != null) {
                wrapAndFlush(channelHandlerContext);
            }
            setHandshakeFailure(channelHandlerContext, th, true, false, true);
            th2 = th;
        } catch (SSLException e) {
            sslHandler = this;
            channelHandlerContext2 = channelHandlerContext;
            th2 = th;
            try {
                logger.debug("SSLException during trying to call SSLEngine.wrap(...) because of an previous SSLException, ignoring...", (Throwable) e);
                sslHandler.setHandshakeFailure(channelHandlerContext2, th2, true, false, true);
            } catch (Throwable th3) {
                th = th3;
                sslHandler.setHandshakeFailure(channelHandlerContext2, th2, true, false, true);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            sslHandler = this;
            channelHandlerContext2 = channelHandlerContext;
            th2 = th;
            sslHandler.setHandshakeFailure(channelHandlerContext2, th2, true, false, true);
            throw th;
        }
        PlatformDependent.throwException(th2);
    }

    private void handshake(boolean z) {
        if (this.engine.getHandshakeStatus() == SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING && !this.handshakePromise.isDone()) {
            ChannelHandlerContext channelHandlerContext = this.ctx;
            try {
                this.engine.beginHandshake();
                wrapNonAppData(channelHandlerContext, false);
                if (z) {
                    forceFlush(channelHandlerContext);
                }
            } catch (Throwable th) {
                try {
                    setHandshakeFailure(channelHandlerContext, th);
                } finally {
                    if (z) {
                        forceFlush(channelHandlerContext);
                    }
                }
            }
        }
    }

    private boolean ignoreException(Throwable th) {
        if (!(th instanceof SSLException) && (th instanceof IOException) && this.sslClosePromise.isDone()) {
            String message = th.getMessage();
            if (message != null && IGNORABLE_ERROR_MESSAGE.matcher(message).matches()) {
                return true;
            }
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                String className = stackTraceElement.getClassName();
                String methodName = stackTraceElement.getMethodName();
                if (!className.startsWith("io.netty.") && "read".equals(methodName)) {
                    if (IGNORABLE_CLASS_IN_STACK.matcher(className).matches()) {
                        return true;
                    }
                    try {
                        Class<?> clsLoadClass = PlatformDependent.getClassLoader(getClass()).loadClass(className);
                        if (!SocketChannel.class.isAssignableFrom(clsLoadClass) && !DatagramChannel.class.isAssignableFrom(clsLoadClass)) {
                            if (PlatformDependent.javaVersion() >= 7 && "com.sun.nio.sctp.SctpChannel".equals(clsLoadClass.getSuperclass().getName())) {
                                return true;
                            }
                        }
                        return true;
                    } catch (Throwable th2) {
                        InternalLogger internalLogger = logger;
                        if (internalLogger.isDebugEnabled()) {
                            internalLogger.debug("Unexpected exception while loading class {} classname {}", getClass(), className, th2);
                        }
                    }
                }
            }
        }
        return false;
    }

    private static boolean inEventLoop(Executor executor) {
        return (executor instanceof EventExecutor) && ((EventExecutor) executor).inEventLoop();
    }

    public static boolean isEncrypted(ByteBuf byteBuf) {
        if (byteBuf.readableBytes() >= 5) {
            return SslUtils.getEncryptedPacketLength(byteBuf, byteBuf.readerIndex()) != -2;
        }
        xm5.a("buffer must have at least 5 readable bytes");
        return false;
    }

    private boolean isStateSet(int i) {
        return (this.state & i) == i;
    }

    private static IllegalStateException newPendingWritesNullException() {
        return new IllegalStateException("pendingUnencryptedWrites is null, handlerRemoved0 called?");
    }

    private void notifyClosePromise(Throwable th) {
        SslHandler$LazyChannelPromise sslHandler$LazyChannelPromise = this.sslClosePromise;
        if (th == null) {
            if (sslHandler$LazyChannelPromise.trySuccess(this.ctx.channel())) {
                this.ctx.fireUserEventTriggered(SslCloseCompletionEvent.SUCCESS);
            }
        } else if (sslHandler$LazyChannelPromise.tryFailure(th)) {
            this.ctx.fireUserEventTriggered(new SslCloseCompletionEvent(th));
        }
    }

    private void readIfNeeded(ChannelHandlerContext channelHandlerContext) {
        if (channelHandlerContext.channel().config().isAutoRead()) {
            return;
        }
        if (isStateSet(256) && this.handshakePromise.isDone()) {
            return;
        }
        channelHandlerContext.read();
    }

    private void releaseAndFailAll(ChannelHandlerContext channelHandlerContext, Throwable th) {
        SslHandler$SslHandlerCoalescingBufferQueue sslHandler$SslHandlerCoalescingBufferQueue = this.pendingUnencryptedWrites;
        if (sslHandler$SslHandlerCoalescingBufferQueue != null) {
            sslHandler$SslHandlerCoalescingBufferQueue.releaseAndFailAll(channelHandlerContext, th);
        }
    }

    private void renegotiateOnEventLoop(Promise<Channel> promise) {
        Future future = this.handshakePromise;
        if (!future.isDone()) {
            PromiseNotifier.cascade(future, promise);
            return;
        }
        this.handshakePromise = promise;
        handshake(true);
        applyHandshakeTimeout();
    }

    private boolean runDelegatedTasks(boolean z) {
        Executor executor = this.delegatedTaskExecutor;
        if (executor != ImmediateExecutor.INSTANCE && !inEventLoop(executor)) {
            executeDelegatedTask(z);
            return false;
        }
        while (true) {
            Runnable delegatedTask = this.engine.getDelegatedTask();
            if (delegatedTask == null) {
                return true;
            }
            setState(128);
            if (delegatedTask instanceof AsyncRunnable) {
                try {
                    SslHandler$AsyncTaskCompletionHandler sslHandler$AsyncTaskCompletionHandler = new SslHandler$AsyncTaskCompletionHandler(this, z);
                    ((AsyncRunnable) delegatedTask).run(sslHandler$AsyncTaskCompletionHandler);
                    boolean zResumeLater = sslHandler$AsyncTaskCompletionHandler.resumeLater();
                    if (zResumeLater) {
                        if (!zResumeLater) {
                            clearState(128);
                        }
                        return false;
                    }
                    if (!zResumeLater) {
                        clearState(128);
                    }
                } catch (Throwable th) {
                    clearState(128);
                    throw th;
                }
            } else {
                try {
                    delegatedTask.run();
                    clearState(128);
                } catch (Throwable th2) {
                    clearState(128);
                    throw th2;
                }
            }
        }
    }

    private void safeClose(ChannelHandlerContext channelHandlerContext, ChannelFuture channelFuture, ChannelPromise channelPromise) {
        if (!channelHandlerContext.channel().isActive()) {
            channelHandlerContext.close(channelPromise);
            return;
        }
        ScheduledFuture<?> scheduledFutureSchedule = null;
        if (!channelFuture.isDone()) {
            long j = this.closeNotifyFlushTimeoutMillis;
            if (j > 0) {
                scheduledFutureSchedule = channelHandlerContext.executor().schedule((Runnable) new SslHandler$9(this, channelFuture, channelHandlerContext, channelPromise), j, TimeUnit.MILLISECONDS);
            }
        }
        channelFuture.addListener(new SslHandler$10(this, scheduledFutureSchedule, channelHandlerContext, channelPromise));
    }

    private void setHandshakeFailure(ChannelHandlerContext channelHandlerContext, Throwable th, boolean z, boolean z2, boolean z3) {
        String message;
        try {
            setState(32);
            this.engine.closeOutbound();
            if (z) {
                try {
                    this.engine.closeInbound();
                } catch (SSLException e) {
                    InternalLogger internalLogger = logger;
                    if (internalLogger.isDebugEnabled() && ((message = e.getMessage()) == null || (!message.contains("possible truncation attack") && !message.contains("closing inbound before receiving peer's close_notify")))) {
                        internalLogger.debug("{} SSLEngine.closeInbound() raised an exception.", channelHandlerContext.channel(), e);
                    }
                }
            }
            if (this.handshakePromise.tryFailure(th) || z3) {
                SslUtils.handleHandshakeFailure(channelHandlerContext, th, z2);
            }
            releaseAndFailAll(channelHandlerContext, th);
        } catch (Throwable th2) {
            releaseAndFailAll(channelHandlerContext, th);
            throw th2;
        }
    }

    private void setHandshakeFailureTransportFailure(ChannelHandlerContext channelHandlerContext, Throwable th) {
        try {
            SSLException sSLException = new SSLException("failure when writing TLS control frames", th);
            releaseAndFailAll(channelHandlerContext, sSLException);
            if (this.handshakePromise.tryFailure(sSLException)) {
                channelHandlerContext.fireUserEventTriggered(new SslHandshakeCompletionEvent(sSLException));
            }
        } finally {
            channelHandlerContext.close();
        }
    }

    private boolean setHandshakeSuccess() {
        boolean z = !this.handshakePromise.isDone() && this.handshakePromise.trySuccess(this.ctx.channel());
        if (z) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                SSLSession session = this.engine.getSession();
                internalLogger.debug("{} HANDSHAKEN: protocol:{} cipher suite:{}", this.ctx.channel(), session.getProtocol(), session.getCipherSuite());
            }
            this.ctx.fireUserEventTriggered(SslHandshakeCompletionEvent.SUCCESS);
        }
        if (isStateSet(4)) {
            clearState(4);
            if (!this.ctx.channel().config().isAutoRead()) {
                this.ctx.read();
            }
        }
        return z;
    }

    private boolean setHandshakeSuccessUnwrapMarkReentry() {
        boolean zIsStateSet = isStateSet(STATE_UNWRAP_REENTRY);
        if (!zIsStateSet) {
            setState(STATE_UNWRAP_REENTRY);
        }
        try {
            return setHandshakeSuccess();
        } finally {
            if (!zIsStateSet) {
                clearState(STATE_UNWRAP_REENTRY);
            }
        }
    }

    private void setOpensslEngineSocketFd(Channel channel) {
        if (channel instanceof UnixChannel) {
            SSLEngine sSLEngine = this.engine;
            if (sSLEngine instanceof ReferenceCountedOpenSslEngine) {
                ((ReferenceCountedOpenSslEngine) sSLEngine).bioSetFd(((UnixChannel) channel).fd().intValue());
            }
        }
    }

    private void setState(int i) {
        this.state = (short) (i | this.state);
    }

    private void startHandshakeProcessing(boolean z) {
        if (isStateSet(8)) {
            if (isStateSet(16)) {
                forceFlush(this.ctx);
            }
        } else {
            setState(8);
            if (this.engine.getUseClientMode()) {
                handshake(z);
            }
            applyHandshakeTimeout();
        }
    }

    private static ByteBuffer toByteBuffer(ByteBuf byteBuf, int i, int i2) {
        return byteBuf.nioBufferCount() == 1 ? byteBuf.internalNioBuffer(i, i2) : byteBuf.nioBuffer(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b2 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x002f, B:22:0x0051, B:24:0x0057, B:30:0x006d, B:32:0x0071, B:44:0x0099, B:46:0x009d, B:72:0x00d7, B:74:0x00de, B:76:0x00e6, B:78:0x00ec, B:55:0x00b2, B:61:0x00be, B:65:0x00c5, B:66:0x00c9, B:69:0x00d0, B:71:0x00d4, B:49:0x00a5, B:51:0x00a9, B:35:0x0077, B:38:0x007d, B:39:0x0080, B:43:0x0090, B:42:0x008f, B:10:0x0037, B:12:0x003d, B:21:0x0050, B:15:0x0044), top: B:94:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4 A[Catch: all -> 0x0034, EDGE_INSN: B:71:0x00d4->B:72:0x00d7 BREAK  A[LOOP:0: B:94:0x0010->B:104:?], TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x002f, B:22:0x0051, B:24:0x0057, B:30:0x006d, B:32:0x0071, B:44:0x0099, B:46:0x009d, B:72:0x00d7, B:74:0x00de, B:76:0x00e6, B:78:0x00ec, B:55:0x00b2, B:61:0x00be, B:65:0x00c5, B:66:0x00c9, B:69:0x00d0, B:71:0x00d4, B:49:0x00a5, B:51:0x00a9, B:35:0x0077, B:38:0x007d, B:39:0x0080, B:43:0x0090, B:42:0x008f, B:10:0x0037, B:12:0x003d, B:21:0x0050, B:15:0x0044), top: B:94:0x0010 }] */
    private int unwrap(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, int i) throws Throwable {
        boolean z;
        ReferenceCounted referenceCountedAllocate = allocate(channelHandlerContext, i);
        int i2 = i;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        do {
            try {
                SSLEngineResult sSLEngineResultUnwrap = this.engineType.unwrap(this, byteBuf, i2, referenceCountedAllocate);
                SSLEngineResult$Status status = sSLEngineResultUnwrap.getStatus();
                SSLEngineResult$HandshakeStatus handshakeStatus = sSLEngineResultUnwrap.getHandshakeStatus();
                int iBytesProduced = sSLEngineResultUnwrap.bytesProduced();
                int iBytesConsumed = sSLEngineResultUnwrap.bytesConsumed();
                byteBuf.skipBytes(iBytesConsumed);
                i2 -= iBytesConsumed;
                SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatus = SSLEngineResult$HandshakeStatus.FINISHED;
                if (handshakeStatus == sSLEngineResult$HandshakeStatus || handshakeStatus == SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING) {
                    if (!referenceCountedAllocate.isReadable()) {
                        if (!setHandshakeSuccess()) {
                            if (handshakeStatus == sSLEngineResult$HandshakeStatus) {
                                z = false;
                            }
                        }
                        z2 |= z;
                    } else if (!setHandshakeSuccessUnwrapMarkReentry()) {
                        if (handshakeStatus == sSLEngineResult$HandshakeStatus) {
                            z = false;
                        }
                        z2 |= z;
                    }
                    z = true;
                    z2 |= z;
                }
                if (referenceCountedAllocate.isReadable()) {
                    setState(256);
                    if (isStateSet(STATE_UNWRAP_REENTRY)) {
                        try {
                            executeChannelRead(channelHandlerContext, referenceCountedAllocate);
                            z4 = true;
                        } catch (Throwable th) {
                            th = th;
                            z4 = true;
                            if (referenceCountedAllocate != null) {
                                referenceCountedAllocate.release();
                            }
                            if (z3) {
                                if (z4) {
                                    executeNotifyClosePromise(channelHandlerContext);
                                } else {
                                    notifyClosePromise(null);
                                }
                            }
                            throw th;
                        }
                    } else {
                        channelHandlerContext.fireChannelRead(referenceCountedAllocate);
                    }
                    referenceCountedAllocate = null;
                }
                if (status == SSLEngineResult$Status.CLOSED) {
                    z3 = true;
                } else if (status == SSLEngineResult$Status.BUFFER_OVERFLOW) {
                    if (referenceCountedAllocate != null) {
                        referenceCountedAllocate.release();
                    }
                    int applicationBufferSize = this.engine.getSession().getApplicationBufferSize();
                    SslHandler$SslEngineType sslHandler$SslEngineType = this.engineType;
                    if (applicationBufferSize >= iBytesProduced) {
                        applicationBufferSize -= iBytesProduced;
                    }
                    referenceCountedAllocate = allocate(channelHandlerContext, sslHandler$SslEngineType.calculatePendingData(this, applicationBufferSize));
                }
                SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatus2 = SSLEngineResult$HandshakeStatus.NEED_TASK;
                if (handshakeStatus != sSLEngineResult$HandshakeStatus2) {
                    if (handshakeStatus != SSLEngineResult$HandshakeStatus.NEED_WRAP || !wrapNonAppData(channelHandlerContext, true) || i2 != 0) {
                        if (status != SSLEngineResult$Status.BUFFER_UNDERFLOW) {
                        }
                        if (handshakeStatus == SSLEngineResult$HandshakeStatus.NEED_UNWRAP) {
                            break;
                        }
                        readIfNeeded(channelHandlerContext);
                        break;
                    }
                    break;
                }
                if (!runDelegatedTasks(true)) {
                    z2 = false;
                    break;
                }
                if (status != SSLEngineResult$Status.BUFFER_UNDERFLOW || (handshakeStatus != sSLEngineResult$HandshakeStatus2 && ((iBytesConsumed == 0 && iBytesProduced == 0) || (i2 == 0 && handshakeStatus == SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING)))) {
                    if (handshakeStatus == SSLEngineResult$HandshakeStatus.NEED_UNWRAP) {
                        break;
                    }
                    readIfNeeded(channelHandlerContext);
                    break;
                }
                if (referenceCountedAllocate == null) {
                    referenceCountedAllocate = allocate(channelHandlerContext, i2);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } while (!channelHandlerContext.isRemoved());
        if (isStateSet(2) && this.handshakePromise.isDone()) {
            clearState(2);
            z2 = true;
        }
        if (z2) {
            wrap(channelHandlerContext, true);
        }
        if (referenceCountedAllocate != null) {
            referenceCountedAllocate.release();
        }
        if (z3) {
            if (z4) {
                executeNotifyClosePromise(channelHandlerContext);
            } else {
                notifyClosePromise(null);
            }
        }
        return i - i2;
    }

    private int unwrapNonAppData(ChannelHandlerContext channelHandlerContext) throws SSLException {
        return unwrap(channelHandlerContext, Unpooled.EMPTY_BUFFER, 0);
    }

    private void wrap(ChannelHandlerContext channelHandlerContext, boolean z) throws Throwable {
        ByteBufAllocator byteBufAllocatorAlloc = channelHandlerContext.alloc();
        ByteBuf byteBuf = null;
        try {
            int i = this.wrapDataSize;
            ByteBuf byteBufAllocateOutNetBuf = null;
            while (!channelHandlerContext.isRemoved()) {
                try {
                    ChannelPromise channelPromiseNewPromise = channelHandlerContext.newPromise();
                    SslHandler$SslHandlerCoalescingBufferQueue sslHandler$SslHandlerCoalescingBufferQueue = this.pendingUnencryptedWrites;
                    ByteBuf byteBufRemove = i > 0 ? sslHandler$SslHandlerCoalescingBufferQueue.remove(byteBufAllocatorAlloc, i, channelPromiseNewPromise) : sslHandler$SslHandlerCoalescingBufferQueue.removeFirst(channelPromiseNewPromise);
                    if (byteBufRemove == null) {
                        break;
                    }
                    if (byteBufAllocateOutNetBuf == null) {
                        byteBufAllocateOutNetBuf = allocateOutNetBuf(channelHandlerContext, byteBufRemove.readableBytes(), byteBufRemove.nioBufferCount());
                    }
                    SSLEngineResult sSLEngineResultWrap = wrap(byteBufAllocatorAlloc, this.engine, byteBufRemove, byteBufAllocateOutNetBuf);
                    if (byteBufRemove.isReadable()) {
                        this.pendingUnencryptedWrites.addFirst(byteBufRemove, channelPromiseNewPromise);
                        channelPromiseNewPromise = null;
                    } else {
                        byteBufRemove.release();
                    }
                    if (byteBufAllocateOutNetBuf.isReadable()) {
                        if (channelPromiseNewPromise != null) {
                            channelHandlerContext.write(byteBufAllocateOutNetBuf, channelPromiseNewPromise);
                        } else {
                            channelHandlerContext.write(byteBufAllocateOutNetBuf);
                        }
                        byteBufAllocateOutNetBuf = null;
                    } else if (channelPromiseNewPromise != null) {
                        channelHandlerContext.write(Unpooled.EMPTY_BUFFER, channelPromiseNewPromise);
                    }
                    if (sSLEngineResultWrap.getStatus() == SSLEngineResult$Status.CLOSED) {
                        Throwable thCause = this.handshakePromise.cause();
                        if (thCause == null && (thCause = this.sslClosePromise.cause()) == null) {
                            thCause = new SslClosedEngineException("SSLEngine closed already");
                        }
                        this.pendingUnencryptedWrites.releaseAndFailAll(channelHandlerContext, thCause);
                        if (byteBufAllocateOutNetBuf != null) {
                            byteBufAllocateOutNetBuf.release();
                        }
                        if (z) {
                            setState(16);
                            return;
                        }
                        return;
                    }
                    int i2 = SslHandler$11.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[sSLEngineResultWrap.getHandshakeStatus().ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2 || i2 == 3) {
                            setHandshakeSuccess();
                        } else {
                            if (i2 != 4) {
                                if (i2 != 5) {
                                    throw new IllegalStateException("Unknown handshake status: " + sSLEngineResultWrap.getHandshakeStatus());
                                }
                                readIfNeeded(channelHandlerContext);
                                if (byteBufAllocateOutNetBuf != null) {
                                    byteBufAllocateOutNetBuf.release();
                                }
                                if (z) {
                                    setState(16);
                                    return;
                                }
                                return;
                            }
                            if (sSLEngineResultWrap.bytesProduced() > 0 && this.pendingUnencryptedWrites.isEmpty()) {
                                this.pendingUnencryptedWrites.add(Unpooled.EMPTY_BUFFER);
                            }
                        }
                    } else if (!runDelegatedTasks(z)) {
                        break;
                    }
                } catch (Throwable th) {
                    th = th;
                    byteBuf = byteBufAllocateOutNetBuf;
                    if (byteBuf != null) {
                        byteBuf.release();
                    }
                    if (z) {
                        setState(16);
                    }
                    throw th;
                }
            }
            if (byteBufAllocateOutNetBuf != null) {
                byteBufAllocateOutNetBuf.release();
            }
            if (z) {
                setState(16);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void wrapAndFlush(ChannelHandlerContext channelHandlerContext) throws SSLException {
        if (this.pendingUnencryptedWrites.isEmpty()) {
            this.pendingUnencryptedWrites.add(Unpooled.EMPTY_BUFFER, channelHandlerContext.newPromise());
        }
        if (!this.handshakePromise.isDone()) {
            setState(2);
        }
        try {
            wrap(channelHandlerContext, false);
        } finally {
            forceFlush(channelHandlerContext);
        }
    }

    private boolean wrapNonAppData(ChannelHandlerContext channelHandlerContext, boolean z) throws SSLException {
        ByteBufAllocator byteBufAllocatorAlloc = channelHandlerContext.alloc();
        ByteBuf byteBufAllocateOutNetBuf = null;
        while (!channelHandlerContext.isRemoved()) {
            try {
                if (byteBufAllocateOutNetBuf == null) {
                    byteBufAllocateOutNetBuf = allocateOutNetBuf(channelHandlerContext, 2048, 1);
                }
                SSLEngineResult sSLEngineResultWrap = wrap(byteBufAllocatorAlloc, this.engine, Unpooled.EMPTY_BUFFER, byteBufAllocateOutNetBuf);
                if (sSLEngineResultWrap.bytesProduced() > 0) {
                    channelHandlerContext.write(byteBufAllocateOutNetBuf).addListener(new SslHandler$2(this, channelHandlerContext));
                    if (z) {
                        setState(16);
                    }
                    byteBufAllocateOutNetBuf = null;
                }
                SSLEngineResult$HandshakeStatus handshakeStatus = sSLEngineResultWrap.getHandshakeStatus();
                int i = SslHandler$11.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus[handshakeStatus.ordinal()];
                if (i == 1) {
                    if (!runDelegatedTasks(z)) {
                        break;
                    }
                    break;
                }
                if (i == 2) {
                    if (setHandshakeSuccess() && z && !this.pendingUnencryptedWrites.isEmpty()) {
                        wrap(channelHandlerContext, true);
                    }
                    if (byteBufAllocateOutNetBuf != null) {
                        byteBufAllocateOutNetBuf.release();
                    }
                    return false;
                }
                if (i == 3) {
                    if (setHandshakeSuccess() && z && !this.pendingUnencryptedWrites.isEmpty()) {
                        wrap(channelHandlerContext, true);
                    }
                    if (!z) {
                        unwrapNonAppData(channelHandlerContext);
                    }
                    if (byteBufAllocateOutNetBuf != null) {
                        byteBufAllocateOutNetBuf.release();
                    }
                    return true;
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("Unknown handshake status: " + sSLEngineResultWrap.getHandshakeStatus());
                    }
                    if (z || unwrapNonAppData(channelHandlerContext) <= 0) {
                        if (byteBufAllocateOutNetBuf != null) {
                            byteBufAllocateOutNetBuf.release();
                        }
                        return false;
                    }
                }
                if ((sSLEngineResultWrap.bytesProduced() == 0 && handshakeStatus != SSLEngineResult$HandshakeStatus.NEED_TASK) || (sSLEngineResultWrap.bytesConsumed() == 0 && sSLEngineResultWrap.getHandshakeStatus() == SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING)) {
                    break;
                    break;
                }
            } catch (Throwable th) {
                if (byteBufAllocateOutNetBuf != null) {
                    byteBufAllocateOutNetBuf.release();
                }
                throw th;
            }
        }
        if (byteBufAllocateOutNetBuf != null) {
            byteBufAllocateOutNetBuf.release();
        }
        return false;
    }

    public String applicationProtocol() {
        Object objEngine = engine();
        if (objEngine instanceof ApplicationProtocolAccessor) {
            return ((ApplicationProtocolAccessor) objEngine).getNegotiatedApplicationProtocol();
        }
        return null;
    }

    public void bind(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.bind(socketAddress, channelPromise);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter
    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        setOpensslEngineSocketFd(channelHandlerContext.channel());
        if (!this.startTls) {
            startHandshakeProcessing(true);
        }
        channelHandlerContext.fireChannelActive();
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        boolean z = this.handshakePromise.cause() != null;
        ClosedChannelException closedChannelException = new ClosedChannelException();
        if (isStateSet(8) && !this.handshakePromise.isDone()) {
            ThrowableUtil.addSuppressed(closedChannelException, new StacklessSSLHandshakeException("Connection closed while SSL/TLS handshake was in progress"));
        }
        setHandshakeFailure(channelHandlerContext, closedChannelException, !isStateSet(32), isStateSet(8), false);
        notifyClosePromise(closedChannelException);
        try {
            super.channelInactive(channelHandlerContext);
        } catch (DecoderException e) {
            if (!z || !(e.getCause() instanceof SSLException)) {
                throw e;
            }
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter
    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelReadComplete0(channelHandlerContext);
    }

    @Deprecated
    public ChannelFuture close() {
        return closeOutbound();
    }

    public ChannelFuture closeOutbound(ChannelPromise channelPromise) {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext.executor().inEventLoop()) {
            closeOutbound0(channelPromise);
            return channelPromise;
        }
        channelHandlerContext.executor().execute(new SslHandler$1(this, channelPromise));
        return channelPromise;
    }

    public void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.connect(socketAddress, socketAddress2, channelPromise);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Throwable {
        if (isStateSet(128)) {
            return;
        }
        if (this.jdkCompatibilityMode) {
            decodeJdkCompatible(channelHandlerContext, byteBuf);
        } else {
            decodeNonJdkCompatible(channelHandlerContext, byteBuf);
        }
    }

    public void deregister(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.deregister(channelPromise);
    }

    public void disconnect(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        closeOutboundAndChannel(channelHandlerContext, channelPromise, true);
    }

    public SSLEngine engine() {
        return this.engine;
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) throws Exception {
        if (!ignoreException(th)) {
            channelHandlerContext.fireExceptionCaught(th);
            return;
        }
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            internalLogger.debug("{} Swallowing a harmless 'connection reset by peer / broken pipe' error that occurred while writing close_notify in response to the peer's close_notify", channelHandlerContext.channel(), th);
        }
        if (channelHandlerContext.channel().isActive()) {
            channelHandlerContext.close();
        }
    }

    public void flush(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.startTls && !isStateSet(1)) {
            setState(1);
            this.pendingUnencryptedWrites.writeAndRemoveAll(channelHandlerContext);
            forceFlush(channelHandlerContext);
            startHandshakeProcessing(true);
            return;
        }
        if (isStateSet(128)) {
            return;
        }
        try {
            wrapAndFlush(channelHandlerContext);
        } catch (Throwable th) {
            setHandshakeFailure(channelHandlerContext, th);
            PlatformDependent.throwException(th);
        }
    }

    public final long getCloseNotifyFlushTimeoutMillis() {
        return this.closeNotifyFlushTimeoutMillis;
    }

    public final long getCloseNotifyReadTimeoutMillis() {
        return this.closeNotifyReadTimeoutMillis;
    }

    @Deprecated
    public long getCloseNotifyTimeoutMillis() {
        return getCloseNotifyFlushTimeoutMillis();
    }

    public long getHandshakeTimeoutMillis() {
        return this.handshakeTimeoutMillis;
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
        Channel channel = channelHandlerContext.channel();
        this.pendingUnencryptedWrites = new SslHandler$SslHandlerCoalescingBufferQueue(this, channel, 16);
        setOpensslEngineSocketFd(channel);
        boolean zEquals = Boolean.TRUE.equals(channel.config().getOption(ChannelOption.TCP_FASTOPEN_CONNECT));
        boolean zIsActive = channel.isActive();
        if (zIsActive || zEquals) {
            startHandshakeProcessing(zIsActive);
            if (zEquals) {
                ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = channel.unsafe().outboundBuffer();
                if (channelOutboundBufferOutboundBuffer == null || channelOutboundBufferOutboundBuffer.totalPendingWriteBytes() > 0) {
                    setState(16);
                }
            }
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void handlerRemoved0(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            SslHandler$SslHandlerCoalescingBufferQueue sslHandler$SslHandlerCoalescingBufferQueue = this.pendingUnencryptedWrites;
            if (sslHandler$SslHandlerCoalescingBufferQueue != null && !sslHandler$SslHandlerCoalescingBufferQueue.isEmpty()) {
                this.pendingUnencryptedWrites.releaseAndFailAll(channelHandlerContext, new ChannelException("Pending write on removal of SslHandler"));
            }
            SSLException sSLException = null;
            this.pendingUnencryptedWrites = null;
            if (!this.handshakePromise.isDone()) {
                sSLException = new SSLHandshakeException("SslHandler removed before handshake completed");
                if (this.handshakePromise.tryFailure(sSLException)) {
                    channelHandlerContext.fireUserEventTriggered(new SslHandshakeCompletionEvent(sSLException));
                }
            }
            if (!this.sslClosePromise.isDone()) {
                if (sSLException == null) {
                    sSLException = new SSLException("SslHandler removed before SSLEngine was closed");
                }
                notifyClosePromise(sSLException);
            }
        } finally {
            ReferenceCountUtil.release(this.engine);
        }
    }

    public Future<Channel> handshakeFuture() {
        return this.handshakePromise;
    }

    public void read(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (!this.handshakePromise.isDone()) {
            setState(4);
        }
        channelHandlerContext.read();
    }

    public Future<Channel> renegotiate(Promise<Channel> promise) {
        ObjectUtil.checkNotNull(promise, "promise");
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext == null) {
            mq5.a();
            return null;
        }
        EventExecutor eventExecutorExecutor = channelHandlerContext.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            renegotiateOnEventLoop(promise);
            return promise;
        }
        eventExecutorExecutor.execute(new SslHandler$6(this, promise));
        return promise;
    }

    public final void setCloseNotifyFlushTimeout(long j, TimeUnit timeUnit) {
        setCloseNotifyFlushTimeoutMillis(timeUnit.toMillis(j));
    }

    public final void setCloseNotifyFlushTimeoutMillis(long j) {
        this.closeNotifyFlushTimeoutMillis = ObjectUtil.checkPositiveOrZero(j, "closeNotifyFlushTimeoutMillis");
    }

    public final void setCloseNotifyReadTimeout(long j, TimeUnit timeUnit) {
        setCloseNotifyReadTimeoutMillis(timeUnit.toMillis(j));
    }

    public final void setCloseNotifyReadTimeoutMillis(long j) {
        this.closeNotifyReadTimeoutMillis = ObjectUtil.checkPositiveOrZero(j, "closeNotifyReadTimeoutMillis");
    }

    @Deprecated
    public void setCloseNotifyTimeout(long j, TimeUnit timeUnit) {
        setCloseNotifyFlushTimeout(j, timeUnit);
    }

    @Deprecated
    public void setCloseNotifyTimeoutMillis(long j) {
        setCloseNotifyFlushTimeoutMillis(j);
    }

    public void setHandshakeTimeout(long j, TimeUnit timeUnit) {
        ObjectUtil.checkNotNull(timeUnit, "unit");
        setHandshakeTimeoutMillis(timeUnit.toMillis(j));
    }

    public void setHandshakeTimeoutMillis(long j) {
        this.handshakeTimeoutMillis = ObjectUtil.checkPositiveOrZero(j, "handshakeTimeoutMillis");
    }

    public final void setWrapDataSize(int i) {
        this.wrapDataSize = i;
    }

    public Future<Channel> sslCloseFuture() {
        return this.sslClosePromise;
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if (!(obj instanceof ByteBuf)) {
            UnsupportedMessageTypeException unsupportedMessageTypeException = new UnsupportedMessageTypeException(obj, (Class<?>[]) new Class[]{ByteBuf.class});
            ReferenceCountUtil.safeRelease(obj);
            channelPromise.setFailure(unsupportedMessageTypeException);
        } else {
            SslHandler$SslHandlerCoalescingBufferQueue sslHandler$SslHandlerCoalescingBufferQueue = this.pendingUnencryptedWrites;
            if (sslHandler$SslHandlerCoalescingBufferQueue != null) {
                sslHandler$SslHandlerCoalescingBufferQueue.add((ByteBuf) obj, channelPromise);
            } else {
                ReferenceCountUtil.safeRelease(obj);
                channelPromise.setFailure(newPendingWritesNullException());
            }
        }
    }

    @Deprecated
    public ChannelFuture close(ChannelPromise channelPromise) {
        return closeOutbound(channelPromise);
    }

    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        closeOutboundAndChannel(channelHandlerContext, channelPromise, false);
    }

    private void executeDelegatedTask(boolean z) {
        executeDelegatedTask(getTaskRunner(z));
    }

    public ChannelFuture closeOutbound() {
        return closeOutbound(this.ctx.newPromise());
    }

    public Future<Channel> renegotiate() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext != null) {
            return renegotiate(channelHandlerContext.executor().newPromise());
        }
        mq5.a();
        return null;
    }

    private void flush(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        SslHandler$SslHandlerCoalescingBufferQueue sslHandler$SslHandlerCoalescingBufferQueue = this.pendingUnencryptedWrites;
        if (sslHandler$SslHandlerCoalescingBufferQueue != null) {
            sslHandler$SslHandlerCoalescingBufferQueue.add(Unpooled.EMPTY_BUFFER, channelPromise);
        } else {
            channelPromise.setFailure(newPendingWritesNullException());
        }
        flush(channelHandlerContext);
    }

    private void setHandshakeFailure(ChannelHandlerContext channelHandlerContext, Throwable th) {
        setHandshakeFailure(channelHandlerContext, th, true, true, false);
    }

    public SslHandler(SSLEngine sSLEngine, boolean z) {
        this(sSLEngine, z, ImmediateExecutor.INSTANCE);
    }

    public SslHandler(SSLEngine sSLEngine, Executor executor) {
        this(sSLEngine, false, executor);
    }

    public SslHandler(SSLEngine sSLEngine) {
        this(sSLEngine, false);
    }

    private SSLEngineResult wrap(ByteBufAllocator byteBufAllocator, SSLEngine sSLEngine, ByteBuf byteBuf, ByteBuf byteBuf2) throws Throwable {
        ByteBuf byteBufDirectBuffer;
        ByteBuffer[] byteBufferArrNioBuffers;
        SSLEngineResult sSLEngineResultWrap;
        try {
            int i = byteBuf.readerIndex();
            int i2 = byteBuf.readableBytes();
            if (!byteBuf.isDirect() && this.engineType.wantsDirectBuffer) {
                byteBufDirectBuffer = byteBufAllocator.directBuffer(i2);
                try {
                    byteBufDirectBuffer.writeBytes(byteBuf, i, i2);
                    byteBufferArrNioBuffers = this.singleBuffer;
                    byteBufferArrNioBuffers[0] = byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), i2);
                } catch (Throwable th) {
                    th = th;
                    this.singleBuffer[0] = null;
                    if (byteBufDirectBuffer != null) {
                        byteBufDirectBuffer.release();
                    }
                    throw th;
                }
            } else {
                if (!(byteBuf instanceof CompositeByteBuf) && byteBuf.nioBufferCount() == 1) {
                    ByteBuffer[] byteBufferArr = this.singleBuffer;
                    byteBufferArr[0] = byteBuf.internalNioBuffer(i, i2);
                    byteBufferArrNioBuffers = byteBufferArr;
                } else {
                    byteBufferArrNioBuffers = byteBuf.nioBuffers();
                }
                byteBufDirectBuffer = null;
            }
            while (true) {
                sSLEngineResultWrap = sSLEngine.wrap(byteBufferArrNioBuffers, byteBuf2.nioBuffer(byteBuf2.writerIndex(), byteBuf2.writableBytes()));
                byteBuf.skipBytes(sSLEngineResultWrap.bytesConsumed());
                byteBuf2.writerIndex(byteBuf2.writerIndex() + sSLEngineResultWrap.bytesProduced());
                if (sSLEngineResultWrap.getStatus() != SSLEngineResult$Status.BUFFER_OVERFLOW) {
                    break;
                }
                byteBuf2.ensureWritable(sSLEngine.getSession().getPacketBufferSize());
            }
            this.singleBuffer[0] = null;
            if (byteBufDirectBuffer != null) {
                byteBufDirectBuffer.release();
            }
            return sSLEngineResultWrap;
        } catch (Throwable th2) {
            th = th2;
            byteBufDirectBuffer = null;
        }
    }
}
