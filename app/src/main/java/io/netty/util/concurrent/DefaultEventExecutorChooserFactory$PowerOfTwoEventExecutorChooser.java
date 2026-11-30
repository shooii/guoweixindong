package io.netty.util.concurrent;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultEventExecutorChooserFactory$PowerOfTwoEventExecutorChooser implements EventExecutorChooserFactory$EventExecutorChooser {
    private final EventExecutor[] executors;
    private final AtomicInteger idx = new AtomicInteger();

    public DefaultEventExecutorChooserFactory$PowerOfTwoEventExecutorChooser(EventExecutor[] eventExecutorArr) {
        this.executors = eventExecutorArr;
    }

    @Override // io.netty.util.concurrent.EventExecutorChooserFactory$EventExecutorChooser
    public EventExecutor next() {
        return this.executors[(this.executors.length - 1) & this.idx.getAndIncrement()];
    }
}
