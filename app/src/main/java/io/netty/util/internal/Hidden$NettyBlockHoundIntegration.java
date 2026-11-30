package io.netty.util.internal;

import reactor.blockhound.BlockHound$Builder;
import reactor.blockhound.integration.BlockHoundIntegration;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Hidden$NettyBlockHoundIntegration implements BlockHoundIntegration {
    public void applyTo(BlockHound$Builder blockHound$Builder) {
        blockHound$Builder.allowBlockingCallsInside("io.netty.channel.nio.NioEventLoop", "handleLoopException");
        blockHound$Builder.allowBlockingCallsInside("io.netty.channel.kqueue.KQueueEventLoop", "handleLoopException");
        blockHound$Builder.allowBlockingCallsInside("io.netty.channel.epoll.EpollEventLoop", "handleLoopException");
        blockHound$Builder.allowBlockingCallsInside("io.netty.util.HashedWheelTimer", "start");
        blockHound$Builder.allowBlockingCallsInside("io.netty.util.HashedWheelTimer", "stop");
        blockHound$Builder.allowBlockingCallsInside("io.netty.util.HashedWheelTimer$Worker", "waitForNextTick");
        blockHound$Builder.allowBlockingCallsInside("io.netty.util.concurrent.SingleThreadEventExecutor", "confirmShutdown");
        blockHound$Builder.allowBlockingCallsInside("io.netty.buffer.PoolArena", "lock");
        blockHound$Builder.allowBlockingCallsInside("io.netty.buffer.PoolSubpage", "lock");
        blockHound$Builder.allowBlockingCallsInside("io.netty.buffer.PoolChunk", "allocateRun");
        blockHound$Builder.allowBlockingCallsInside("io.netty.buffer.PoolChunk", "free");
        blockHound$Builder.allowBlockingCallsInside("io.netty.handler.ssl.SslHandler", "handshake");
        blockHound$Builder.allowBlockingCallsInside("io.netty.handler.ssl.SslHandler", "runAllDelegatedTasks");
        blockHound$Builder.allowBlockingCallsInside("io.netty.handler.ssl.SslHandler", "runDelegatedTasks");
        blockHound$Builder.allowBlockingCallsInside("io.netty.util.concurrent.GlobalEventExecutor", "takeTask");
        blockHound$Builder.allowBlockingCallsInside("io.netty.util.concurrent.GlobalEventExecutor", "addTask");
        blockHound$Builder.allowBlockingCallsInside("io.netty.util.concurrent.SingleThreadEventExecutor", "takeTask");
        blockHound$Builder.allowBlockingCallsInside("io.netty.util.concurrent.SingleThreadEventExecutor", "addTask");
        blockHound$Builder.allowBlockingCallsInside("io.netty.handler.ssl.ReferenceCountedOpenSslClientContext$ExtendedTrustManagerVerifyCallback", "verify");
        blockHound$Builder.allowBlockingCallsInside("io.netty.handler.ssl.JdkSslContext$Defaults", "init");
        blockHound$Builder.allowBlockingCallsInside("sun.security.ssl.SSLEngineImpl", "unwrap");
        blockHound$Builder.allowBlockingCallsInside("sun.security.ssl.SSLEngineImpl", "wrap");
        blockHound$Builder.allowBlockingCallsInside("io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider", "parse");
        blockHound$Builder.allowBlockingCallsInside("io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider", "parseEtcResolverSearchDomains");
        blockHound$Builder.allowBlockingCallsInside("io.netty.resolver.dns.UnixResolverDnsServerAddressStreamProvider", "parseEtcResolverOptions");
        blockHound$Builder.allowBlockingCallsInside("io.netty.resolver.HostsFileEntriesProvider$ParserImpl", "parse");
        blockHound$Builder.allowBlockingCallsInside("io.netty.util.NetUtil$SoMaxConnAction", "run");
        blockHound$Builder.allowBlockingCallsInside("io.netty.util.internal.PlatformDependent", "createTempFile");
        blockHound$Builder.nonBlockingThreadPredicate(new Hidden$NettyBlockHoundIntegration$1(this));
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((BlockHoundIntegration) obj);
    }

    public int compareTo(BlockHoundIntegration blockHoundIntegration) {
        return 0;
    }
}
