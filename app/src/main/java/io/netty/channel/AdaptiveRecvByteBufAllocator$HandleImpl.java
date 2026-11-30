package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AdaptiveRecvByteBufAllocator$HandleImpl extends DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle {
    private boolean decreaseNow;
    private int index;
    private final int maxIndex;
    private final int minIndex;
    private int nextReceiveBufferSize;
    final /* synthetic */ AdaptiveRecvByteBufAllocator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptiveRecvByteBufAllocator$HandleImpl(AdaptiveRecvByteBufAllocator adaptiveRecvByteBufAllocator, int i, int i2, int i3) {
        super(adaptiveRecvByteBufAllocator);
        this.this$0 = adaptiveRecvByteBufAllocator;
        this.minIndex = i;
        this.maxIndex = i2;
        this.index = AdaptiveRecvByteBufAllocator.access$000(i3);
        this.nextReceiveBufferSize = AdaptiveRecvByteBufAllocator.access$100()[this.index];
    }

    private void record(int i) {
        if (i > AdaptiveRecvByteBufAllocator.access$100()[Math.max(0, this.index - 1)]) {
            if (i >= this.nextReceiveBufferSize) {
                this.index = Math.min(this.index + 4, this.maxIndex);
                this.nextReceiveBufferSize = AdaptiveRecvByteBufAllocator.access$100()[this.index];
                this.decreaseNow = false;
                return;
            }
            return;
        }
        if (!this.decreaseNow) {
            this.decreaseNow = true;
            return;
        }
        this.index = Math.max(this.index - 1, this.minIndex);
        this.nextReceiveBufferSize = AdaptiveRecvByteBufAllocator.access$100()[this.index];
        this.decreaseNow = false;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public int guess() {
        return this.nextReceiveBufferSize;
    }

    @Override // io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle, io.netty.channel.RecvByteBufAllocator$Handle
    public void lastBytesRead(int i) {
        if (i == attemptedBytesRead()) {
            record(i);
        }
        super.lastBytesRead(i);
    }

    @Override // io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle, io.netty.channel.RecvByteBufAllocator$Handle
    public void readComplete() {
        record(totalBytesRead());
    }
}
