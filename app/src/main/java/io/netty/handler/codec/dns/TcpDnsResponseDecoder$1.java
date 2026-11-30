package io.netty.handler.codec.dns;

import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class TcpDnsResponseDecoder$1 extends DnsResponseDecoder<SocketAddress> {
    final /* synthetic */ TcpDnsResponseDecoder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TcpDnsResponseDecoder$1(TcpDnsResponseDecoder tcpDnsResponseDecoder, DnsRecordDecoder dnsRecordDecoder) {
        super(dnsRecordDecoder);
        this.this$0 = tcpDnsResponseDecoder;
    }

    @Override // io.netty.handler.codec.dns.DnsResponseDecoder
    public DnsResponse newResponse(SocketAddress socketAddress, SocketAddress socketAddress2, int i, DnsOpCode dnsOpCode, DnsResponseCode dnsResponseCode) {
        return new DefaultDnsResponse(i, dnsOpCode, dnsResponseCode);
    }
}
