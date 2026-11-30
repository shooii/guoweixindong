package io.netty.handler.codec.dns;

import java.net.InetSocketAddress;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DatagramDnsResponseDecoder$1 extends DnsResponseDecoder<InetSocketAddress> {
    final /* synthetic */ DatagramDnsResponseDecoder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatagramDnsResponseDecoder$1(DatagramDnsResponseDecoder datagramDnsResponseDecoder, DnsRecordDecoder dnsRecordDecoder) {
        super(dnsRecordDecoder);
        this.this$0 = datagramDnsResponseDecoder;
    }

    @Override // io.netty.handler.codec.dns.DnsResponseDecoder
    public /* bridge */ /* synthetic */ DnsResponse newResponse(SocketAddress socketAddress, SocketAddress socketAddress2, int i, DnsOpCode dnsOpCode, DnsResponseCode dnsResponseCode) throws Exception {
        return newResponse((InetSocketAddress) socketAddress, (InetSocketAddress) socketAddress2, i, dnsOpCode, dnsResponseCode);
    }

    public DnsResponse newResponse(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, int i, DnsOpCode dnsOpCode, DnsResponseCode dnsResponseCode) {
        return new DatagramDnsResponse(inetSocketAddress, inetSocketAddress2, i, dnsOpCode, dnsResponseCode);
    }
}
