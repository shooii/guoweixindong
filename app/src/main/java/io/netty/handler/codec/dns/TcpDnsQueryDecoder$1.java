package io.netty.handler.codec.dns;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class TcpDnsQueryDecoder$1 implements DnsMessageUtil$DnsQueryFactory {
    final /* synthetic */ TcpDnsQueryDecoder this$0;

    public TcpDnsQueryDecoder$1(TcpDnsQueryDecoder tcpDnsQueryDecoder) {
        this.this$0 = tcpDnsQueryDecoder;
    }

    @Override // io.netty.handler.codec.dns.DnsMessageUtil$DnsQueryFactory
    public DnsQuery newQuery(int i, DnsOpCode dnsOpCode) {
        return new DefaultDnsQuery(i, dnsOpCode);
    }
}
