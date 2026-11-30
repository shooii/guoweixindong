package io.netty.channel;

import io.netty.util.ReferenceCountUtil;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DefaultChannelPipeline implements ChannelPipeline {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Channel channel;
    private Map<EventExecutorGroup, EventExecutor> childExecutors;
    private volatile MessageSizeEstimator$Handle estimatorHandle;
    final DefaultChannelPipeline$HeadContext head;
    private DefaultChannelPipeline$PendingHandlerCallback pendingHandlerCallbackHead;
    private boolean registered;
    private final ChannelFuture succeededFuture;
    final DefaultChannelPipeline$TailContext tail;
    private final VoidChannelPromise voidPromise;
    static final InternalLogger logger = InternalLoggerFactory.getInstance(DefaultChannelPipeline.class);
    private static final String HEAD_NAME = generateName0(DefaultChannelPipeline$HeadContext.class);
    private static final String TAIL_NAME = generateName0(DefaultChannelPipeline$TailContext.class);
    private static final FastThreadLocal<Map<Class<?>, String>> nameCaches = new DefaultChannelPipeline$1();
    private static final AtomicReferenceFieldUpdater<DefaultChannelPipeline, MessageSizeEstimator$Handle> ESTIMATOR = AtomicReferenceFieldUpdater.newUpdater(DefaultChannelPipeline.class, MessageSizeEstimator$Handle.class, "estimatorHandle");
    private final boolean touch = ResourceLeakDetector.isEnabled();
    private boolean firstRegistration = true;

    public DefaultChannelPipeline(Channel channel) {
        this.channel = (Channel) ObjectUtil.checkNotNull(channel, "channel");
        this.succeededFuture = new SucceededChannelFuture(channel, null);
        this.voidPromise = new VoidChannelPromise(channel, true);
        DefaultChannelPipeline$TailContext defaultChannelPipeline$TailContext = new DefaultChannelPipeline$TailContext(this, this);
        this.tail = defaultChannelPipeline$TailContext;
        DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = new DefaultChannelPipeline$HeadContext(this, this);
        this.head = defaultChannelPipeline$HeadContext;
        defaultChannelPipeline$HeadContext.next = defaultChannelPipeline$TailContext;
        defaultChannelPipeline$TailContext.prev = defaultChannelPipeline$HeadContext;
    }

    public static /* synthetic */ void access$000(DefaultChannelPipeline defaultChannelPipeline, AbstractChannelHandlerContext abstractChannelHandlerContext) {
        defaultChannelPipeline.callHandlerRemoved0(abstractChannelHandlerContext);
    }

    public static /* synthetic */ void access$100(DefaultChannelPipeline defaultChannelPipeline, AbstractChannelHandlerContext abstractChannelHandlerContext) {
        defaultChannelPipeline.callHandlerAdded0(abstractChannelHandlerContext);
    }

    public static /* synthetic */ void access$200(DefaultChannelPipeline defaultChannelPipeline, AbstractChannelHandlerContext abstractChannelHandlerContext, boolean z) {
        defaultChannelPipeline.destroyUp(abstractChannelHandlerContext, z);
    }

    public static /* synthetic */ void access$300(DefaultChannelPipeline defaultChannelPipeline, Thread thread, AbstractChannelHandlerContext abstractChannelHandlerContext, boolean z) {
        defaultChannelPipeline.destroyDown(thread, abstractChannelHandlerContext, z);
    }

    public static /* synthetic */ String access$400() {
        return TAIL_NAME;
    }

    public static /* synthetic */ String access$500() {
        return HEAD_NAME;
    }

    public static /* synthetic */ Channel access$600(DefaultChannelPipeline defaultChannelPipeline) {
        return defaultChannelPipeline.channel;
    }

    public static /* synthetic */ void access$700(DefaultChannelPipeline defaultChannelPipeline) {
        defaultChannelPipeline.destroy();
    }

    public static /* synthetic */ void access$800(DefaultChannelPipeline defaultChannelPipeline, AbstractChannelHandlerContext abstractChannelHandlerContext) {
        defaultChannelPipeline.atomicRemoveFromHandlerList(abstractChannelHandlerContext);
    }

    private static void addAfter0(AbstractChannelHandlerContext abstractChannelHandlerContext, AbstractChannelHandlerContext abstractChannelHandlerContext2) {
        abstractChannelHandlerContext2.prev = abstractChannelHandlerContext;
        abstractChannelHandlerContext2.next = abstractChannelHandlerContext.next;
        abstractChannelHandlerContext.next.prev = abstractChannelHandlerContext2;
        abstractChannelHandlerContext.next = abstractChannelHandlerContext2;
    }

    private static void addBefore0(AbstractChannelHandlerContext abstractChannelHandlerContext, AbstractChannelHandlerContext abstractChannelHandlerContext2) {
        abstractChannelHandlerContext2.prev = abstractChannelHandlerContext.prev;
        abstractChannelHandlerContext2.next = abstractChannelHandlerContext;
        abstractChannelHandlerContext.prev.next = abstractChannelHandlerContext2;
        abstractChannelHandlerContext.prev = abstractChannelHandlerContext2;
    }

    private void addFirst0(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        AbstractChannelHandlerContext abstractChannelHandlerContext2 = this.head.next;
        abstractChannelHandlerContext.prev = this.head;
        abstractChannelHandlerContext.next = abstractChannelHandlerContext2;
        this.head.next = abstractChannelHandlerContext;
        abstractChannelHandlerContext2.prev = abstractChannelHandlerContext;
    }

    private void addLast0(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        AbstractChannelHandlerContext abstractChannelHandlerContext2 = this.tail.prev;
        abstractChannelHandlerContext.prev = abstractChannelHandlerContext2;
        abstractChannelHandlerContext.next = this.tail;
        abstractChannelHandlerContext2.next = abstractChannelHandlerContext;
        this.tail.prev = abstractChannelHandlerContext;
    }

    private synchronized void atomicRemoveFromHandlerList(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        AbstractChannelHandlerContext abstractChannelHandlerContext2 = abstractChannelHandlerContext.prev;
        AbstractChannelHandlerContext abstractChannelHandlerContext3 = abstractChannelHandlerContext.next;
        abstractChannelHandlerContext2.next = abstractChannelHandlerContext3;
        abstractChannelHandlerContext3.prev = abstractChannelHandlerContext2;
    }

    private void callHandlerAdded0(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        try {
            abstractChannelHandlerContext.callHandlerAdded();
        } catch (Throwable th) {
            try {
                atomicRemoveFromHandlerList(abstractChannelHandlerContext);
                abstractChannelHandlerContext.callHandlerRemoved();
                m116fireExceptionCaught((Throwable) new ChannelPipelineException(abstractChannelHandlerContext.handler().getClass().getName().concat(".handlerAdded() has thrown an exception; removed."), th));
            } catch (Throwable th2) {
                InternalLogger internalLogger = logger;
                if (internalLogger.isWarnEnabled()) {
                    internalLogger.warn("Failed to remove a handler: " + abstractChannelHandlerContext.name(), th2);
                }
                m116fireExceptionCaught((Throwable) new ChannelPipelineException(abstractChannelHandlerContext.handler().getClass().getName().concat(".handlerAdded() has thrown an exception; also failed to remove."), th));
            }
        }
    }

    private void callHandlerAddedForAllHandlers() {
        DefaultChannelPipeline$PendingHandlerCallback defaultChannelPipeline$PendingHandlerCallback;
        synchronized (this) {
            this.registered = true;
            this.pendingHandlerCallbackHead = null;
        }
        for (defaultChannelPipeline$PendingHandlerCallback = this.pendingHandlerCallbackHead; defaultChannelPipeline$PendingHandlerCallback != null; defaultChannelPipeline$PendingHandlerCallback = defaultChannelPipeline$PendingHandlerCallback.next) {
            defaultChannelPipeline$PendingHandlerCallback.execute();
        }
    }

    private void callHandlerAddedInEventLoop(AbstractChannelHandlerContext abstractChannelHandlerContext, EventExecutor eventExecutor) {
        abstractChannelHandlerContext.setAddPending();
        eventExecutor.execute(new DefaultChannelPipeline$6(this, abstractChannelHandlerContext));
    }

    private void callHandlerCallbackLater(AbstractChannelHandlerContext abstractChannelHandlerContext, boolean z) {
        DefaultChannelPipeline$PendingHandlerCallback defaultChannelPipeline$PendingHandlerAddedTask = z ? new DefaultChannelPipeline$PendingHandlerAddedTask(this, abstractChannelHandlerContext) : new DefaultChannelPipeline$PendingHandlerRemovedTask(this, abstractChannelHandlerContext);
        DefaultChannelPipeline$PendingHandlerCallback defaultChannelPipeline$PendingHandlerCallback = this.pendingHandlerCallbackHead;
        if (defaultChannelPipeline$PendingHandlerCallback == null) {
            this.pendingHandlerCallbackHead = defaultChannelPipeline$PendingHandlerAddedTask;
            return;
        }
        while (true) {
            DefaultChannelPipeline$PendingHandlerCallback defaultChannelPipeline$PendingHandlerCallback2 = defaultChannelPipeline$PendingHandlerCallback.next;
            if (defaultChannelPipeline$PendingHandlerCallback2 == null) {
                defaultChannelPipeline$PendingHandlerCallback.next = defaultChannelPipeline$PendingHandlerAddedTask;
                return;
            }
            defaultChannelPipeline$PendingHandlerCallback = defaultChannelPipeline$PendingHandlerCallback2;
        }
    }

    private void callHandlerRemoved0(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        try {
            abstractChannelHandlerContext.callHandlerRemoved();
        } catch (Throwable th) {
            m116fireExceptionCaught((Throwable) new ChannelPipelineException(abstractChannelHandlerContext.handler().getClass().getName().concat(".handlerRemoved() has thrown an exception."), th));
        }
    }

    private void checkDuplicateName(String str) {
        if (context0(str) == null) {
            return;
        }
        b.a("Duplicate handler name: ", str);
    }

    private static void checkMultiplicity(ChannelHandler channelHandler) {
        if (channelHandler instanceof ChannelHandlerAdapter) {
            ChannelHandlerAdapter channelHandlerAdapter = (ChannelHandlerAdapter) channelHandler;
            if (!channelHandlerAdapter.isSharable() && channelHandlerAdapter.added) {
                throw new ChannelPipelineException(channelHandlerAdapter.getClass().getName().concat(" is not a @Sharable handler, so can't be added or removed multiple times."));
            }
            channelHandlerAdapter.added = true;
        }
    }

    private EventExecutor childExecutor(EventExecutorGroup eventExecutorGroup) {
        if (eventExecutorGroup == null) {
            return null;
        }
        Boolean bool = (Boolean) this.channel.config().getOption(ChannelOption.SINGLE_EVENTEXECUTOR_PER_GROUP);
        if (bool != null && !bool.booleanValue()) {
            return eventExecutorGroup.next();
        }
        Map identityHashMap = this.childExecutors;
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap(4);
            this.childExecutors = identityHashMap;
        }
        EventExecutor eventExecutor = (EventExecutor) identityHashMap.get(eventExecutorGroup);
        if (eventExecutor != null) {
            return eventExecutor;
        }
        EventExecutor next = eventExecutorGroup.next();
        identityHashMap.put(eventExecutorGroup, next);
        return next;
    }

    private AbstractChannelHandlerContext context0(String str) {
        for (AbstractChannelHandlerContext abstractChannelHandlerContext = this.head.next; abstractChannelHandlerContext != this.tail; abstractChannelHandlerContext = abstractChannelHandlerContext.next) {
            if (abstractChannelHandlerContext.name().equals(str)) {
                return abstractChannelHandlerContext;
            }
        }
        return null;
    }

    private synchronized void destroy() {
        destroyUp(this.head.next, false);
    }

    private void destroyDown(Thread thread, AbstractChannelHandlerContext abstractChannelHandlerContext, boolean z) {
        DefaultChannelPipeline$HeadContext defaultChannelPipeline$HeadContext = this.head;
        while (abstractChannelHandlerContext != defaultChannelPipeline$HeadContext) {
            EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
            if (!z && !eventExecutorExecutor.inEventLoop(thread)) {
                eventExecutorExecutor.execute(new DefaultChannelPipeline$5(this, abstractChannelHandlerContext));
                return;
            }
            atomicRemoveFromHandlerList(abstractChannelHandlerContext);
            callHandlerRemoved0(abstractChannelHandlerContext);
            abstractChannelHandlerContext = abstractChannelHandlerContext.prev;
            z = false;
        }
    }

    private void destroyUp(AbstractChannelHandlerContext abstractChannelHandlerContext, boolean z) {
        Thread threadCurrentThread = Thread.currentThread();
        DefaultChannelPipeline$TailContext defaultChannelPipeline$TailContext = this.tail;
        while (abstractChannelHandlerContext != defaultChannelPipeline$TailContext) {
            EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
            if (!z && !eventExecutorExecutor.inEventLoop(threadCurrentThread)) {
                eventExecutorExecutor.execute(new DefaultChannelPipeline$4(this, abstractChannelHandlerContext));
                return;
            } else {
                abstractChannelHandlerContext = abstractChannelHandlerContext.next;
                z = false;
            }
        }
        destroyDown(threadCurrentThread, defaultChannelPipeline$TailContext.prev, z);
    }

    private String filterName(String str, ChannelHandler channelHandler) {
        if (str == null) {
            return generateName(channelHandler);
        }
        checkDuplicateName(str);
        return str;
    }

    private String generateName(ChannelHandler channelHandler) {
        Map map = (Map) nameCaches.get();
        Class<?> cls = channelHandler.getClass();
        String strGenerateName0 = (String) map.get(cls);
        if (strGenerateName0 == null) {
            strGenerateName0 = generateName0(cls);
            map.put(cls, strGenerateName0);
        }
        if (context0(strGenerateName0) == null) {
            return strGenerateName0;
        }
        int i = 1;
        String strSubstring = strGenerateName0.substring(0, strGenerateName0.length() - 1);
        while (true) {
            String str = strSubstring + i;
            if (context0(str) == null) {
                return str;
            }
            i++;
        }
    }

    private static String generateName0(Class<?> cls) {
        return StringUtil.simpleClassName(cls) + "#0";
    }

    private AbstractChannelHandlerContext getContextOrDie(ChannelHandler channelHandler) {
        AbstractChannelHandlerContext abstractChannelHandlerContext = (AbstractChannelHandlerContext) context(channelHandler);
        if (abstractChannelHandlerContext != null) {
            return abstractChannelHandlerContext;
        }
        throw new NoSuchElementException(channelHandler.getClass().getName());
    }

    private AbstractChannelHandlerContext newContext(EventExecutorGroup eventExecutorGroup, String str, ChannelHandler channelHandler) {
        return new DefaultChannelHandlerContext(this, childExecutor(eventExecutorGroup), str, channelHandler);
    }

    private AbstractChannelHandlerContext remove(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        synchronized (this) {
            try {
                atomicRemoveFromHandlerList(abstractChannelHandlerContext);
                if (!this.registered) {
                    callHandlerCallbackLater(abstractChannelHandlerContext, false);
                    return abstractChannelHandlerContext;
                }
                EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
                if (eventExecutorExecutor.inEventLoop()) {
                    callHandlerRemoved0(abstractChannelHandlerContext);
                    return abstractChannelHandlerContext;
                }
                eventExecutorExecutor.execute(new DefaultChannelPipeline$2(this, abstractChannelHandlerContext));
                return abstractChannelHandlerContext;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private <T extends ChannelHandler> T removeIfExists(ChannelHandlerContext channelHandlerContext) {
        if (channelHandlerContext == null) {
            return null;
        }
        return (T) remove((AbstractChannelHandlerContext) channelHandlerContext).handler();
    }

    private ChannelHandler replace(AbstractChannelHandlerContext abstractChannelHandlerContext, String str, ChannelHandler channelHandler) {
        synchronized (this) {
            try {
                checkMultiplicity(channelHandler);
                if (str == null) {
                    str = generateName(channelHandler);
                } else if (!abstractChannelHandlerContext.name().equals(str)) {
                    checkDuplicateName(str);
                }
                AbstractChannelHandlerContext abstractChannelHandlerContextNewContext = newContext(abstractChannelHandlerContext.executor, str, channelHandler);
                replace0(abstractChannelHandlerContext, abstractChannelHandlerContextNewContext);
                if (!this.registered) {
                    callHandlerCallbackLater(abstractChannelHandlerContextNewContext, true);
                    callHandlerCallbackLater(abstractChannelHandlerContext, false);
                    return abstractChannelHandlerContext.handler();
                }
                EventExecutor eventExecutorExecutor = abstractChannelHandlerContext.executor();
                if (eventExecutorExecutor.inEventLoop()) {
                    callHandlerAdded0(abstractChannelHandlerContextNewContext);
                    callHandlerRemoved0(abstractChannelHandlerContext);
                    return abstractChannelHandlerContext.handler();
                }
                eventExecutorExecutor.execute(new DefaultChannelPipeline$3(this, abstractChannelHandlerContextNewContext, abstractChannelHandlerContext));
                return abstractChannelHandlerContext.handler();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void replace0(AbstractChannelHandlerContext abstractChannelHandlerContext, AbstractChannelHandlerContext abstractChannelHandlerContext2) {
        AbstractChannelHandlerContext abstractChannelHandlerContext3 = abstractChannelHandlerContext.prev;
        AbstractChannelHandlerContext abstractChannelHandlerContext4 = abstractChannelHandlerContext.next;
        abstractChannelHandlerContext2.prev = abstractChannelHandlerContext3;
        abstractChannelHandlerContext2.next = abstractChannelHandlerContext4;
        abstractChannelHandlerContext3.next = abstractChannelHandlerContext2;
        abstractChannelHandlerContext4.prev = abstractChannelHandlerContext2;
        abstractChannelHandlerContext.prev = abstractChannelHandlerContext2;
        abstractChannelHandlerContext.next = abstractChannelHandlerContext2;
    }

    public final ChannelPipeline addAfter(EventExecutorGroup eventExecutorGroup, String str, String str2, ChannelHandler channelHandler) {
        synchronized (this) {
            try {
                checkMultiplicity(channelHandler);
                String strFilterName = filterName(str2, channelHandler);
                AbstractChannelHandlerContext contextOrDie = getContextOrDie(str);
                AbstractChannelHandlerContext abstractChannelHandlerContextNewContext = newContext(eventExecutorGroup, strFilterName, channelHandler);
                addAfter0(contextOrDie, abstractChannelHandlerContextNewContext);
                if (!this.registered) {
                    abstractChannelHandlerContextNewContext.setAddPending();
                    callHandlerCallbackLater(abstractChannelHandlerContextNewContext, true);
                    return this;
                }
                EventExecutor eventExecutorExecutor = abstractChannelHandlerContextNewContext.executor();
                if (eventExecutorExecutor.inEventLoop()) {
                    callHandlerAdded0(abstractChannelHandlerContextNewContext);
                    return this;
                }
                callHandlerAddedInEventLoop(abstractChannelHandlerContextNewContext, eventExecutorExecutor);
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ChannelPipeline addBefore(EventExecutorGroup eventExecutorGroup, String str, String str2, ChannelHandler channelHandler) {
        synchronized (this) {
            try {
                checkMultiplicity(channelHandler);
                String strFilterName = filterName(str2, channelHandler);
                AbstractChannelHandlerContext contextOrDie = getContextOrDie(str);
                AbstractChannelHandlerContext abstractChannelHandlerContextNewContext = newContext(eventExecutorGroup, strFilterName, channelHandler);
                addBefore0(contextOrDie, abstractChannelHandlerContextNewContext);
                if (!this.registered) {
                    abstractChannelHandlerContextNewContext.setAddPending();
                    callHandlerCallbackLater(abstractChannelHandlerContextNewContext, true);
                    return this;
                }
                EventExecutor eventExecutorExecutor = abstractChannelHandlerContextNewContext.executor();
                if (eventExecutorExecutor.inEventLoop()) {
                    callHandlerAdded0(abstractChannelHandlerContextNewContext);
                    return this;
                }
                callHandlerAddedInEventLoop(abstractChannelHandlerContextNewContext, eventExecutorExecutor);
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ChannelPipeline addFirst(EventExecutorGroup eventExecutorGroup, String str, ChannelHandler channelHandler) {
        synchronized (this) {
            try {
                checkMultiplicity(channelHandler);
                AbstractChannelHandlerContext abstractChannelHandlerContextNewContext = newContext(eventExecutorGroup, filterName(str, channelHandler), channelHandler);
                addFirst0(abstractChannelHandlerContextNewContext);
                if (!this.registered) {
                    abstractChannelHandlerContextNewContext.setAddPending();
                    callHandlerCallbackLater(abstractChannelHandlerContextNewContext, true);
                    return this;
                }
                EventExecutor eventExecutorExecutor = abstractChannelHandlerContextNewContext.executor();
                if (eventExecutorExecutor.inEventLoop()) {
                    callHandlerAdded0(abstractChannelHandlerContextNewContext);
                    return this;
                }
                callHandlerAddedInEventLoop(abstractChannelHandlerContextNewContext, eventExecutorExecutor);
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ChannelPipeline addLast(EventExecutorGroup eventExecutorGroup, String str, ChannelHandler channelHandler) {
        synchronized (this) {
            try {
                checkMultiplicity(channelHandler);
                AbstractChannelHandlerContext abstractChannelHandlerContextNewContext = newContext(eventExecutorGroup, filterName(str, channelHandler), channelHandler);
                addLast0(abstractChannelHandlerContextNewContext);
                if (!this.registered) {
                    abstractChannelHandlerContextNewContext.setAddPending();
                    callHandlerCallbackLater(abstractChannelHandlerContextNewContext, true);
                    return this;
                }
                EventExecutor eventExecutorExecutor = abstractChannelHandlerContextNewContext.executor();
                if (eventExecutorExecutor.inEventLoop()) {
                    callHandlerAdded0(abstractChannelHandlerContextNewContext);
                    return this;
                }
                callHandlerAddedInEventLoop(abstractChannelHandlerContextNewContext, eventExecutorExecutor);
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final ChannelFuture bind(SocketAddress socketAddress) {
        return this.tail.bind(socketAddress);
    }

    public final Channel channel() {
        return this.channel;
    }

    public final ChannelFuture close() {
        return this.tail.close();
    }

    public final ChannelFuture connect(SocketAddress socketAddress) {
        return this.tail.connect(socketAddress);
    }

    public final ChannelHandlerContext context(Class<? extends ChannelHandler> cls) {
        ObjectUtil.checkNotNull(cls, "handlerType");
        for (AbstractChannelHandlerContext abstractChannelHandlerContext = this.head.next; abstractChannelHandlerContext != null; abstractChannelHandlerContext = abstractChannelHandlerContext.next) {
            if (cls.isAssignableFrom(abstractChannelHandlerContext.handler().getClass())) {
                return abstractChannelHandlerContext;
            }
        }
        return null;
    }

    public void decrementPendingOutboundBytes(long j) {
        ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = this.channel.unsafe().outboundBuffer();
        if (channelOutboundBufferOutboundBuffer != null) {
            channelOutboundBufferOutboundBuffer.decrementPendingOutboundBytes(j);
        }
    }

    public final ChannelFuture deregister() {
        return this.tail.deregister();
    }

    public final ChannelFuture disconnect() {
        return this.tail.disconnect();
    }

    public final MessageSizeEstimator$Handle estimatorHandle() {
        MessageSizeEstimator$Handle messageSizeEstimator$HandleNewHandle = this.estimatorHandle;
        if (messageSizeEstimator$HandleNewHandle == null) {
            messageSizeEstimator$HandleNewHandle = this.channel.config().getMessageSizeEstimator().newHandle();
            if (!j1.a(ESTIMATOR, this, (Object) null, messageSizeEstimator$HandleNewHandle)) {
                return this.estimatorHandle;
            }
        }
        return messageSizeEstimator$HandleNewHandle;
    }

    /* JADX INFO: renamed from: fireChannelActive, reason: collision with other method in class */
    public final ChannelPipeline m109fireChannelActive() {
        AbstractChannelHandlerContext.invokeChannelActive(this.head);
        return this;
    }

    /* JADX INFO: renamed from: fireChannelInactive, reason: collision with other method in class */
    public final ChannelPipeline m110fireChannelInactive() {
        AbstractChannelHandlerContext.invokeChannelInactive(this.head);
        return this;
    }

    /* JADX INFO: renamed from: fireChannelRead, reason: collision with other method in class */
    public final ChannelPipeline m111fireChannelRead(Object obj) {
        AbstractChannelHandlerContext.invokeChannelRead(this.head, obj);
        return this;
    }

    /* JADX INFO: renamed from: fireChannelReadComplete, reason: collision with other method in class */
    public final ChannelPipeline m112fireChannelReadComplete() {
        AbstractChannelHandlerContext.invokeChannelReadComplete(this.head);
        return this;
    }

    /* JADX INFO: renamed from: fireChannelRegistered, reason: collision with other method in class */
    public final ChannelPipeline m113fireChannelRegistered() {
        AbstractChannelHandlerContext.invokeChannelRegistered(this.head);
        return this;
    }

    /* JADX INFO: renamed from: fireChannelUnregistered, reason: collision with other method in class */
    public final ChannelPipeline m114fireChannelUnregistered() {
        AbstractChannelHandlerContext.invokeChannelUnregistered(this.head);
        return this;
    }

    /* JADX INFO: renamed from: fireChannelWritabilityChanged, reason: collision with other method in class */
    public final ChannelPipeline m115fireChannelWritabilityChanged() {
        AbstractChannelHandlerContext.invokeChannelWritabilityChanged(this.head);
        return this;
    }

    /* JADX INFO: renamed from: fireExceptionCaught, reason: collision with other method in class */
    public final ChannelPipeline m116fireExceptionCaught(Throwable th) {
        AbstractChannelHandlerContext.invokeExceptionCaught(this.head, th);
        return this;
    }

    /* JADX INFO: renamed from: fireUserEventTriggered, reason: collision with other method in class */
    public final ChannelPipeline m117fireUserEventTriggered(Object obj) {
        AbstractChannelHandlerContext.invokeUserEventTriggered(this.head, obj);
        return this;
    }

    public final ChannelHandler first() {
        ChannelHandlerContext channelHandlerContextFirstContext = firstContext();
        if (channelHandlerContextFirstContext == null) {
            return null;
        }
        return channelHandlerContextFirstContext.handler();
    }

    public final ChannelHandlerContext firstContext() {
        if (this.head.next == this.tail) {
            return null;
        }
        return this.head.next;
    }

    /* JADX INFO: renamed from: flush, reason: collision with other method in class */
    public final ChannelPipeline m118flush() {
        this.tail.flush();
        return this;
    }

    public final ChannelHandler get(String str) {
        ChannelHandlerContext channelHandlerContextContext = context(str);
        if (channelHandlerContextContext == null) {
            return null;
        }
        return channelHandlerContextContext.handler();
    }

    public void incrementPendingOutboundBytes(long j) {
        ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = this.channel.unsafe().outboundBuffer();
        if (channelOutboundBufferOutboundBuffer != null) {
            channelOutboundBufferOutboundBuffer.incrementPendingOutboundBytes(j);
        }
    }

    public final void invokeHandlerAddedIfNeeded() {
        if (this.firstRegistration) {
            this.firstRegistration = false;
            callHandlerAddedForAllHandlers();
        }
    }

    public final Iterator<Map$Entry<String, ChannelHandler>> iterator() {
        return toMap().entrySet().iterator();
    }

    public final ChannelHandler last() {
        AbstractChannelHandlerContext abstractChannelHandlerContext = this.tail.prev;
        if (abstractChannelHandlerContext == this.head) {
            return null;
        }
        return abstractChannelHandlerContext.handler();
    }

    public final ChannelHandlerContext lastContext() {
        AbstractChannelHandlerContext abstractChannelHandlerContext = this.tail.prev;
        if (abstractChannelHandlerContext == this.head) {
            return null;
        }
        return abstractChannelHandlerContext;
    }

    public final List<String> names() {
        ArrayList arrayList = new ArrayList();
        for (AbstractChannelHandlerContext abstractChannelHandlerContext = this.head.next; abstractChannelHandlerContext != null; abstractChannelHandlerContext = abstractChannelHandlerContext.next) {
            arrayList.add(abstractChannelHandlerContext.name());
        }
        return arrayList;
    }

    public final ChannelFuture newFailedFuture(Throwable th) {
        return new FailedChannelFuture(this.channel, null, th);
    }

    public final ChannelProgressivePromise newProgressivePromise() {
        return new DefaultChannelProgressivePromise(this.channel);
    }

    public final ChannelPromise newPromise() {
        return new DefaultChannelPromise(this.channel);
    }

    public final ChannelFuture newSucceededFuture() {
        return this.succeededFuture;
    }

    public void onUnhandledInboundException(Throwable th) {
        try {
            logger.warn("An exceptionCaught() event was fired, and it reached at the tail of the pipeline. It usually means the last handler in the pipeline did not handle the exception.", th);
        } finally {
            ReferenceCountUtil.release(th);
        }
    }

    public void onUnhandledInboundMessage(ChannelHandlerContext channelHandlerContext, Object obj) {
        onUnhandledInboundMessage(obj);
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            internalLogger.debug("Discarded message pipeline : {}. Channel : {}.", channelHandlerContext.pipeline().names(), channelHandlerContext.channel());
        }
    }

    public void onUnhandledInboundUserEventTriggered(Object obj) {
        ReferenceCountUtil.release(obj);
    }

    /* JADX INFO: renamed from: read, reason: collision with other method in class */
    public final ChannelPipeline m119read() {
        this.tail.read();
        return this;
    }

    public final ChannelHandler removeFirst() {
        if (this.head.next != this.tail) {
            return remove(this.head.next).handler();
        }
        gv.a();
        return null;
    }

    public final ChannelHandler removeLast() {
        AbstractChannelHandlerContext abstractChannelHandlerContext = this.head.next;
        DefaultChannelPipeline$TailContext defaultChannelPipeline$TailContext = this.tail;
        if (abstractChannelHandlerContext != defaultChannelPipeline$TailContext) {
            return remove(defaultChannelPipeline$TailContext.prev).handler();
        }
        gv.a();
        return null;
    }

    public final Map<String, ChannelHandler> toMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AbstractChannelHandlerContext abstractChannelHandlerContext = this.head.next; abstractChannelHandlerContext != this.tail; abstractChannelHandlerContext = abstractChannelHandlerContext.next) {
            linkedHashMap.put(abstractChannelHandlerContext.name(), abstractChannelHandlerContext.handler());
        }
        return linkedHashMap;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringUtil.simpleClassName(this));
        sb.append('{');
        AbstractChannelHandlerContext abstractChannelHandlerContext = this.head.next;
        while (abstractChannelHandlerContext != this.tail) {
            sb.append('(');
            sb.append(abstractChannelHandlerContext.name());
            sb.append(" = ");
            sb.append(abstractChannelHandlerContext.handler().getClass().getName());
            sb.append(')');
            abstractChannelHandlerContext = abstractChannelHandlerContext.next;
            if (abstractChannelHandlerContext == this.tail) {
                break;
            }
            sb.append(", ");
        }
        sb.append('}');
        return sb.toString();
    }

    public final Object touch(Object obj, AbstractChannelHandlerContext abstractChannelHandlerContext) {
        return this.touch ? ReferenceCountUtil.touch(obj, abstractChannelHandlerContext) : obj;
    }

    public final ChannelPromise voidPromise() {
        return this.voidPromise;
    }

    public final ChannelFuture write(Object obj) {
        return this.tail.write(obj);
    }

    public final ChannelFuture writeAndFlush(Object obj, ChannelPromise channelPromise) {
        return this.tail.writeAndFlush(obj, channelPromise);
    }

    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelActive() {
        return m109fireChannelActive();
    }

    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelInactive() {
        return m110fireChannelInactive();
    }

    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelRead(Object obj) {
        return m111fireChannelRead(obj);
    }

    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelReadComplete() {
        return m112fireChannelReadComplete();
    }

    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelRegistered() {
        return m113fireChannelRegistered();
    }

    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelUnregistered() {
        return m114fireChannelUnregistered();
    }

    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireChannelWritabilityChanged() {
        return m115fireChannelWritabilityChanged();
    }

    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireExceptionCaught(Throwable th) {
        return m116fireExceptionCaught(th);
    }

    public /* bridge */ /* synthetic */ ChannelInboundInvoker fireUserEventTriggered(Object obj) {
        return m117fireUserEventTriggered(obj);
    }

    public /* bridge */ /* synthetic */ ChannelOutboundInvoker flush() {
        return m118flush();
    }

    public /* bridge */ /* synthetic */ ChannelOutboundInvoker read() {
        return m119read();
    }

    public final ChannelFuture bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
        return this.tail.bind(socketAddress, channelPromise);
    }

    public final ChannelFuture close(ChannelPromise channelPromise) {
        return this.tail.close(channelPromise);
    }

    public final ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2) {
        return this.tail.connect(socketAddress, socketAddress2);
    }

    public final ChannelFuture deregister(ChannelPromise channelPromise) {
        return this.tail.deregister(channelPromise);
    }

    public final ChannelFuture disconnect(ChannelPromise channelPromise) {
        return this.tail.disconnect(channelPromise);
    }

    public final ChannelFuture write(Object obj, ChannelPromise channelPromise) {
        return this.tail.write(obj, channelPromise);
    }

    public final ChannelFuture writeAndFlush(Object obj) {
        return this.tail.writeAndFlush(obj);
    }

    public final ChannelFuture connect(SocketAddress socketAddress, ChannelPromise channelPromise) {
        return this.tail.connect(socketAddress, channelPromise);
    }

    public final ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        return this.tail.connect(socketAddress, socketAddress2, channelPromise);
    }

    public final <T extends ChannelHandler> T get(Class<T> cls) {
        ChannelHandlerContext channelHandlerContextContext = context((Class<? extends ChannelHandler>) cls);
        if (channelHandlerContextContext == null) {
            return null;
        }
        return (T) channelHandlerContextContext.handler();
    }

    public final <T extends ChannelHandler> T removeIfExists(Class<T> cls) {
        return (T) removeIfExists(context((Class<? extends ChannelHandler>) cls));
    }

    public final <T extends ChannelHandler> T removeIfExists(ChannelHandler channelHandler) {
        return (T) removeIfExists(context(channelHandler));
    }

    public final <T extends ChannelHandler> T removeIfExists(String str) {
        return (T) removeIfExists(context(str));
    }

    public void onUnhandledChannelWritabilityChanged() {
    }

    public void onUnhandledInboundChannelActive() {
    }

    public void onUnhandledInboundChannelInactive() {
    }

    public void onUnhandledInboundChannelReadComplete() {
    }

    private AbstractChannelHandlerContext getContextOrDie(String str) {
        AbstractChannelHandlerContext abstractChannelHandlerContext = (AbstractChannelHandlerContext) context(str);
        if (abstractChannelHandlerContext != null) {
            return abstractChannelHandlerContext;
        }
        throw new NoSuchElementException(str);
    }

    private AbstractChannelHandlerContext getContextOrDie(Class<? extends ChannelHandler> cls) {
        AbstractChannelHandlerContext abstractChannelHandlerContext = (AbstractChannelHandlerContext) context(cls);
        if (abstractChannelHandlerContext != null) {
            return abstractChannelHandlerContext;
        }
        throw new NoSuchElementException(cls.getName());
    }

    public void onUnhandledInboundMessage(Object obj) {
        try {
            logger.debug("Discarded inbound message {} that reached at the tail of the pipeline. Please check your pipeline configuration.", obj);
        } finally {
            ReferenceCountUtil.release(obj);
        }
    }

    public final ChannelHandlerContext context(ChannelHandler channelHandler) {
        ObjectUtil.checkNotNull(channelHandler, "handler");
        for (AbstractChannelHandlerContext abstractChannelHandlerContext = this.head.next; abstractChannelHandlerContext != null; abstractChannelHandlerContext = abstractChannelHandlerContext.next) {
            if (abstractChannelHandlerContext.handler() == channelHandler) {
                return abstractChannelHandlerContext;
            }
        }
        return null;
    }

    public final ChannelHandlerContext context(String str) {
        return context0((String) ObjectUtil.checkNotNull(str, "name"));
    }

    public final ChannelHandler remove(String str) {
        return remove(getContextOrDie(str)).handler();
    }

    public final <T extends ChannelHandler> T remove(Class<T> cls) {
        return (T) remove(getContextOrDie((Class<? extends ChannelHandler>) cls)).handler();
    }

    public final ChannelPipeline remove(ChannelHandler channelHandler) {
        remove(getContextOrDie(channelHandler));
        return this;
    }

    public final ChannelPipeline addFirst(String str, ChannelHandler channelHandler) {
        return addFirst(null, str, channelHandler);
    }

    public final ChannelPipeline addLast(String str, ChannelHandler channelHandler) {
        return addLast(null, str, channelHandler);
    }

    public final ChannelPipeline addFirst(ChannelHandler channelHandler) {
        return addFirst((String) null, channelHandler);
    }

    public final ChannelPipeline addLast(ChannelHandler channelHandler) {
        return addLast((String) null, channelHandler);
    }

    public final ChannelPipeline addFirst(ChannelHandler... channelHandlerArr) {
        return addFirst((EventExecutorGroup) null, channelHandlerArr);
    }

    public final ChannelPipeline addLast(ChannelHandler... channelHandlerArr) {
        return addLast((EventExecutorGroup) null, channelHandlerArr);
    }

    public final ChannelPipeline addFirst(EventExecutorGroup eventExecutorGroup, ChannelHandler... channelHandlerArr) {
        ObjectUtil.checkNotNull(channelHandlerArr, "handlers");
        if (channelHandlerArr.length != 0 && channelHandlerArr[0] != null) {
            int i = 1;
            while (i < channelHandlerArr.length && channelHandlerArr[i] != null) {
                i++;
            }
            for (int i2 = i - 1; i2 >= 0; i2--) {
                addFirst(eventExecutorGroup, null, channelHandlerArr[i2]);
            }
        }
        return this;
    }

    public final ChannelPipeline addLast(EventExecutorGroup eventExecutorGroup, ChannelHandler... channelHandlerArr) {
        ObjectUtil.checkNotNull(channelHandlerArr, "handlers");
        for (ChannelHandler channelHandler : channelHandlerArr) {
            if (channelHandler == null) {
                break;
            }
            addLast(eventExecutorGroup, null, channelHandler);
        }
        return this;
    }

    public final ChannelPipeline addAfter(String str, String str2, ChannelHandler channelHandler) {
        return addAfter(null, str, str2, channelHandler);
    }

    public final ChannelPipeline addBefore(String str, String str2, ChannelHandler channelHandler) {
        return addBefore(null, str, str2, channelHandler);
    }

    public final ChannelHandler replace(String str, String str2, ChannelHandler channelHandler) {
        return replace(getContextOrDie(str), str2, channelHandler);
    }

    public final <T extends ChannelHandler> T replace(Class<T> cls, String str, ChannelHandler channelHandler) {
        return (T) replace(getContextOrDie((Class<? extends ChannelHandler>) cls), str, channelHandler);
    }

    public final ChannelPipeline replace(ChannelHandler channelHandler, String str, ChannelHandler channelHandler2) {
        replace(getContextOrDie(channelHandler), str, channelHandler2);
        return this;
    }
}
