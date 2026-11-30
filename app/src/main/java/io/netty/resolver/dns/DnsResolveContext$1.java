package io.netty.resolver.dns;

import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsResolveContext$1<T> implements FutureListener<List<T>> {
    private int searchDomainIdx;
    final /* synthetic */ DnsResolveContext this$0;
    final /* synthetic */ int val$initialSearchDomainIdx;
    final /* synthetic */ Promise val$promise;
    final /* synthetic */ String[] val$searchDomains;
    final /* synthetic */ boolean val$startWithoutSearchDomain;

    public DnsResolveContext$1(DnsResolveContext dnsResolveContext, int i, Promise promise, String[] strArr, boolean z) {
        this.this$0 = dnsResolveContext;
        this.val$initialSearchDomainIdx = i;
        this.val$promise = promise;
        this.val$searchDomains = strArr;
        this.val$startWithoutSearchDomain = z;
        this.searchDomainIdx = i;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<List<T>> future) throws Throwable {
        Throwable thCause = future.cause();
        if (thCause == null) {
            List list = (List) future.getNow();
            if (this.val$promise.trySuccess(list)) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ReferenceCountUtil.safeRelease(it.next());
            }
            return;
        }
        if (DnsNameResolver.isTransportOrTimeoutError(thCause)) {
            this.val$promise.tryFailure(new DnsResolveContext$SearchDomainUnknownHostException(thCause, DnsResolveContext.access$000(this.this$0), DnsResolveContext.access$100(this.this$0), this.val$searchDomains));
            return;
        }
        if (this.searchDomainIdx >= this.val$searchDomains.length) {
            if (this.val$startWithoutSearchDomain) {
                this.val$promise.tryFailure(new DnsResolveContext$SearchDomainUnknownHostException(thCause, DnsResolveContext.access$000(this.this$0), DnsResolveContext.access$100(this.this$0), this.val$searchDomains));
                return;
            } else {
                DnsResolveContext dnsResolveContext = this.this$0;
                DnsResolveContext.access$200(dnsResolveContext, DnsResolveContext.access$000(dnsResolveContext), this.val$promise);
                return;
            }
        }
        Promise<List<T>> promiseNewPromise = this.this$0.parent.executor().newPromise();
        promiseNewPromise.addListener(this);
        DnsResolveContext dnsResolveContext2 = this.this$0;
        StringBuilder sb = new StringBuilder();
        sb.append(DnsResolveContext.access$000(this.this$0));
        sb.append('.');
        String[] strArr = this.val$searchDomains;
        int i = this.searchDomainIdx;
        this.searchDomainIdx = i + 1;
        sb.append(strArr[i]);
        dnsResolveContext2.doSearchDomainQuery(sb.toString(), promiseNewPromise);
    }
}
