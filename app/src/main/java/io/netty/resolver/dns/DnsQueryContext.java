package io.netty.resolver.dns;

import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.dns.DnsQuery;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.dns.DnsRecordType;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.handler.codec.dns.DnsSection;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.InetSocketAddress;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
abstract class DnsQueryContext implements FutureListener<AddressedEnvelope<DnsResponse, InetSocketAddress>> {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DnsQueryContext.class);
    private final DnsRecord[] additionals;
    private final int id;
    private final InetSocketAddress nameServerAddr;
    private final DnsRecord optResource;
    private final DnsNameResolver parent;
    private final Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> promise;
    private final DnsQuestion question;
    private final boolean recursionDesired;
    private volatile Future<?> timeoutFuture;

    public DnsQueryContext(DnsNameResolver dnsNameResolver, InetSocketAddress inetSocketAddress, DnsQuestion dnsQuestion, DnsRecord[] dnsRecordArr, Promise<AddressedEnvelope<DnsResponse, InetSocketAddress>> promise) {
        this.parent = (DnsNameResolver) ObjectUtil.checkNotNull(dnsNameResolver, "parent");
        this.nameServerAddr = (InetSocketAddress) ObjectUtil.checkNotNull(inetSocketAddress, "nameServerAddr");
        this.question = (DnsQuestion) ObjectUtil.checkNotNull(dnsQuestion, "question");
        this.additionals = (DnsRecord[]) ObjectUtil.checkNotNull(dnsRecordArr, "additionals");
        this.promise = (Promise) ObjectUtil.checkNotNull(promise, "promise");
        this.recursionDesired = dnsNameResolver.isRecursionDesired();
        this.id = dnsNameResolver.queryContextManager.add(this);
        promise.addListener(this);
        if (!dnsNameResolver.isOptResourceEnabled() || hasOptRecord(dnsRecordArr)) {
            this.optResource = null;
        } else {
            this.optResource = new DnsQueryContext$1(this, dnsNameResolver.maxPayloadSize(), 0, 0);
        }
    }

    public static /* synthetic */ void access$000(DnsQueryContext dnsQueryContext, DnsQuery dnsQuery, boolean z, ChannelPromise channelPromise) {
        dnsQueryContext.writeQuery(dnsQuery, z, channelPromise);
    }

    public static /* synthetic */ void access$100(DnsQueryContext dnsQueryContext, DnsQuery dnsQuery, Throwable th, ChannelPromise channelPromise) {
        dnsQueryContext.failQuery(dnsQuery, th, channelPromise);
    }

    public static /* synthetic */ void access$200(DnsQueryContext dnsQueryContext, ChannelFuture channelFuture) {
        dnsQueryContext.onQueryWriteCompletion(channelFuture);
    }

    public static /* synthetic */ Promise access$300(DnsQueryContext dnsQueryContext) {
        return dnsQueryContext.promise;
    }

    public static /* synthetic */ int access$400(DnsQueryContext dnsQueryContext) {
        return dnsQueryContext.id;
    }

    private void failQuery(DnsQuery dnsQuery, Throwable th, ChannelPromise channelPromise) {
        try {
            this.promise.tryFailure(th);
            channelPromise.setFailure(th);
        } finally {
            ReferenceCountUtil.release(dnsQuery);
        }
    }

    private static boolean hasOptRecord(DnsRecord[] dnsRecordArr) {
        if (dnsRecordArr != null && dnsRecordArr.length > 0) {
            for (DnsRecord dnsRecord : dnsRecordArr) {
                if (dnsRecord.type() == DnsRecordType.OPT) {
                    return true;
                }
            }
        }
        return false;
    }

    private void onQueryWriteCompletion(ChannelFuture channelFuture) {
        if (channelFuture.isSuccess()) {
            long jQueryTimeoutMillis = this.parent.queryTimeoutMillis();
            if (jQueryTimeoutMillis > 0) {
                this.timeoutFuture = this.parent.ch.eventLoop().schedule(new DnsQueryContext$4(this, jQueryTimeoutMillis), jQueryTimeoutMillis, TimeUnit.MILLISECONDS);
                return;
            }
            return;
        }
        tryFailure("failed to send a query '" + this.id + "' via " + protocol(), channelFuture.cause(), false);
    }

    private void sendQuery(DnsQuery dnsQuery, boolean z, ChannelPromise channelPromise) {
        if (this.parent.channelReadyPromise.isSuccess()) {
            writeQuery(dnsQuery, z, channelPromise);
            return;
        }
        Throwable thCause = this.parent.channelReadyPromise.cause();
        if (thCause != null) {
            failQuery(dnsQuery, thCause, channelPromise);
        } else {
            this.parent.channelReadyPromise.addListener(new DnsQueryContext$2(this, dnsQuery, channelPromise));
        }
    }

    private boolean trySuccess(AddressedEnvelope<? extends DnsResponse, InetSocketAddress> addressedEnvelope) {
        return this.promise.trySuccess(addressedEnvelope);
    }

    private void writeQuery(DnsQuery dnsQuery, boolean z, ChannelPromise channelPromise) {
        ChannelFuture channelFutureWriteAndFlush = z ? channel().writeAndFlush(dnsQuery, channelPromise) : channel().write(dnsQuery, channelPromise);
        if (channelFutureWriteAndFlush.isDone()) {
            onQueryWriteCompletion(channelFutureWriteAndFlush);
        } else {
            channelFutureWriteAndFlush.addListener(new DnsQueryContext$3(this, channelFutureWriteAndFlush));
        }
    }

    public abstract Channel channel();

    public void finish(AddressedEnvelope<? extends DnsResponse, InetSocketAddress> addressedEnvelope) {
        DnsResponse dnsResponse = (DnsResponse) addressedEnvelope.content();
        DnsSection dnsSection = DnsSection.QUESTION;
        if (dnsResponse.count(dnsSection) != 1) {
            logger.warn("Received a DNS response with invalid number of questions: {}", addressedEnvelope);
        } else if (!question().equals(dnsResponse.recordAt(dnsSection))) {
            logger.warn("Received a mismatching DNS response: {}", addressedEnvelope);
        } else if (trySuccess(addressedEnvelope)) {
            return;
        }
        addressedEnvelope.release();
    }

    public InetSocketAddress nameServerAddr() {
        return this.nameServerAddr;
    }

    public abstract DnsQuery newQuery(int i);

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> future) {
        Future<?> future2 = this.timeoutFuture;
        if (future2 != null) {
            this.timeoutFuture = null;
            future2.cancel(false);
        }
        this.parent.queryContextManager.remove(this.nameServerAddr, this.id);
    }

    public DnsNameResolver parent() {
        return this.parent;
    }

    public abstract String protocol();

    public void query(boolean z, ChannelPromise channelPromise) {
        DnsQuestion dnsQuestionQuestion = question();
        InetSocketAddress inetSocketAddressNameServerAddr = nameServerAddr();
        DnsQuery dnsQueryNewQuery = newQuery(this.id);
        dnsQueryNewQuery.setRecursionDesired(this.recursionDesired);
        dnsQueryNewQuery.addRecord(DnsSection.QUESTION, (DnsRecord) dnsQuestionQuestion);
        for (DnsRecord dnsRecord : this.additionals) {
            dnsQueryNewQuery.addRecord(DnsSection.ADDITIONAL, dnsRecord);
        }
        DnsRecord dnsRecord2 = this.optResource;
        if (dnsRecord2 != null) {
            dnsQueryNewQuery.addRecord(DnsSection.ADDITIONAL, dnsRecord2);
        }
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            internalLogger.debug("{} WRITE: {}, [{}: {}], {}", channel(), protocol(), Integer.valueOf(this.id), inetSocketAddressNameServerAddr, dnsQuestionQuestion);
        }
        sendQuery(dnsQueryNewQuery, z, channelPromise);
    }

    public DnsQuestion question() {
        return this.question;
    }

    public boolean tryFailure(String str, Throwable th, boolean z) {
        if (this.promise.isDone()) {
            return false;
        }
        InetSocketAddress inetSocketAddressNameServerAddr = nameServerAddr();
        DnsQuestion dnsQuestionQuestion = question();
        StringBuilder sb = new StringBuilder(str.length() + 128);
        sb.append('[');
        sb.append(this.id);
        sb.append(": ");
        sb.append(inetSocketAddressNameServerAddr);
        sb.append("] ");
        sb.append(dnsQuestionQuestion);
        sb.append(' ');
        sb.append(str);
        sb.append(" (no stack trace available)");
        return this.promise.tryFailure(z ? new DnsNameResolverTimeoutException(inetSocketAddressNameServerAddr, dnsQuestionQuestion, sb.toString()) : new DnsNameResolverException(inetSocketAddressNameServerAddr, dnsQuestionQuestion, sb.toString(), th));
    }
}
