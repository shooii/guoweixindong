package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.UncheckedBooleanSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class DefaultMaxBytesRecvByteBufAllocator$HandleImpl implements RecvByteBufAllocator$ExtendedHandle {
    private int attemptBytesRead;
    private int bytesToRead;
    private final UncheckedBooleanSupplier defaultMaybeMoreSupplier;
    private int individualReadMax;
    private int lastBytesRead;
    final /* synthetic */ DefaultMaxBytesRecvByteBufAllocator this$0;

    private DefaultMaxBytesRecvByteBufAllocator$HandleImpl(DefaultMaxBytesRecvByteBufAllocator defaultMaxBytesRecvByteBufAllocator) {
        this.this$0 = defaultMaxBytesRecvByteBufAllocator;
        this.defaultMaybeMoreSupplier = new DefaultMaxBytesRecvByteBufAllocator$HandleImpl$1(this);
    }

    public static /* synthetic */ int access$000(DefaultMaxBytesRecvByteBufAllocator$HandleImpl defaultMaxBytesRecvByteBufAllocator$HandleImpl) {
        return defaultMaxBytesRecvByteBufAllocator$HandleImpl.attemptBytesRead;
    }

    public static /* synthetic */ int access$100(DefaultMaxBytesRecvByteBufAllocator$HandleImpl defaultMaxBytesRecvByteBufAllocator$HandleImpl) {
        return defaultMaxBytesRecvByteBufAllocator$HandleImpl.lastBytesRead;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public ByteBuf allocate(ByteBufAllocator byteBufAllocator) {
        return byteBufAllocator.ioBuffer(guess());
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void attemptedBytesRead(int i) {
        this.attemptBytesRead = i;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$ExtendedHandle
    public boolean continueReading(UncheckedBooleanSupplier uncheckedBooleanSupplier) {
        return this.bytesToRead > 0 && uncheckedBooleanSupplier.get();
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public int guess() {
        return Math.min(this.individualReadMax, this.bytesToRead);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void lastBytesRead(int i) {
        this.lastBytesRead = i;
        this.bytesToRead -= i;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void reset(ChannelConfig channelConfig) {
        this.bytesToRead = this.this$0.maxBytesPerRead();
        this.individualReadMax = this.this$0.maxBytesPerIndividualRead();
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public int attemptedBytesRead() {
        return this.attemptBytesRead;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public int lastBytesRead() {
        return this.lastBytesRead;
    }

    public /* synthetic */ DefaultMaxBytesRecvByteBufAllocator$HandleImpl(DefaultMaxBytesRecvByteBufAllocator defaultMaxBytesRecvByteBufAllocator, DefaultMaxBytesRecvByteBufAllocator$1 defaultMaxBytesRecvByteBufAllocator$1) {
        this(defaultMaxBytesRecvByteBufAllocator);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public boolean continueReading() {
        return continueReading(this.defaultMaybeMoreSupplier);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void readComplete() {
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void incMessagesRead(int i) {
    }
}
