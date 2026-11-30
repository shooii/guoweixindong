package io.netty.buffer;

import io.netty.util.internal.ReferenceCountUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AbstractReferenceCountedByteBuf$1 extends ReferenceCountUpdater<AbstractReferenceCountedByteBuf> {
    @Override // io.netty.util.internal.ReferenceCountUpdater
    public long unsafeOffset() {
        return AbstractReferenceCountedByteBuf.access$100();
    }

    @Override // io.netty.util.internal.ReferenceCountUpdater
    public AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> updater() {
        return AbstractReferenceCountedByteBuf.access$000();
    }
}
