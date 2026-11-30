package io.netty.channel.epoll;

import io.netty.util.UncheckedBooleanSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class EpollRecvByteAllocatorHandle$1 implements UncheckedBooleanSupplier {
    final /* synthetic */ EpollRecvByteAllocatorHandle this$0;

    public EpollRecvByteAllocatorHandle$1(EpollRecvByteAllocatorHandle epollRecvByteAllocatorHandle) {
        this.this$0 = epollRecvByteAllocatorHandle;
    }

    public boolean get() {
        return this.this$0.maybeMoreDataToRead();
    }
}
