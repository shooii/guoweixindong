package io.netty.channel.group;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.BlockingOperationException;
import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.ImmediateEventExecutor;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class DefaultChannelGroupFuture extends DefaultPromise<Void> implements ChannelGroupFuture {
    private final ChannelFutureListener childListener;
    private int failureCount;
    private final Map<Channel, ChannelFuture> futures;
    private final ChannelGroup group;
    private int successCount;

    public DefaultChannelGroupFuture(ChannelGroup channelGroup, Collection<ChannelFuture> collection, EventExecutor eventExecutor) {
        super(eventExecutor);
        this.childListener = new DefaultChannelGroupFuture$1(this);
        this.group = (ChannelGroup) ObjectUtil.checkNotNull(channelGroup, "group");
        ObjectUtil.checkNotNull(collection, "futures");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ChannelFuture channelFuture : collection) {
            linkedHashMap.put(channelFuture.channel(), channelFuture);
        }
        Map<Channel, ChannelFuture> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.futures = mapUnmodifiableMap;
        Iterator<ChannelFuture> it = mapUnmodifiableMap.values().iterator();
        while (it.hasNext()) {
            it.next().addListener((GenericFutureListener<? extends Future<? super Void>>) this.childListener);
        }
        if (this.futures.isEmpty()) {
            setSuccess0();
        }
    }

    public static /* synthetic */ int access$000(DefaultChannelGroupFuture defaultChannelGroupFuture) {
        return defaultChannelGroupFuture.successCount;
    }

    public static /* synthetic */ int access$008(DefaultChannelGroupFuture defaultChannelGroupFuture) {
        int i = defaultChannelGroupFuture.successCount;
        defaultChannelGroupFuture.successCount = i + 1;
        return i;
    }

    public static /* synthetic */ int access$100(DefaultChannelGroupFuture defaultChannelGroupFuture) {
        return defaultChannelGroupFuture.failureCount;
    }

    public static /* synthetic */ int access$108(DefaultChannelGroupFuture defaultChannelGroupFuture) {
        int i = defaultChannelGroupFuture.failureCount;
        defaultChannelGroupFuture.failureCount = i + 1;
        return i;
    }

    public static /* synthetic */ Map access$200(DefaultChannelGroupFuture defaultChannelGroupFuture) {
        return defaultChannelGroupFuture.futures;
    }

    public static /* synthetic */ void access$300(DefaultChannelGroupFuture defaultChannelGroupFuture, ChannelGroupException channelGroupException) {
        defaultChannelGroupFuture.setFailure0(channelGroupException);
    }

    public static /* synthetic */ void access$400(DefaultChannelGroupFuture defaultChannelGroupFuture) {
        defaultChannelGroupFuture.setSuccess0();
    }

    private void setFailure0(ChannelGroupException channelGroupException) {
        super.setFailure(channelGroupException);
    }

    private void setSuccess0() {
        super.setSuccess((Object) null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> addListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        return addListener2(genericFutureListener);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> addListeners(GenericFutureListener<? extends Future<? super Void>>[] genericFutureListenerArr) {
        return addListeners2(genericFutureListenerArr);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> await() throws InterruptedException {
        return await2();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> awaitUninterruptibly() {
        return awaitUninterruptibly2();
    }

    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    public ChannelGroupException cause() {
        return (ChannelGroupException) super.cause();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.concurrent.BlockingOperationException */
    public void checkDeadLock() throws BlockingOperationException {
        ImmediateEventExecutor immediateEventExecutorExecutor = executor();
        if (immediateEventExecutorExecutor != null && immediateEventExecutorExecutor != ImmediateEventExecutor.INSTANCE && immediateEventExecutorExecutor.inEventLoop()) {
            throw new BlockingOperationException();
        }
    }

    @Override // io.netty.channel.group.ChannelGroupFuture
    public ChannelFuture find(Channel channel) {
        return this.futures.get(channel);
    }

    @Override // io.netty.channel.group.ChannelGroupFuture
    public ChannelGroup group() {
        return this.group;
    }

    @Override // io.netty.channel.group.ChannelGroupFuture
    public synchronized boolean isPartialFailure() {
        int i;
        i = this.failureCount;
        return (i == 0 || i == this.futures.size()) ? false : true;
    }

    @Override // io.netty.channel.group.ChannelGroupFuture
    public synchronized boolean isPartialSuccess() {
        int i;
        i = this.successCount;
        return (i == 0 || i == this.futures.size()) ? false : true;
    }

    @Override // io.netty.channel.group.ChannelGroupFuture, java.lang.Iterable
    public Iterator<ChannelFuture> iterator() {
        return this.futures.values().iterator();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> removeListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        return removeListener2(genericFutureListener);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> removeListeners(GenericFutureListener<? extends Future<? super Void>>[] genericFutureListenerArr) {
        return removeListeners2(genericFutureListenerArr);
    }

    public DefaultChannelGroupFuture setFailure(Throwable th) {
        throw new IllegalStateException();
    }

    public /* bridge */ /* synthetic */ Promise setSuccess(Object obj) {
        return setSuccess((Void) obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> sync() throws InterruptedException {
        return sync2();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> syncUninterruptibly() {
        return syncUninterruptibly2();
    }

    public boolean tryFailure(Throwable th) {
        throw new IllegalStateException();
    }

    public /* bridge */ /* synthetic */ boolean trySuccess(Object obj) {
        return trySuccess((Void) obj);
    }

    @Override // io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> addListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        return addListener2(genericFutureListener);
    }

    @Override // io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> addListeners(GenericFutureListener<? extends Future<? super Void>>[] genericFutureListenerArr) {
        return addListeners2(genericFutureListenerArr);
    }

    @Override // io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> await() throws InterruptedException {
        return await2();
    }

    @Override // io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> awaitUninterruptibly() {
        return awaitUninterruptibly2();
    }

    @Override // io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> removeListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        return removeListener2(genericFutureListener);
    }

    @Override // io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> removeListeners(GenericFutureListener<? extends Future<? super Void>>[] genericFutureListenerArr) {
        return removeListeners2(genericFutureListenerArr);
    }

    @Override // io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> sync() throws InterruptedException {
        return sync2();
    }

    @Override // io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Future<Void> syncUninterruptibly() {
        return syncUninterruptibly2();
    }

    /* JADX INFO: renamed from: addListener, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Promise m156addListener(GenericFutureListener genericFutureListener) {
        return addListener2((GenericFutureListener<? extends Future<? super Void>>) genericFutureListener);
    }

    /* JADX INFO: renamed from: addListeners, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Promise m157addListeners(GenericFutureListener[] genericFutureListenerArr) {
        return addListeners2((GenericFutureListener<? extends Future<? super Void>>[]) genericFutureListenerArr);
    }

    /* JADX INFO: renamed from: await, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Promise m158await() throws InterruptedException {
        return await2();
    }

    /* JADX INFO: renamed from: awaitUninterruptibly, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Promise m159awaitUninterruptibly() {
        return awaitUninterruptibly2();
    }

    /* JADX INFO: renamed from: removeListener, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Promise m160removeListener(GenericFutureListener genericFutureListener) {
        return removeListener2((GenericFutureListener<? extends Future<? super Void>>) genericFutureListener);
    }

    /* JADX INFO: renamed from: removeListeners, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Promise m161removeListeners(GenericFutureListener[] genericFutureListenerArr) {
        return removeListeners2((GenericFutureListener<? extends Future<? super Void>>[]) genericFutureListenerArr);
    }

    /* JADX INFO: renamed from: setFailure, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Promise m162setFailure(Throwable th) {
        return setFailure(th);
    }

    /* JADX INFO: renamed from: sync, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Promise m163sync() throws InterruptedException {
        return sync2();
    }

    /* JADX INFO: renamed from: syncUninterruptibly, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Promise m164syncUninterruptibly() {
        return syncUninterruptibly2();
    }

    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    /* JADX INFO: renamed from: addListener, reason: avoid collision after fix types in other method */
    public Future<Void> addListener2(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.addListener(genericFutureListener);
        return this;
    }

    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    /* JADX INFO: renamed from: addListeners, reason: avoid collision after fix types in other method */
    public Future<Void> addListeners2(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.addListeners(genericFutureListenerArr);
        return this;
    }

    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    /* JADX INFO: renamed from: await, reason: avoid collision after fix types in other method */
    public Future<Void> await2() throws InterruptedException {
        super.await();
        return this;
    }

    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    /* JADX INFO: renamed from: awaitUninterruptibly, reason: avoid collision after fix types in other method */
    public Future<Void> awaitUninterruptibly2() {
        super.awaitUninterruptibly();
        return this;
    }

    @Override // io.netty.util.concurrent.Future
    public /* bridge */ /* synthetic */ Throwable cause() {
        return cause();
    }

    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    /* JADX INFO: renamed from: removeListener, reason: avoid collision after fix types in other method */
    public Future<Void> removeListener2(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.removeListener(genericFutureListener);
        return this;
    }

    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    /* JADX INFO: renamed from: removeListeners, reason: avoid collision after fix types in other method */
    public Future<Void> removeListeners2(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.removeListeners(genericFutureListenerArr);
        return this;
    }

    public DefaultChannelGroupFuture setSuccess(Void r1) {
        throw new IllegalStateException();
    }

    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    /* JADX INFO: renamed from: sync, reason: avoid collision after fix types in other method */
    public Future<Void> sync2() throws InterruptedException {
        super.sync();
        return this;
    }

    @Override // io.netty.channel.group.ChannelGroupFuture, io.netty.util.concurrent.Future
    /* JADX INFO: renamed from: syncUninterruptibly, reason: avoid collision after fix types in other method */
    public Future<Void> syncUninterruptibly2() {
        super.syncUninterruptibly();
        return this;
    }

    public boolean trySuccess(Void r1) {
        throw new IllegalStateException();
    }

    public DefaultChannelGroupFuture(ChannelGroup channelGroup, Map<Channel, ChannelFuture> map, EventExecutor eventExecutor) {
        super(eventExecutor);
        this.childListener = new DefaultChannelGroupFuture$1(this);
        this.group = channelGroup;
        Map<Channel, ChannelFuture> mapUnmodifiableMap = Collections.unmodifiableMap(map);
        this.futures = mapUnmodifiableMap;
        Iterator<ChannelFuture> it = mapUnmodifiableMap.values().iterator();
        while (it.hasNext()) {
            it.next().addListener((GenericFutureListener<? extends Future<? super Void>>) this.childListener);
        }
        if (this.futures.isEmpty()) {
            setSuccess0();
        }
    }
}
