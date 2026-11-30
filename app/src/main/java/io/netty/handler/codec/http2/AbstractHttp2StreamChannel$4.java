package io.netty.handler.codec.http2;

import io.netty.channel.ChannelPipeline;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AbstractHttp2StreamChannel$4 implements Runnable {
    final /* synthetic */ AbstractHttp2StreamChannel this$0;
    final /* synthetic */ ChannelPipeline val$pipeline;

    public AbstractHttp2StreamChannel$4(AbstractHttp2StreamChannel abstractHttp2StreamChannel, ChannelPipeline channelPipeline) {
        this.this$0 = abstractHttp2StreamChannel;
        this.val$pipeline = channelPipeline;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.val$pipeline.fireChannelWritabilityChanged();
    }
}
