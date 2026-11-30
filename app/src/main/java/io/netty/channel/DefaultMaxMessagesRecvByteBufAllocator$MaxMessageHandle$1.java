package io.netty.channel;

import io.netty.util.UncheckedBooleanSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle$1 implements UncheckedBooleanSupplier {
    final /* synthetic */ DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle this$1;

    public DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle$1(DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle defaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle) {
        this.this$1 = defaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;
    }

    public boolean get() {
        return DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.access$100(this.this$1) == DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle.access$200(this.this$1);
    }
}
