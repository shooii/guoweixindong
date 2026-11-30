package io.netty.channel.epoll;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.RecvByteBufAllocator$DelegatingHandle;
import io.netty.channel.RecvByteBufAllocator$ExtendedHandle;
import io.netty.channel.unix.PreferredDirectByteBufAllocator;
import io.netty.util.UncheckedBooleanSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
class EpollRecvByteAllocatorHandle extends RecvByteBufAllocator$DelegatingHandle implements RecvByteBufAllocator$ExtendedHandle {
    private final UncheckedBooleanSupplier defaultMaybeMoreDataSupplier;
    private boolean isEdgeTriggered;
    private final PreferredDirectByteBufAllocator preferredDirectByteBufAllocator;
    private boolean receivedRdHup;

    public EpollRecvByteAllocatorHandle(RecvByteBufAllocator$ExtendedHandle recvByteBufAllocator$ExtendedHandle) {
        super(recvByteBufAllocator$ExtendedHandle);
        this.preferredDirectByteBufAllocator = new PreferredDirectByteBufAllocator();
        this.defaultMaybeMoreDataSupplier = new EpollRecvByteAllocatorHandle$1(this);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$DelegatingHandle, io.netty.channel.RecvByteBufAllocator$Handle
    public final ByteBuf allocate(ByteBufAllocator byteBufAllocator) {
        this.preferredDirectByteBufAllocator.updateAllocator(byteBufAllocator);
        return delegate().allocate(this.preferredDirectByteBufAllocator);
    }

    @Override // io.netty.channel.RecvByteBufAllocator$ExtendedHandle
    public final boolean continueReading(UncheckedBooleanSupplier uncheckedBooleanSupplier) {
        return ((RecvByteBufAllocator$ExtendedHandle) delegate()).continueReading(uncheckedBooleanSupplier);
    }

    public final void edgeTriggered(boolean z) {
        this.isEdgeTriggered = z;
    }

    public final boolean isEdgeTriggered() {
        return this.isEdgeTriggered;
    }

    public final boolean isReceivedRdHup() {
        return this.receivedRdHup;
    }

    public boolean maybeMoreDataToRead() {
        if (!this.isEdgeTriggered || lastBytesRead() <= 0) {
            return !this.isEdgeTriggered && lastBytesRead() == attemptedBytesRead();
        }
        return true;
    }

    public final void receivedRdHup() {
        this.receivedRdHup = true;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$DelegatingHandle, io.netty.channel.RecvByteBufAllocator$Handle
    public final boolean continueReading() {
        return continueReading(this.defaultMaybeMoreDataSupplier);
    }
}
