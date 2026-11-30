package io.netty.util.internal;

import java.util.concurrent.atomic.LongAdder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class LongAdderCounter extends LongAdder implements LongCounter {
    public long value() {
        return longValue();
    }
}
