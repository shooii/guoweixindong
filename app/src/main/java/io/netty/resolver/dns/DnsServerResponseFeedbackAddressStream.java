package io.netty.resolver.dns;

import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface DnsServerResponseFeedbackAddressStream extends DnsServerAddressStream {
    void feedbackFailure(InetSocketAddress inetSocketAddress, Throwable th, long j);

    void feedbackSuccess(InetSocketAddress inetSocketAddress, long j);
}
