package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RecvByteBufAllocator$DelegatingHandle implements RecvByteBufAllocator$Handle {
    private final RecvByteBufAllocator$Handle delegate;

    public RecvByteBufAllocator$DelegatingHandle(RecvByteBufAllocator$Handle recvByteBufAllocator$Handle) {
        this.delegate = (RecvByteBufAllocator$Handle) ObjectUtil.checkNotNull(recvByteBufAllocator$Handle, "delegate");
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public ByteBuf allocate(ByteBufAllocator byteBufAllocator) {
        return this.delegate.allocate(byteBufAllocator);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public int attemptedBytesRead() {
        return this.delegate.attemptedBytesRead();
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public boolean continueReading() {
        return this.delegate.continueReading();
    }

    public final RecvByteBufAllocator$Handle delegate() {
        return this.delegate;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public int guess() {
        return this.delegate.guess();
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void incMessagesRead(int i) {
        this.delegate.incMessagesRead(i);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public int lastBytesRead() {
        return this.delegate.lastBytesRead();
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void readComplete() {
        this.delegate.readComplete();
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void reset(ChannelConfig channelConfig) {
        this.delegate.reset(channelConfig);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void attemptedBytesRead(int i) {
        this.delegate.attemptedBytesRead(i);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public void lastBytesRead(int i) {
        this.delegate.lastBytesRead(i);
    }
}
