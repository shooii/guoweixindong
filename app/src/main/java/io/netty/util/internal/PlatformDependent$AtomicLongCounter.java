package io.netty.util.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PlatformDependent$AtomicLongCounter extends AtomicLong implements LongCounter {
    private static final long serialVersionUID = 4074772784610639305L;

    private PlatformDependent$AtomicLongCounter() {
    }

    public void add(long j) {
        addAndGet(j);
    }

    public void decrement() {
        decrementAndGet();
    }

    public void increment() {
        incrementAndGet();
    }

    public long value() {
        return get();
    }

    public /* synthetic */ PlatformDependent$AtomicLongCounter(PlatformDependent$1 platformDependent$1) {
        this();
    }
}
