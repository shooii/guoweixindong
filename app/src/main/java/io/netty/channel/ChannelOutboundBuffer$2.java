package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ChannelOutboundBuffer$2 implements Runnable {
    final /* synthetic */ ChannelOutboundBuffer this$0;
    final /* synthetic */ ChannelPipeline val$pipeline;

    public ChannelOutboundBuffer$2(ChannelOutboundBuffer channelOutboundBuffer, ChannelPipeline channelPipeline) {
        this.this$0 = channelOutboundBuffer;
        this.val$pipeline = channelPipeline;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.val$pipeline.fireChannelWritabilityChanged();
    }
}
