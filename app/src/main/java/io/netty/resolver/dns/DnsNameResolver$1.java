package io.netty.resolver.dns;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.socket.DatagramPacket;
import io.netty.handler.codec.dns.DatagramDnsResponseDecoder;
import io.netty.handler.codec.dns.DnsResponse;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$1 extends DatagramDnsResponseDecoder {
    @Override // io.netty.handler.codec.dns.DatagramDnsResponseDecoder
    public DnsResponse decodeResponse(ChannelHandlerContext channelHandlerContext, DatagramPacket datagramPacket) throws Exception {
        DnsResponse dnsResponseDecodeResponse = super.decodeResponse(channelHandlerContext, datagramPacket);
        if (((ByteBuf) datagramPacket.content()).isReadable()) {
            dnsResponseDecodeResponse.setTruncated(true);
            if (DnsNameResolver.access$000().isDebugEnabled()) {
                DnsNameResolver.access$000().debug("{} RECEIVED: UDP truncated packet received, consider adjusting maxPayloadSize for the {}.", channelHandlerContext.channel(), StringUtil.simpleClassName((Class<?>) DnsNameResolver.class));
            }
        }
        return dnsResponseDecodeResponse;
    }
}
