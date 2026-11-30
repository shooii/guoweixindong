package io.netty.resolver.dns;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsQueryContext$4 implements Runnable {
    final /* synthetic */ DnsQueryContext this$0;
    final /* synthetic */ long val$queryTimeoutMillis;

    public DnsQueryContext$4(DnsQueryContext dnsQueryContext, long j) {
        this.this$0 = dnsQueryContext;
        this.val$queryTimeoutMillis = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (DnsQueryContext.access$300(this.this$0).isDone()) {
            return;
        }
        this.this$0.tryFailure("query '" + DnsQueryContext.access$400(this.this$0) + "' via " + this.this$0.protocol() + " timed out after " + this.val$queryTimeoutMillis + " milliseconds", null, true);
    }
}
