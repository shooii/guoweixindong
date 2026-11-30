package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class PendingBytesTracker$ChannelOutboundBufferPendingBytesTracker extends PendingBytesTracker {
    private final ChannelOutboundBuffer buffer;

    public PendingBytesTracker$ChannelOutboundBufferPendingBytesTracker(ChannelOutboundBuffer channelOutboundBuffer, MessageSizeEstimator$Handle messageSizeEstimator$Handle) {
        super(messageSizeEstimator$Handle, null);
        this.buffer = channelOutboundBuffer;
    }

    @Override // io.netty.channel.PendingBytesTracker
    public void decrementPendingOutboundBytes(long j) {
        this.buffer.decrementPendingOutboundBytes(j);
    }

    @Override // io.netty.channel.PendingBytesTracker
    public void incrementPendingOutboundBytes(long j) {
        this.buffer.incrementPendingOutboundBytes(j);
    }
}
