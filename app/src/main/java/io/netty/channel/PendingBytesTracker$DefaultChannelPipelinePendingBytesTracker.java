package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker extends PendingBytesTracker {
    private final DefaultChannelPipeline pipeline;

    public PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker(DefaultChannelPipeline defaultChannelPipeline) {
        super(defaultChannelPipeline.estimatorHandle(), null);
        this.pipeline = defaultChannelPipeline;
    }

    @Override // io.netty.channel.PendingBytesTracker
    public void decrementPendingOutboundBytes(long j) {
        this.pipeline.decrementPendingOutboundBytes(j);
    }

    @Override // io.netty.channel.PendingBytesTracker
    public void incrementPendingOutboundBytes(long j) {
        this.pipeline.incrementPendingOutboundBytes(j);
    }
}
