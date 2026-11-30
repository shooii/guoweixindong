package io.netty.channel;

import com.amap.api.fence.GeoFence;
import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bc;
import defpackage.kj5;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.internal.ChannelUtils;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.ResourceLeakHint;
import io.netty.util.concurrent.AbstractEventExecutor;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.OrderedEventExecutor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PromiseNotificationUtil;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
abstract class AbstractChannelHandlerContext implements ChannelHandlerContext, ResourceLeakHint {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ADD_COMPLETE = 2;
    private static final int ADD_PENDING = 1;
    private static final int INIT = 0;
    private static final int REMOVE_COMPLETE = 3;
    private final int executionMask;
    final EventExecutor executor;
    private volatile int handlerState = 0;
    private AbstractChannelHandlerContext$Tasks invokeTasks;
    private final String name;
    volatile AbstractChannelHandlerContext next;
    private final boolean ordered;
    private final DefaultChannelPipeline pipeline;
    volatile AbstractChannelHandlerContext prev;
    private ChannelFuture succeededFuture;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(AbstractChannelHandlerContext.class);
    private static final AtomicIntegerFieldUpdater<AbstractChannelHandlerContext> HANDLER_STATE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(AbstractChannelHandlerContext.class, "handlerState");

    public AbstractChannelHandlerContext(DefaultChannelPipeline defaultChannelPipeline, EventExecutor eventExecutor, String str, Class<? extends ChannelHandler> cls) {
        this.name = (String) ObjectUtil.checkNotNull(str, "name");
        this.pipeline = defaultChannelPipeline;
        this.executor = eventExecutor;
        this.executionMask = ChannelHandlerMask.mask(cls);
        this.ordered = eventExecutor == null || (eventExecutor instanceof OrderedEventExecutor);
    }

    public static /* synthetic */ void access$000(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        abstractChannelHandlerContext.invokeChannelRegistered();
    }

    public static /* synthetic */ void access$100(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        abstractChannelHandlerContext.invokeChannelUnregistered();
    }

    public static /* synthetic */ void access$1000(AbstractChannelHandlerContext abstractChannelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        abstractChannelHandlerContext.invokeConnect(socketAddress, socketAddress2, channelPromise);
    }

    public static /* synthetic */ void access$1100(AbstractChannelHandlerContext abstractChannelHandlerContext, ChannelPromise channelPromise) {
        abstractChannelHandlerContext.invokeDisconnect(channelPromise);
    }

    public static /* synthetic */ void access$1200(AbstractChannelHandlerContext abstractChannelHandlerContext, ChannelPromise channelPromise) {
        abstractChannelHandlerContext.invokeClose(channelPromise);
    }

    public static /* synthetic */ void access$1300(AbstractChannelHandlerContext abstractChannelHandlerContext, ChannelPromise channelPromise) {
        abstractChannelHandlerContext.invokeDeregister(channelPromise);
    }

    public static /* synthetic */ DefaultChannelPipeline access$1700(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        return abstractChannelHandlerContext.pipeline;
    }

    public static /* synthetic */ void access$1900(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        abstractChannelHandlerContext.invokeChannelReadComplete();
    }

    public static /* synthetic */ void access$200(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        abstractChannelHandlerContext.invokeChannelActive();
    }

    public static /* synthetic */ void access$2000(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        abstractChannelHandlerContext.invokeRead();
    }

    public static /* synthetic */ void access$2100(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        abstractChannelHandlerContext.invokeChannelWritabilityChanged();
    }

    public static /* synthetic */ void access$2200(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        abstractChannelHandlerContext.invokeFlush();
    }

    public static /* synthetic */ void access$300(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        abstractChannelHandlerContext.invokeChannelInactive();
    }

    public static /* synthetic */ void access$400(AbstractChannelHandlerContext abstractChannelHandlerContext, Throwable th) {
        abstractChannelHandlerContext.invokeExceptionCaught(th);
    }

