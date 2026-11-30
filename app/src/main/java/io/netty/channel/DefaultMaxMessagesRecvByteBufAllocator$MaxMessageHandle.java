package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.UncheckedBooleanSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle implements RecvByteBufAllocator$ExtendedHandle {
    private int attemptedBytesRead;
    private ChannelConfig config;
    private final UncheckedBooleanSupplier defaultMaybeMoreSupplier = new DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle$1(this);
    private int lastBytesRead;
    private int maxMessagePerRead;
    private final boolean respectMaybeMoreData;
    final /* synthetic */ DefaultMaxMessagesRecvByteBufAllocator this$0;
    private int totalBytesRead;
    private int totalMessages;

    public DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle(DefaultMaxMessagesRecvByteBufAllocator defaultMaxMessagesRecvByteBufAllocator) {
        this.this$0 = defaultMaxMessagesRecvByteBufAllocator;
        this.respectMaybeMoreData = DefaultMaxMessagesRecvByteBufAllocator.access$000(defaultMaxMessagesRecvByteBufAllocator);
    }

    public static /* synthetic */ int access$100(DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle defaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle) {
        return defaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.attemptedBytesRead;
    }

    public static /* synthetic */ int access$200(DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle defaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle) {
        return defaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.lastBytesRead;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public ByteBuf allocate(ByteBufAllocator byteBufAllocator) {
        return byteBufAllocator.ioBuffer(guess());
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public int attemptedBytesRead() {
        return this.attemptedBytesRead;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$ExtendedHandle
    public boolean continueReading(UncheckedBooleanSupplier uncheckedBooleanSupplier) {
        if (!this.config.isAutoRead()) {
            return false;
        }
        if ((!this.respectMaybeMoreData || uncheckedBooleanSupplier.get()) && this.totalMessages < this.maxMessagePerRead) {
            return DefaultMaxMessagesRecvByteBufAllocator.access$300(this.this$0) || this.totalBytesRead > 0;
        }
        return false;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public final void incMessagesRead(int i) {
        this.totalMessages += i;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void lastBytesRead(int i) {
        this.lastBytesRead = i;
        if (i > 0) {
            this.totalBytesRead += i;
        }
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void reset(ChannelConfig channelConfig) {
        this.config = channelConfig;
        this.maxMessagePerRead = this.this$0.maxMessagesPerRead();
        this.totalBytesRead = 0;
        this.totalMessages = 0;
    }

    public final int totalBytesRead() {
        int i = this.totalBytesRead;
        if (i < 0) {
            return Integer.MAX_VALUE;
        }
        return i;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void attemptedBytesRead(int i) {
        this.attemptedBytesRead = i;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public final int lastBytesRead() {
        return this.lastBytesRead;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void readComplete() {
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public boolean continueReading() {
        return continueReading(this.defaultMaybeMoreSupplier);
    }
}
