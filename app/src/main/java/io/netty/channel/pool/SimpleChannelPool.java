package io.netty.channel.pool;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.GlobalEventExecutor;
import io.netty.util.concurrent.OrderedEventExecutor;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SimpleChannelPool implements ChannelPool {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final AttributeKey<SimpleChannelPool> POOL_KEY = AttributeKey.newInstance("io.netty.channel.pool.SimpleChannelPool");
    private final Bootstrap bootstrap;
    private final Deque<Channel> deque;
    private final ChannelPoolHandler handler;
    private final ChannelHealthChecker healthCheck;
    private final boolean lastRecentUsed;
    private final boolean releaseHealthCheck;

    public SimpleChannelPool(Bootstrap bootstrap, ChannelPoolHandler channelPoolHandler, ChannelHealthChecker channelHealthChecker, boolean z, boolean z2) {
        this.deque = PlatformDependent.newConcurrentDeque();
        this.handler = (ChannelPoolHandler) ObjectUtil.checkNotNull(channelPoolHandler, "handler");
        this.healthCheck = (ChannelHealthChecker) ObjectUtil.checkNotNull(channelHealthChecker, "healthCheck");
        this.releaseHealthCheck = z;
        Bootstrap bootstrapClone = ((Bootstrap) ObjectUtil.checkNotNull(bootstrap, "bootstrap")).clone();
        this.bootstrap = bootstrapClone;
        bootstrapClone.handler(new SimpleChannelPool$1(this, channelPoolHandler));
        this.lastRecentUsed = z2;
    }

    public static /* synthetic */ void access$000(SimpleChannelPool simpleChannelPool, ChannelFuture channelFuture, Promise promise) {
        simpleChannelPool.notifyConnect(channelFuture, promise);
    }

    public static /* synthetic */ void access$100(SimpleChannelPool simpleChannelPool, Channel channel, Promise promise) {
        simpleChannelPool.doHealthCheck(channel, promise);
    }

    public static /* synthetic */ void access$200(SimpleChannelPool simpleChannelPool, Future future, Channel channel, Promise promise) {
        simpleChannelPool.notifyHealthCheck(future, channel, promise);
    }

    public static /* synthetic */ void access$300(SimpleChannelPool simpleChannelPool, Channel channel, Promise promise) {
        simpleChannelPool.doReleaseChannel(channel, promise);
    }

    public static /* synthetic */ void access$400(SimpleChannelPool simpleChannelPool, Channel channel, Promise promise, Future future) {
        simpleChannelPool.releaseAndOfferIfHealthy(channel, promise, future);
    }

    private Future<Channel> acquireHealthyFromPoolOrNew(Promise<Channel> promise) {
        try {
            Channel channelPollChannel = pollChannel();
            if (channelPollChannel != null) {
                OrderedEventExecutor orderedEventExecutorEventLoop = channelPollChannel.eventLoop();
                if (orderedEventExecutorEventLoop.inEventLoop()) {
                    doHealthCheck(channelPollChannel, promise);
                    return promise;
                }
                orderedEventExecutorEventLoop.execute(new SimpleChannelPool$3(this, channelPollChannel, promise));
                return promise;
            }
            Bootstrap bootstrapClone = this.bootstrap.clone();
            bootstrapClone.attr(POOL_KEY, this);
            ChannelFuture channelFutureConnectChannel = connectChannel(bootstrapClone);
            if (channelFutureConnectChannel.isDone()) {
                notifyConnect(channelFutureConnectChannel, promise);
                return promise;
            }
            channelFutureConnectChannel.addListener((GenericFutureListener<? extends Future<? super Void>>) new SimpleChannelPool$2(this, promise));
            return promise;
        } catch (Throwable th) {
            promise.tryFailure(th);
            return promise;
        }
    }

    private void closeAndFail(Channel channel, Throwable th, Promise<?> promise) {
        if (channel != null) {
            try {
                closeChannel(channel);
            } catch (Throwable th2) {
                promise.tryFailure(th2);
            }
        }
        promise.tryFailure(th);
    }

    private void closeChannel(Channel channel) throws Exception {
        channel.attr(POOL_KEY).getAndSet((Object) null);
        channel.close();
    }

    private void doHealthCheck(Channel channel, Promise<Channel> promise) {
        try {
            Future<Boolean> futureIsHealthy = this.healthCheck.isHealthy(channel);
            if (futureIsHealthy.isDone()) {
                notifyHealthCheck(futureIsHealthy, channel, promise);
            } else {
                futureIsHealthy.addListener(new SimpleChannelPool$4(this, channel, promise));
            }
        } catch (Throwable th) {
            closeAndFail(channel, th, promise);
        }
    }

    private void doHealthCheckOnRelease(Channel channel, Promise<Void> promise) throws Exception {
        Future<Boolean> futureIsHealthy = this.healthCheck.isHealthy(channel);
        if (futureIsHealthy.isDone()) {
            releaseAndOfferIfHealthy(channel, promise, futureIsHealthy);
        } else {
            futureIsHealthy.addListener(new SimpleChannelPool$6(this, channel, promise, futureIsHealthy));
        }
    }

    private void doReleaseChannel(Channel channel, Promise<Void> promise) {
        try {
            if (channel.attr(POOL_KEY).getAndSet((Object) null) != this) {
                closeAndFail(channel, new IllegalArgumentException("Channel " + channel + " was not acquired from this ChannelPool"), promise);
                return;
            }
            if (this.releaseHealthCheck) {
                doHealthCheckOnRelease(channel, promise);
            } else {
                releaseAndOffer(channel, promise);
            }
        } catch (Throwable th) {
            closeAndFail(channel, th, promise);
        }
    }

    private void notifyConnect(ChannelFuture channelFuture, Promise<Channel> promise) {
        try {
            if (!channelFuture.isSuccess()) {
                promise.tryFailure(channelFuture.cause());
                return;
            }
            Channel channel = channelFuture.channel();
            this.handler.channelAcquired(channel);
            if (promise.trySuccess(channel)) {
                return;
            }
            release(channel);
        } catch (Throwable th) {
            closeAndFail(null, th, promise);
        }
    }

    private void notifyHealthCheck(Future<Boolean> future, Channel channel, Promise<Channel> promise) {
        try {
            if (!future.isSuccess() || !future.getNow().booleanValue()) {
                closeChannel(channel);
                acquireHealthyFromPoolOrNew(promise);
            } else {
                channel.attr(POOL_KEY).set(this);
                this.handler.channelAcquired(channel);
                promise.setSuccess(channel);
            }
        } catch (Throwable th) {
            closeAndFail(channel, th, promise);
        }
    }

    private void releaseAndOffer(Channel channel, Promise<Void> promise) throws Exception {
        if (!offerChannel(channel)) {
            closeAndFail(channel, new SimpleChannelPool$ChannelPoolFullException(null), promise);
        } else {
            this.handler.channelReleased(channel);
            promise.setSuccess((Object) null);
        }
    }

    private void releaseAndOfferIfHealthy(Channel channel, Promise<Void> promise, Future<Boolean> future) {
        try {
            if (future.getNow().booleanValue()) {
                releaseAndOffer(channel, promise);
            } else {
                this.handler.channelReleased(channel);
                promise.setSuccess((Object) null);
            }
        } catch (Throwable th) {
            closeAndFail(channel, th, promise);
        }
    }

    @Override // io.netty.channel.pool.ChannelPool
    public final Future<Channel> acquire() {
        return acquire(this.bootstrap.config().group().next().newPromise());
    }

    public Bootstrap bootstrap() {
        return this.bootstrap;
    }

    @Override // io.netty.channel.pool.ChannelPool, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        while (true) {
            Channel channelPollChannel = pollChannel();
            if (channelPollChannel == null) {
                return;
            } else {
                channelPollChannel.close().awaitUninterruptibly();
            }
        }
    }

    public Future<Void> closeAsync() {
        return GlobalEventExecutor.INSTANCE.submit(new SimpleChannelPool$7(this));
    }

    public ChannelFuture connectChannel(Bootstrap bootstrap) {
        return bootstrap.connect();
    }

    public ChannelPoolHandler handler() {
        return this.handler;
    }

    public ChannelHealthChecker healthChecker() {
        return this.healthCheck;
    }

    public boolean offerChannel(Channel channel) {
        return this.deque.offer(channel);
    }

    public Channel pollChannel() {
        boolean z = this.lastRecentUsed;
        Deque<Channel> deque = this.deque;
        return z ? deque.pollLast() : deque.pollFirst();
    }

    @Override // io.netty.channel.pool.ChannelPool
    public Future<Void> release(Channel channel, Promise<Void> promise) {
        try {
            ObjectUtil.checkNotNull(channel, "channel");
            ObjectUtil.checkNotNull(promise, "promise");
            OrderedEventExecutor orderedEventExecutorEventLoop = channel.eventLoop();
            if (orderedEventExecutorEventLoop.inEventLoop()) {
                doReleaseChannel(channel, promise);
                return promise;
            }
            orderedEventExecutorEventLoop.execute(new SimpleChannelPool$5(this, channel, promise));
            return promise;
        } catch (Throwable th) {
            closeAndFail(channel, th, promise);
            return promise;
        }
    }

    public boolean releaseHealthCheck() {
        return this.releaseHealthCheck;
    }

    @Override // io.netty.channel.pool.ChannelPool
    public Future<Channel> acquire(Promise<Channel> promise) {
        return acquireHealthyFromPoolOrNew((Promise) ObjectUtil.checkNotNull(promise, "promise"));
    }

    @Override // io.netty.channel.pool.ChannelPool
    public final Future<Void> release(Channel channel) {
        return release(channel, channel.eventLoop().newPromise());
    }

    public SimpleChannelPool(Bootstrap bootstrap, ChannelPoolHandler channelPoolHandler, ChannelHealthChecker channelHealthChecker) {
        this(bootstrap, channelPoolHandler, channelHealthChecker, true);
    }

    public SimpleChannelPool(Bootstrap bootstrap, ChannelPoolHandler channelPoolHandler, ChannelHealthChecker channelHealthChecker, boolean z) {
        this(bootstrap, channelPoolHandler, channelHealthChecker, z, true);
    }

    public SimpleChannelPool(Bootstrap bootstrap, ChannelPoolHandler channelPoolHandler) {
        this(bootstrap, channelPoolHandler, ChannelHealthChecker.ACTIVE);
    }
}
