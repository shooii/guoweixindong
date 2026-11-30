package io.netty.resolver.dns;

import io.netty.channel.AddressedEnvelope;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsResolveContext$2 implements FutureListener<AddressedEnvelope<DnsResponse, InetSocketAddress>> {
    final /* synthetic */ DnsResolveContext this$0;
    final /* synthetic */ boolean val$isFeedbackAddressStream;
    final /* synthetic */ InetSocketAddress val$nameServerAddr;
    final /* synthetic */ DnsServerAddressStream val$nameServerAddrStream;
    final /* synthetic */ int val$nameServerAddrStreamIndex;
    final /* synthetic */ Promise val$promise;
    final /* synthetic */ DnsQueryLifecycleObserver val$queryLifecycleObserver;
    final /* synthetic */ long val$queryStartTimeNanos;
    final /* synthetic */ DnsQuestion val$question;

    public DnsResolveContext$2(DnsResolveContext dnsResolveContext, Promise promise, DnsQueryLifecycleObserver dnsQueryLifecycleObserver, boolean z, DnsServerAddressStream dnsServerAddressStream, InetSocketAddress inetSocketAddress, long j, int i, DnsQuestion dnsQuestion) {
        this.this$0 = dnsResolveContext;
        this.val$promise = promise;
        this.val$queryLifecycleObserver = dnsQueryLifecycleObserver;
        this.val$isFeedbackAddressStream = z;
        this.val$nameServerAddrStream = dnsServerAddressStream;
        this.val$nameServerAddr = inetSocketAddress;
        this.val$queryStartTimeNanos = j;
        this.val$nameServerAddrStreamIndex = i;
        this.val$question = dnsQuestion;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<AddressedEnvelope<DnsResponse, InetSocketAddress>> future) throws Throwable {
        DnsResolveContext.access$300(this.this$0).remove(future);
        if (this.val$promise.isDone() || future.isCancelled()) {
            this.val$queryLifecycleObserver.queryCancelled(DnsResolveContext.access$400(this.this$0));
            AddressedEnvelope addressedEnvelope = (AddressedEnvelope) future.getNow();
            if (addressedEnvelope != null) {
                addressedEnvelope.release();
                return;
            }
            return;
        }
        Throwable thCause = future.cause();
        boolean z = this.val$isFeedbackAddressStream;
        try {
            if (thCause == null) {
                if (z) {
                    ((DnsServerResponseFeedbackAddressStream) this.val$nameServerAddrStream).feedbackSuccess(this.val$nameServerAddr, System.nanoTime() - this.val$queryStartTimeNanos);
                }
                DnsResolveContext.access$500(this.this$0, this.val$nameServerAddrStream, this.val$nameServerAddrStreamIndex, this.val$question, (AddressedEnvelope) future.getNow(), this.val$queryLifecycleObserver, this.val$promise);
            } else {
                if (z) {
                    ((DnsServerResponseFeedbackAddressStream) this.val$nameServerAddrStream).feedbackFailure(this.val$nameServerAddr, thCause, System.nanoTime() - this.val$queryStartTimeNanos);
                }
                this.val$queryLifecycleObserver.queryFailed(thCause);
                DnsResolveContext dnsResolveContext = this.this$0;
                DnsServerAddressStream dnsServerAddressStream = this.val$nameServerAddrStream;
                int i = this.val$nameServerAddrStreamIndex + 1;
                DnsQuestion dnsQuestion = this.val$question;
                try {
                    DnsResolveContext.access$700(dnsResolveContext, dnsServerAddressStream, i, dnsQuestion, DnsResolveContext.access$600(dnsResolveContext, dnsQuestion), true, this.val$promise, thCause);
                    thCause = thCause;
                } catch (Throwable th) {
                    th = th;
                    thCause = thCause;
                    Throwable th2 = th;
                    DnsResolveContext.access$800(this.this$0, this.val$nameServerAddrStream, this.val$nameServerAddrStreamIndex, this.val$question, NoopDnsQueryLifecycleObserver.INSTANCE, this.val$promise, thCause);
                    throw th2;
                }
            }
            DnsResolveContext.access$800(this.this$0, this.val$nameServerAddrStream, this.val$nameServerAddrStreamIndex, this.val$question, NoopDnsQueryLifecycleObserver.INSTANCE, this.val$promise, thCause);
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
