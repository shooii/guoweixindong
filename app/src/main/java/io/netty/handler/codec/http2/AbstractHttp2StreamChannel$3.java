package io.netty.handler.codec.http2;

import io.netty.channel.Channel;
import io.netty.channel.DefaultChannelPipeline;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AbstractHttp2StreamChannel$3 extends DefaultChannelPipeline {
    final /* synthetic */ AbstractHttp2StreamChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractHttp2StreamChannel$3(AbstractHttp2StreamChannel abstractHttp2StreamChannel, Channel channel) {
        super(channel);
        this.this$0 = abstractHttp2StreamChannel;
    }

    public void decrementPendingOutboundBytes(long j) {
        AbstractHttp2StreamChannel.access$300(this.this$0, j, true);
    }

    public void incrementPendingOutboundBytes(long j) {
        AbstractHttp2StreamChannel.access$200(this.this$0, j, true);
    }
}
