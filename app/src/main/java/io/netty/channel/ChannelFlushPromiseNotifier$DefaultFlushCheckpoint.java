package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ChannelFlushPromiseNotifier$DefaultFlushCheckpoint implements ChannelFlushPromiseNotifier$FlushCheckpoint {
    private long checkpoint;
    private final ChannelPromise future;

    public ChannelFlushPromiseNotifier$DefaultFlushCheckpoint(long j, ChannelPromise channelPromise) {
        this.checkpoint = j;
        this.future = channelPromise;
    }

    @Override // io.netty.channel.ChannelFlushPromiseNotifier$FlushCheckpoint
    public long flushCheckpoint() {
        return this.checkpoint;
    }

    @Override // io.netty.channel.ChannelFlushPromiseNotifier$FlushCheckpoint
    public ChannelPromise promise() {
        return this.future;
    }

    @Override // io.netty.channel.ChannelFlushPromiseNotifier$FlushCheckpoint
    public void flushCheckpoint(long j) {
        this.checkpoint = j;
    }
}
