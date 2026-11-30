package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class FixedRecvByteBufAllocator$HandleImpl extends DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle {
    private final int bufferSize;
    final /* synthetic */ FixedRecvByteBufAllocator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedRecvByteBufAllocator$HandleImpl(FixedRecvByteBufAllocator fixedRecvByteBufAllocator, int i) {
        super(fixedRecvByteBufAllocator);
        this.this$0 = fixedRecvByteBufAllocator;
        this.bufferSize = i;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public int guess() {
        return this.bufferSize;
    }
}
