package io.netty.handler.codec.dns;

import io.netty.channel.socket.DatagramPacket;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DatagramDnsQueryDecoder$1 implements DnsMessageUtil$DnsQueryFactory {
    final /* synthetic */ DatagramDnsQueryDecoder this$0;
    final /* synthetic */ DatagramPacket val$packet;

    public DatagramDnsQueryDecoder$1(DatagramDnsQueryDecoder datagramDnsQueryDecoder, DatagramPacket datagramPacket) {
        this.this$0 = datagramDnsQueryDecoder;
        this.val$packet = datagramPacket;
    }

    @Override // io.netty.handler.codec.dns.DnsMessageUtil$DnsQueryFactory
    public DnsQuery newQuery(int i, DnsOpCode dnsOpCode) {
        return new DatagramDnsQuery((InetSocketAddress) this.val$packet.sender(), (InetSocketAddress) this.val$packet.recipient(), i, dnsOpCode);
    }
}
