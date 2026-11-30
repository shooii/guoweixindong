package io.netty.channel;

import io.netty.util.UncheckedBooleanSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DefaultMaxBytesRecvByteBufAllocator$HandleImpl$1 implements UncheckedBooleanSupplier {
    final /* synthetic */ DefaultMaxBytesRecvByteBufAllocator$HandleImpl this$1;

    public DefaultMaxBytesRecvByteBufAllocator$HandleImpl$1(DefaultMaxBytesRecvByteBufAllocator$HandleImpl defaultMaxBytesRecvByteBufAllocator$HandleImpl) {
        this.this$1 = defaultMaxBytesRecvByteBufAllocator$HandleImpl;
    }

    public boolean get() {
        return DefaultMaxBytesRecvByteBufAllocator$HandleImpl.access$000(this.this$1) == DefaultMaxBytesRecvByteBufAllocator$HandleImpl.access$100(this.this$1);
    }
}
