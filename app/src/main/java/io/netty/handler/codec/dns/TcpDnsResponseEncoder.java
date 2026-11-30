package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler$Sharable;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.util.internal.ObjectUtil;
import java.util.List;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
@ChannelHandler$Sharable
public final class TcpDnsResponseEncoder extends MessageToMessageEncoder<DnsResponse> {
    private final DnsRecordEncoder encoder;

    public TcpDnsResponseEncoder(DnsRecordEncoder dnsRecordEncoder) {
        this.encoder = (DnsRecordEncoder) ObjectUtil.checkNotNull(dnsRecordEncoder, "encoder");
    }

    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    public void encode2(ChannelHandlerContext channelHandlerContext, DnsResponse dnsResponse, List<Object> list) throws Exception {
        ByteBuf byteBufIoBuffer = channelHandlerContext.alloc().ioBuffer(Segment.SHARE_MINIMUM);
        byteBufIoBuffer.writerIndex(byteBufIoBuffer.writerIndex() + 2);
        DnsMessageUtil.encodeDnsResponse(this.encoder, dnsResponse, byteBufIoBuffer);
        byteBufIoBuffer.setShort(0, byteBufIoBuffer.readableBytes() - 2);
        list.add(byteBufIoBuffer);
    }

    public TcpDnsResponseEncoder() {
        this(DnsRecordEncoder.DEFAULT);
    }

    @Override // io.netty.handler.codec.MessageToMessageEncoder
    public /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, DnsResponse dnsResponse, List list) throws Exception {
        encode2(channelHandlerContext, dnsResponse, (List<Object>) list);
    }
}
