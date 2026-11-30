package io.netty.util.concurrent;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultEventExecutorChooserFactory$GenericEventExecutorChooser implements EventExecutorChooserFactory$EventExecutorChooser {
    private final EventExecutor[] executors;
    private final AtomicLong idx = new AtomicLong();

    public DefaultEventExecutorChooserFactory$GenericEventExecutorChooser(EventExecutor[] eventExecutorArr) {
        this.executors = eventExecutorArr;
    }

    @Override // io.netty.util.concurrent.EventExecutorChooserFactory$EventExecutorChooser
    public EventExecutor next() {
        return this.executors[(int) Math.abs(this.idx.getAndIncrement() % ((long) this.executors.length))];
    }
}
