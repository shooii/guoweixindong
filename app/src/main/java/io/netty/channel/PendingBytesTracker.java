package io.netty.channel;

import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
abstract class PendingBytesTracker implements MessageSizeEstimator$Handle {
    private final MessageSizeEstimator$Handle estimatorHandle;

    private PendingBytesTracker(MessageSizeEstimator$Handle messageSizeEstimator$Handle) {
        this.estimatorHandle = (MessageSizeEstimator$Handle) ObjectUtil.checkNotNull(messageSizeEstimator$Handle, "estimatorHandle");
    }

    public static PendingBytesTracker newTracker(Channel channel) {
        if (channel.pipeline() instanceof DefaultChannelPipeline) {
            return new PendingBytesTracker$DefaultChannelPipelinePendingBytesTracker((DefaultChannelPipeline) channel.pipeline());
        }
        ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = channel.unsafe().outboundBuffer();
        MessageSizeEstimator$Handle messageSizeEstimator$HandleNewHandle = channel.config().getMessageSizeEstimator().newHandle();
        return channelOutboundBufferOutboundBuffer == null ? new PendingBytesTracker$NoopPendingBytesTracker(messageSizeEstimator$HandleNewHandle) : new PendingBytesTracker$ChannelOutboundBufferPendingBytesTracker(channelOutboundBufferOutboundBuffer, messageSizeEstimator$HandleNewHandle);
    }

    public abstract void decrementPendingOutboundBytes(long j);

    public abstract void incrementPendingOutboundBytes(long j);

    @Override // io.netty.channel.MessageSizeEstimator$Handle
    public final int size(Object obj) {
        return this.estimatorHandle.size(obj);
    }

    public /* synthetic */ PendingBytesTracker(MessageSizeEstimator$Handle messageSizeEstimator$Handle, PendingBytesTracker$1 pendingBytesTracker$1) {
        this(messageSizeEstimator$Handle);
    }
}
