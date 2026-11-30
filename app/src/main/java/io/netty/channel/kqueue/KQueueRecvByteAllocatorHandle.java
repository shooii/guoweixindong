package io.netty.channel.kqueue;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelConfig;
import io.netty.channel.RecvByteBufAllocator$DelegatingHandle;
import io.netty.channel.RecvByteBufAllocator$ExtendedHandle;
import io.netty.channel.unix.PreferredDirectByteBufAllocator;
import io.netty.util.UncheckedBooleanSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class KQueueRecvByteAllocatorHandle extends RecvByteBufAllocator$DelegatingHandle implements RecvByteBufAllocator$ExtendedHandle {
    private final UncheckedBooleanSupplier defaultMaybeMoreDataSupplier;
    private long numberBytesPending;
    private boolean overrideGuess;
    private final PreferredDirectByteBufAllocator preferredDirectByteBufAllocator;
    private boolean readEOF;

    public KQueueRecvByteAllocatorHandle(RecvByteBufAllocator$ExtendedHandle recvByteBufAllocator$ExtendedHandle) {
        super(recvByteBufAllocator$ExtendedHandle);
        this.preferredDirectByteBufAllocator = new PreferredDirectByteBufAllocator();
        this.defaultMaybeMoreDataSupplier = new KQueueRecvByteAllocatorHandle$1(this);
    }

    private int guess0() {
        return (int) Math.min(this.numberBytesPending, 2147483647L);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$DelegatingHandle, io.netty.channel.RecvByteBufAllocator$Handle
    public ByteBuf allocate(ByteBufAllocator byteBufAllocator) {
        this.preferredDirectByteBufAllocator.updateAllocator(byteBufAllocator);
        return this.overrideGuess ? this.preferredDirectByteBufAllocator.ioBuffer(guess0()) : delegate().allocate(this.preferredDirectByteBufAllocator);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$ExtendedHandle
    public boolean continueReading(UncheckedBooleanSupplier uncheckedBooleanSupplier) {
        return ((RecvByteBufAllocator$ExtendedHandle) delegate()).continueReading(uncheckedBooleanSupplier);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$DelegatingHandle, io.netty.channel.RecvByteBufAllocator$Handle
    public int guess() {
        return this.overrideGuess ? guess0() : delegate().guess();
    }

    public boolean isReadEOF() {
        return this.readEOF;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$DelegatingHandle, io.netty.channel.RecvByteBufAllocator$Handle
    public void lastBytesRead(int i) {
        this.numberBytesPending = i >= 0 ? Math.max(0L, this.numberBytesPending - ((long) i)) : 0L;
        delegate().lastBytesRead(i);
    }

    public boolean maybeMoreDataToRead() {
        return this.numberBytesPending != 0;
    }

    public void numberBytesPending(long j) {
        this.numberBytesPending = j;
    }

    public void readEOF() {
        this.readEOF = true;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$DelegatingHandle, io.netty.channel.RecvByteBufAllocator$Handle
    public void reset(ChannelConfig channelConfig) {
        this.overrideGuess = ((KQueueChannelConfig) channelConfig).getRcvAllocTransportProvidesGuess();
        delegate().reset(channelConfig);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$DelegatingHandle, io.netty.channel.RecvByteBufAllocator$Handle
    public boolean continueReading() {
        return continueReading(this.defaultMaybeMoreDataSupplier);
    }
}