    public static /* synthetic */ void access$500(AbstractChannelHandlerContext abstractChannelHandlerContext, Object obj) {
        abstractChannelHandlerContext.invokeUserEventTriggered(obj);
    }

    public static /* synthetic */ void access$600(AbstractChannelHandlerContext abstractChannelHandlerContext, Object obj) {
        abstractChannelHandlerContext.invokeChannelRead(obj);
    }

    public static /* synthetic */ void access$900(AbstractChannelHandlerContext abstractChannelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) {
        abstractChannelHandlerContext.invokeBind(socketAddress, channelPromise);
    }

    private AbstractChannelHandlerContext findContextInbound(int i) {
        EventExecutor eventExecutorExecutor = executor();
        do {
            this = this.next;
        } while (skipContext(this, eventExecutorExecutor, i, 510));
        return this;
    }

    private AbstractChannelHandlerContext findContextOutbound(int i) {
        EventExecutor eventExecutorExecutor = executor();
        do {
            this = this.prev;
        } while (skipContext(this, eventExecutorExecutor, i, 130560));
        return this;
    }

    private void invokeBind(SocketAddress socketAddress, ChannelPromise channelPromise) {
        if (!invokeHandler()) {
            bind(socketAddress, channelPromise);
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.bind(this, socketAddress, channelPromise);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).bind(this, socketAddress, channelPromise);
            } else {
                ((ChannelOutboundHandler) channelHandlerHandler).bind(this, socketAddress, channelPromise);
            }
        } catch (Throwable th) {
            notifyOutboundHandlerException(th, channelPromise);
        }
    }

    private void invokeChannelActive() {
        if (!invokeHandler()) {
            fireChannelActive();
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.channelActive(this);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).channelActive(this);
            } else {
                ((ChannelInboundHandler) channelHandlerHandler).channelActive(this);
            }
        } catch (Throwable th) {
            invokeExceptionCaught(th);
        }
    }

    private void invokeChannelInactive() {
        if (!invokeHandler()) {
            fireChannelInactive();
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.channelInactive(this);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).channelInactive(this);
            } else {
                ((ChannelInboundHandler) channelHandlerHandler).channelInactive(this);
            }
        } catch (Throwable th) {
            invokeExceptionCaught(th);
        }
    }

    private void invokeChannelRead(Object obj) {
        if (!invokeHandler()) {
            fireChannelRead(obj);
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.channelRead(this, obj);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).channelRead(this, obj);
            } else {
                ((ChannelInboundHandler) channelHandlerHandler).channelRead(this, obj);
            }
        } catch (Throwable th) {
            invokeExceptionCaught(th);
        }
    }

    private void invokeChannelReadComplete() {
        if (!invokeHandler()) {
            fireChannelReadComplete();
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.channelReadComplete(this);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).channelReadComplete(this);
            } else {
                ((ChannelInboundHandler) channelHandlerHandler).channelReadComplete(this);
            }
        } catch (Throwable th) {
            invokeExceptionCaught(th);
        }
    }

    private void invokeChannelRegistered() {
        if (!invokeHandler()) {
            fireChannelRegistered();
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.channelRegistered(this);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).channelRegistered(this);
            } else {
                ((ChannelInboundHandler) channelHandlerHandler).channelRegistered(this);
            }
        } catch (Throwable th) {
            invokeExceptionCaught(th);
        }
    }

    private void invokeChannelUnregistered() {
        if (!invokeHandler()) {
            fireChannelUnregistered();
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.channelUnregistered(this);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).channelUnregistered(this);
            } else {
                ((ChannelInboundHandler) channelHandlerHandler).channelUnregistered(this);
            }
        } catch (Throwable th) {
            invokeExceptionCaught(th);
        }
    }

    private void invokeChannelWritabilityChanged() {
        if (!invokeHandler()) {
            fireChannelWritabilityChanged();
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.channelWritabilityChanged(this);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).channelWritabilityChanged(this);
            } else {
                ((ChannelInboundHandler) channelHandlerHandler).channelWritabilityChanged(this);
            }
        } catch (Throwable th) {
            invokeExceptionCaught(th);
        }
    }

    private void invokeClose(ChannelPromise channelPromise) {
        if (!invokeHandler()) {
            close(channelPromise);
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.close(this, channelPromise);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).close(this, channelPromise);
            } else {
                ((ChannelOutboundHandler) channelHandlerHandler).close(this, channelPromise);
            }
        } catch (Throwable th) {
            notifyOutboundHandlerException(th, channelPromise);
        }
    }

    private void invokeConnect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        if (!invokeHandler()) {
            connect(socketAddress, socketAddress2, channelPromise);
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.connect(this, socketAddress, socketAddress2, channelPromise);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).connect(this, socketAddress, socketAddress2, channelPromise);
            } else {
                ((ChannelOutboundHandler) channelHandlerHandler).connect(this, socketAddress, socketAddress2, channelPromise);
            }
        } catch (Throwable th) {
            notifyOutboundHandlerException(th, channelPromise);
        }
    }

    private void invokeDeregister(ChannelPromise channelPromise) {
        if (!invokeHandler()) {
            deregister(channelPromise);
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.deregister(this, channelPromise);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).deregister(this, channelPromise);
            } else {
                ((ChannelOutboundHandler) channelHandlerHandler).deregister(this, channelPromise);
            }
        } catch (Throwable th) {
            notifyOutboundHandlerException(th, channelPromise);
        }
    }

    private void invokeDisconnect(ChannelPromise channelPromise) {
        if (!invokeHandler()) {
            disconnect(channelPromise);
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.disconnect(this, channelPromise);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).disconnect(this, channelPromise);
            } else {
                ((ChannelOutboundHandler) channelHandlerHandler).disconnect(this, channelPromise);
            }
        } catch (Throwable th) {
            notifyOutboundHandlerException(th, channelPromise);
        }
    }

    private void invokeExceptionCaught(Throwable th) {
        if (!invokeHandler()) {
            fireExceptionCaught(th);
            return;
        }
        try {
            handler().exceptionCaught(this, th);
        } catch (Throwable th2) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isDebugEnabled()) {
                internalLogger.debug("An exception {}was thrown by a user handler's exceptionCaught() method while handling the following exception:", ThrowableUtil.stackTraceToString(th2), th);
            } else if (internalLogger.isWarnEnabled()) {
                internalLogger.warn("An exception '{}' [enable DEBUG level for full stacktrace] was thrown by a user handler's exceptionCaught() method while handling the following exception:", th2, th);
            }
        }
    }

    private void invokeFlush() {
        if (invokeHandler()) {
            invokeFlush0();
        } else {
            flush();
        }
    }

    private void invokeFlush0() {
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.flush(this);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).flush(this);
            } else {
                ((ChannelOutboundHandler) channelHandlerHandler).flush(this);
            }
        } catch (Throwable th) {
            invokeExceptionCaught(th);
        }
    }

    private boolean invokeHandler() {
        int i = this.handlerState;
        return i == 2 || (!this.ordered && i == 1);
    }

    private void invokeRead() {
        if (!invokeHandler()) {
            read();
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.read(this);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).read(this);
            } else {
                ((ChannelOutboundHandler) channelHandlerHandler).read(this);
            }
        } catch (Throwable th) {
            invokeExceptionCaught(th);
        }
    }

    private void invokeUserEventTriggered(Object obj) {
        if (!invokeHandler()) {
            fireUserEventTriggered(obj);
            return;
        }
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.userEventTriggered(this, obj);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).userEventTriggered(this, obj);
            } else {
                ((ChannelInboundHandler) channelHandlerHandler).userEventTriggered(this, obj);
            }
        } catch (Throwable th) {
            invokeExceptionCaught(th);
        }
    }

    private void invokeWrite0(Object obj, ChannelPromise channelPromise) {
        try {
            ChannelHandler channelHandlerHandler = handler();
            DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.pipeline.head;
            if (channelHandlerHandler == defaultChannelPipeline$HeadContext) {
                defaultChannelPipeline$HeadContext.write(this, obj, channelPromise);
            } else if (channelHandlerHandler instanceof ChannelDuplexHandler) {
                ((ChannelDuplexHandler) channelHandlerHandler).write(this, obj, channelPromise);
            } else {
                ((ChannelOutboundHandler) channelHandlerHandler).write(this, obj, channelPromise);
            }
        } catch (Throwable th) {
            notifyOutboundHandlerException(th, channelPromise);
        }
    }

    private boolean isNotValidPromise(ChannelPromise channelPromise, boolean z) {
        ObjectUtil.checkNotNull(channelPromise, "promise");
        if (channelPromise.isDone()) {
            if (channelPromise.isCancelled()) {
                return true;
            }
            b.a("promise already done: ", channelPromise);
            return false;
        }
        if (channelPromise.channel() != channel()) {
            kj5.a("promise.channel does not match: %s (expected: %s)", new Object[]{channelPromise.channel(), channel()});
            return false;
        }
        if (channelPromise.getClass() == DefaultChannelPromise.class) {
            return false;
        }
        if (!z && (channelPromise instanceof VoidChannelPromise)) {
            throw new IllegalArgumentException(StringUtil.simpleClassName(VoidChannelPromise.class) + " not allowed for this operation");
        }
        if (!(channelPromise instanceof AbstractChannel$CloseFuture)) {
            return false;
        }
        throw new IllegalArgumentException(StringUtil.simpleClassName(AbstractChannel$CloseFuture.class) + " not allowed in a pipeline");
    }

    private static void notifyOutboundHandlerException(Throwable th, ChannelPromise channelPromise) {
        PromiseNotificationUtil.tryFailure(channelPromise, th, channelPromise instanceof VoidChannelPromise ? null : logger);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean safeExecute(EventExecutor eventExecutor, Runnable runnable, ChannelPromise channelPromise, Object obj, boolean z) {
        if (!z) {
            eventExecutor.execute(runnable);
            return true;
        }
        if (eventExecutor instanceof AbstractEventExecutor) {
            ((AbstractEventExecutor) eventExecutor).lazyExecute(runnable);
            return true;
        }
        eventExecutor.execute(runnable);
        return true;
        if (obj != null) {
            try {
                ReferenceCountUtil.release(obj);
            } finally {
                channelPromise.setFailure(th);
            }
        }
        return false;
    }

    private static boolean skipContext(AbstractChannelHandlerContext abstractChannelHandlerContext, EventExecutor eventExecutor, int i, int i2) {
        if (((i2 | i) & abstractChannelHandlerContext.executionMask) != 0) {
            return abstractChannelHandlerContext.executor() == eventExecutor && (abstractChannelHandlerContext.executionMask & i) == 0;
        }
        return true;
    }

    private void write(Object obj, boolean z, ChannelPromise channelPromise) {
        ObjectUtil.checkNotNull(obj, "msg");
        try {
            if (isNotValidPromise(channelPromise, true)) {
                ReferenceCountUtil.release(obj);
                return;
            }
            AbstractChannelHandlerContext abstractChannelHandlerContextFindContextOutbound = findContextOutbound(z ? 98304 : 32768);
            Object obj2 = this.pipeline.touch(obj, abstractChannelHandlerContextFindContextOutbound);
            EventExecutor eventExecutorExecutor = abstractChannelHandlerContextFindContextOutbound.executor();
            if (eventExecutorExecutor.inEventLoop()) {
                if (z) {
                    abstractChannelHandlerContextFindContextOutbound.invokeWriteAndFlush(obj2, channelPromise);
                    return;
                } else {
                    abstractChannelHandlerContextFindContextOutbound.invokeWrite(obj2, channelPromise);
                    return;
                }
            }
            AbstractChannelHandlerContext$WriteTask abstractChannelHandlerContext$WriteTaskNewInstance = AbstractChannelHandlerContext$WriteTask.newInstance(abstractChannelHandlerContextFindContextOutbound, obj2, channelPromise, z);
            if (safeExecute(eventExecutorExecutor, abstractChannelHandlerContext$WriteTaskNewInstance, channelPromise, obj2, !z)) {
                return;
            }
            abstractChannelHandlerContext$WriteTaskNewInstance.cancel();
        } catch (RuntimeException e) {
            ReferenceCountUtil.release(obj);
            throw e;
        }
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public ByteBufAllocator alloc() {
        return channel().config().getAllocator();
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public <T> Attribute<T> attr(AttributeKey<T> attributeKey) {
        return channel().attr(attributeKey);
    }

    public ChannelFuture bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
        ObjectUtil.checkNotNull(socketAddress, "localAddress");
        if (isNotValidPromise(channelPromise, false)) {
            return channelPromise;
        }
        AbstractChannelHandlerContext abstractChannelHandlerContextFindContextOutbound = findContextOutbound(512);
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContextFindContextOutbound.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContextFindContextOutbound.invokeBind(socketAddress, channelPromise);
            return channelPromise;
        }
        safeExecute(eventExecutorExecutor, new AbstractChannelHandlerContext$8(this, abstractChannelHandlerContextFindContextOutbound, socketAddress, channelPromise), channelPromise, null, false);
        return channelPromise;
    }

    public final void callHandlerAdded() throws Exception {
        if (setAddComplete()) {
            handler().handlerAdded(this);
        }
    }

    public final void callHandlerRemoved() throws Exception {
        try {
            if (this.handlerState == 2) {
                handler().handlerRemoved(this);
            }
        } finally {
            setRemoved();
        }
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public Channel channel() {
        return this.pipeline.channel();
    }

    public ChannelFuture close(ChannelPromise channelPromise) {
        if (isNotValidPromise(channelPromise, false)) {
            return channelPromise;
        }
        AbstractChannelHandlerContext abstractChannelHandlerContextFindContextOutbound = findContextOutbound(ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD);
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContextFindContextOutbound.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContextFindContextOutbound.invokeClose(channelPromise);
            return channelPromise;
        }
        safeExecute(eventExecutorExecutor, new AbstractChannelHandlerContext$11(this, abstractChannelHandlerContextFindContextOutbound, channelPromise), channelPromise, null, false);
        return channelPromise;
    }

    public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        ObjectUtil.checkNotNull(socketAddress, "remoteAddress");
        if (isNotValidPromise(channelPromise, false)) {
            return channelPromise;
        }
        AbstractChannelHandlerContext abstractChannelHandlerContextFindContextOutbound = findContextOutbound(Encrypter.BUFFER_SIZE);
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContextFindContextOutbound.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContextFindContextOutbound.invokeConnect(socketAddress, socketAddress2, channelPromise);
            return channelPromise;
        }
        safeExecute(eventExecutorExecutor, new AbstractChannelHandlerContext$9(this, abstractChannelHandlerContextFindContextOutbound, socketAddress, socketAddress2, channelPromise), channelPromise, null, false);
        return channelPromise;
    }

    public ChannelFuture deregister(ChannelPromise channelPromise) {
        if (isNotValidPromise(channelPromise, false)) {
            return channelPromise;
        }
        AbstractChannelHandlerContext abstractChannelHandlerContextFindContextOutbound = findContextOutbound(8192);
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContextFindContextOutbound.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContextFindContextOutbound.invokeDeregister(channelPromise);
            return channelPromise;
        }
        safeExecute(eventExecutorExecutor, new AbstractChannelHandlerContext$12(this, abstractChannelHandlerContextFindContextOutbound, channelPromise), channelPromise, null, false);
        return channelPromise;
    }

    public ChannelFuture disconnect(ChannelPromise channelPromise) {
        if (!channel().metadata().hasDisconnect()) {
            return close(channelPromise);
        }
        if (isNotValidPromise(channelPromise, false)) {
            return channelPromise;
        }
        AbstractChannelHandlerContext abstractChannelHandlerContextFindContextOutbound = findContextOutbound(2048);
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContextFindContextOutbound.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContextFindContextOutbound.invokeDisconnect(channelPromise);
            return channelPromise;
        }
        safeExecute(eventExecutorExecutor, new AbstractChannelHandlerContext$10(this, abstractChannelHandlerContextFindContextOutbound, channelPromise), channelPromise, null, false);
        return channelPromise;
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public EventExecutor executor() {
        EventExecutor eventExecutor = this.executor;
        return eventExecutor == null ? channel().eventLoop() : eventExecutor;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelActive() {
        invokeChannelActive(findContextInbound(8));
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelInactive() {
        invokeChannelInactive(findContextInbound(16));
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelRead(Object obj) {
        invokeChannelRead(findContextInbound(32), obj);
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelReadComplete() {
        invokeChannelReadComplete(findContextInbound(64));
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelRegistered() {
        invokeChannelRegistered(findContextInbound(2));
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelUnregistered() {
        invokeChannelUnregistered(findContextInbound(4));
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireChannelWritabilityChanged() {
        invokeChannelWritabilityChanged(findContextInbound(bc.e));
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireExceptionCaught(Throwable th) {
        invokeExceptionCaught(findContextInbound(1), th);
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext, io.netty.channel.ChannelInboundInvoker
    public ChannelHandlerContext fireUserEventTriggered(Object obj) {
        invokeUserEventTriggered(findContextInbound(bc.d), obj);
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public ChannelHandlerContext flush() {
        AbstractChannelHandlerContext abstractChannelHandlerContextFindContextOutbound = findContextOutbound(65536);
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContextFindContextOutbound.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContextFindContextOutbound.invokeFlush();
            return this;
        }
        AbstractChannelHandlerContext$Tasks abstractChannelHandlerContext$Tasks = abstractChannelHandlerContextFindContextOutbound.invokeTasks;
        if (abstractChannelHandlerContext$Tasks == null) {
            abstractChannelHandlerContext$Tasks = new AbstractChannelHandlerContext$Tasks(abstractChannelHandlerContextFindContextOutbound);
            abstractChannelHandlerContextFindContextOutbound.invokeTasks = abstractChannelHandlerContext$Tasks;
        }
        safeExecute(eventExecutorExecutor, AbstractChannelHandlerContext$Tasks.access$1500(abstractChannelHandlerContext$Tasks), channel().voidPromise(), null, false);
        return this;
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public <T> boolean hasAttr(AttributeKey<T> attributeKey) {
        return channel().hasAttr(attributeKey);
    }

    public void invokeWrite(Object obj, ChannelPromise channelPromise) {
        if (invokeHandler()) {
            invokeWrite0(obj, channelPromise);
        } else {
            write(obj, channelPromise);
        }
    }

    public void invokeWriteAndFlush(Object obj, ChannelPromise channelPromise) {
        if (!invokeHandler()) {
            writeAndFlush(obj, channelPromise);
        } else {
            invokeWrite0(obj, channelPromise);
            invokeFlush0();
        }
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public boolean isRemoved() {
        return this.handlerState == 3;
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public String name() {
        return this.name;
    }

    public ChannelFuture newFailedFuture(Throwable th) {
        return new FailedChannelFuture(channel(), executor(), th);
    }

    public ChannelProgressivePromise newProgressivePromise() {
        return new DefaultChannelProgressivePromise(channel(), executor());
    }

    public ChannelPromise newPromise() {
        return new DefaultChannelPromise(channel(), executor());
    }

    public ChannelFuture newSucceededFuture() {
        ChannelFuture channelFuture = this.succeededFuture;
        if (channelFuture != null) {
            return channelFuture;
        }
        CompleteChannelFuture succeededChannelFuture = new SucceededChannelFuture(channel(), executor());
        this.succeededFuture = succeededChannelFuture;
        return succeededChannelFuture;
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public ChannelPipeline pipeline() {
        return this.pipeline;
    }

    @Override // io.netty.channel.ChannelHandlerContext
    public ChannelHandlerContext read() {
        AbstractChannelHandlerContext abstractChannelHandlerContextFindContextOutbound = findContextOutbound(16384);
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContextFindContextOutbound.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContextFindContextOutbound.invokeRead();
            return this;
        }
        AbstractChannelHandlerContext$Tasks abstractChannelHandlerContext$Tasks = abstractChannelHandlerContextFindContextOutbound.invokeTasks;
        if (abstractChannelHandlerContext$Tasks == null) {
            abstractChannelHandlerContext$Tasks = new AbstractChannelHandlerContext$Tasks(abstractChannelHandlerContextFindContextOutbound);
            abstractChannelHandlerContextFindContextOutbound.invokeTasks = abstractChannelHandlerContext$Tasks;
        }
        eventExecutorExecutor.execute(AbstractChannelHandlerContext$Tasks.access$1400(abstractChannelHandlerContext$Tasks));
        return this;
    }

    public final boolean setAddComplete() {
        int i;
        do {
            i = this.handlerState;
            if (i == 3) {
                return false;
            }
        } while (!HANDLER_STATE_UPDATER.compareAndSet(this, i, 2));
        return true;
    }

    public final void setAddPending() {
        HANDLER_STATE_UPDATER.compareAndSet(this, 0, 1);
    }

    public final void setRemoved() {
        this.handlerState = 3;
    }

    public String toHintString() {
        return "'" + this.name + "' will handle the message from this point.";
    }

    public String toString() {
        return StringUtil.simpleClassName(ChannelHandlerContext.class) + '(' + this.name + ", " + channel() + ')';
    }

    public ChannelPromise voidPromise() {
        return channel().voidPromise();
    }

    public ChannelFuture writeAndFlush(Object obj) {
        return writeAndFlush(obj, newPromise());
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelRegistered() {
        return fireChannelRegistered();
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelUnregistered() {
        return fireChannelUnregistered();
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireExceptionCaught(Throwable th) {
        return fireExceptionCaught(th);
    }

    public ChannelFuture writeAndFlush(Object obj, ChannelPromise channelPromise) {
        write(obj, true, channelPromise);
        return channelPromise;
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelActive() {
        return fireChannelActive();
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelInactive() {
        return fireChannelInactive();
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelRead(Object obj) {
        return fireChannelRead(obj);
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelReadComplete() {
        return fireChannelReadComplete();
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelWritabilityChanged() {
        return fireChannelWritabilityChanged();
    }

    @Override // io.netty.channel.ChannelInboundInvoker
    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireUserEventTriggered(Object obj) {
        return fireUserEventTriggered(obj);
    }

    public ChannelFuture close() {
        return close(newPromise());
    }

    public ChannelFuture deregister() {
        return deregister(newPromise());
    }

    /* JADX INFO: renamed from: read, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ChannelOutboundInvoker m96read() {
        return read();
    }

    public ChannelFuture bind(SocketAddress socketAddress) {
        return bind(socketAddress, newPromise());
    }

    public static void invokeChannelActive(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContext.invokeChannelActive();
        } else {
            eventExecutorExecutor.execute(new AbstractChannelHandlerContext$3(abstractChannelHandlerContext));
        }
    }

    public static void invokeChannelInactive(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContext.invokeChannelInactive();
        } else {
            eventExecutorExecutor.execute(new AbstractChannelHandlerContext$4(abstractChannelHandlerContext));
        }
    }

    public static void invokeChannelRead(AbstractChannelHandlerContext abstractChannelHandlerContext, Object obj) {
        Object obj2 = abstractChannelHandlerContext.pipeline.touch(ObjectUtil.checkNotNull(obj, "msg"), abstractChannelHandlerContext);
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContext.invokeChannelRead(obj2);
        } else {
            eventExecutorExecutor.execute(new AbstractChannelHandlerContext$7(abstractChannelHandlerContext, obj2));
        }
    }

    public static void invokeChannelReadComplete(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContext.invokeChannelReadComplete();
            return;
        }
        AbstractChannelHandlerContext$Tasks abstractChannelHandlerContext$Tasks = abstractChannelHandlerContext.invokeTasks;
        if (abstractChannelHandlerContext$Tasks == null) {
            abstractChannelHandlerContext$Tasks = new AbstractChannelHandlerContext$Tasks(abstractChannelHandlerContext);
            abstractChannelHandlerContext.invokeTasks = abstractChannelHandlerContext$Tasks;
        }
        eventExecutorExecutor.execute(AbstractChannelHandlerContext$Tasks.access$700(abstractChannelHandlerContext$Tasks));
    }

    public static void invokeChannelRegistered(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContext.invokeChannelRegistered();
        } else {
            eventExecutorExecutor.execute(new AbstractChannelHandlerContext$1(abstractChannelHandlerContext));
        }
    }

    public static void invokeChannelUnregistered(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContext.invokeChannelUnregistered();
        } else {
            eventExecutorExecutor.execute(new AbstractChannelHandlerContext$2(abstractChannelHandlerContext));
        }
    }

    public static void invokeChannelWritabilityChanged(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContext.invokeChannelWritabilityChanged();
            return;
        }
        AbstractChannelHandlerContext$Tasks abstractChannelHandlerContext$Tasks = abstractChannelHandlerContext.invokeTasks;
        if (abstractChannelHandlerContext$Tasks == null) {
            abstractChannelHandlerContext$Tasks = new AbstractChannelHandlerContext$Tasks(abstractChannelHandlerContext);
            abstractChannelHandlerContext.invokeTasks = abstractChannelHandlerContext$Tasks;
        }
        eventExecutorExecutor.execute(AbstractChannelHandlerContext$Tasks.access$800(abstractChannelHandlerContext$Tasks));
    }

    public static void invokeUserEventTriggered(AbstractChannelHandlerContext abstractChannelHandlerContext, Object obj) {
        ObjectUtil.checkNotNull(obj, GeoFence.BUNDLE_KEY_FENCESTATUS);
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContext.invokeUserEventTriggered(obj);
        } else {
            eventExecutorExecutor.execute(new AbstractChannelHandlerContext$6(abstractChannelHandlerContext, obj));
        }
    }

    public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2) {
        return connect(socketAddress, socketAddress2, newPromise());
    }

    public ChannelFuture connect(SocketAddress socketAddress, ChannelPromise channelPromise) {
        return connect(socketAddress, null, channelPromise);
    }

    public static void invokeExceptionCaught(AbstractChannelHandlerContext abstractChannelHandlerContext, Throwable th) {
        ObjectUtil.checkNotNull(th, "cause");
        EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
        if (eventExecutorExecutor.inEventLoop()) {
            abstractChannelHandlerContext.invokeExceptionCaught(th);
            return;
        }
        try {
            eventExecutorExecutor.execute(new AbstractChannelHandlerContext$5(abstractChannelHandlerContext, th));
        } catch (Throwable th2) {
            InternalLogger internalLogger = logger;
            if (internalLogger.isWarnEnabled()) {
                internalLogger.warn("Failed to submit an exceptionCaught() event.", th2);
                internalLogger.warn("The exceptionCaught() event that was failed to submit was:", th);
            }
        }
    }

    public ChannelFuture connect(SocketAddress socketAddress) {
        return connect(socketAddress, newPromise());
    }

    /* JADX INFO: renamed from: flush, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ChannelOutboundInvoker m95flush() {
        return flush();
    }

    public ChannelFuture disconnect() {
        return disconnect(newPromise());
    }

    public ChannelFuture write(Object obj, ChannelPromise channelPromise) {
        write(obj, false, channelPromise);
        return channelPromise;
    }

    public ChannelFuture write(Object obj) {
        return write(obj, newPromise());
    }
}
