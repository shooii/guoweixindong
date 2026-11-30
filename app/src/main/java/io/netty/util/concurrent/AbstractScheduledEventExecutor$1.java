package io.netty.util.concurrent;

import java.util.Comparator;
import java.util.concurrent.Delayed;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AbstractScheduledEventExecutor$1 implements Comparator<ScheduledFutureTask<?>> {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(ScheduledFutureTask<?> scheduledFutureTask, ScheduledFutureTask<?> scheduledFutureTask2) {
        return compare2(scheduledFutureTask, scheduledFutureTask2);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(ScheduledFutureTask<?> scheduledFutureTask, ScheduledFutureTask<?> scheduledFutureTask2) {
        return scheduledFutureTask.compareTo2((Delayed) scheduledFutureTask2);
    }
}
