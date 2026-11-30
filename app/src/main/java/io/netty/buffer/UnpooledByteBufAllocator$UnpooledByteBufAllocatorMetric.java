package io.netty.buffer;

import io.netty.util.internal.LongCounter;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric implements ByteBufAllocatorMetric {
    final LongCounter directCounter;
    final LongCounter heapCounter;

    private UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric() {
        this.directCounter = PlatformDependent.newLongCounter();
        this.heapCounter = PlatformDependent.newLongCounter();
    }

    public String toString() {
        return StringUtil.simpleClassName(this) + "(usedHeapMemory: " + usedHeapMemory() + "; usedDirectMemory: " + usedDirectMemory() + ')';
    }

    @Override // io.netty.buffer.ByteBufAllocatorMetric
    public long usedDirectMemory() {
        return this.directCounter.value();
    }

    @Override // io.netty.buffer.ByteBufAllocatorMetric
    public long usedHeapMemory() {
        return this.heapCounter.value();
    }

    public /* synthetic */ UnpooledByteBufAllocator$UnpooledByteBufAllocatorMetric(UnpooledByteBufAllocator$1 unpooledByteBufAllocator$1) {
        this();
    }
}
