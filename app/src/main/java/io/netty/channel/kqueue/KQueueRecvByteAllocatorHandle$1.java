package io.netty.channel.kqueue;

import io.netty.util.UncheckedBooleanSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KQueueRecvByteAllocatorHandle$1 implements UncheckedBooleanSupplier {
    final /* synthetic */ KQueueRecvByteAllocatorHandle this$0;

    public KQueueRecvByteAllocatorHandle$1(KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandle) {
        this.this$0 = kQueueRecvByteAllocatorHandle;
    }

    public boolean get() {
        return this.this$0.maybeMoreDataToRead();
    }
}
