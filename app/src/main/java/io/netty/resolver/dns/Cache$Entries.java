package io.netty.resolver.dns;

import io.netty.channel.EventLoop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Cache$Entries<E> extends AtomicReference<List<E>> implements Runnable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    volatile ScheduledFuture<?> expirationFuture;
    private final String hostname;
    final /* synthetic */ Cache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cache$Entries(Cache cache, String str) {
        super(Collections.EMPTY_LIST);
        this.this$0 = cache;
        this.hostname = str;
    }

    private void scheduleCacheExpirationIfNeeded(int i, EventLoop eventLoop) {
        while (true) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) Cache.access$000().get(this);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (scheduledFuture != null && scheduledFuture.getDelay(timeUnit) <= i) {
                return;
            }
            io.netty.util.concurrent.ScheduledFuture<?> scheduledFutureSchedule = eventLoop.schedule(this, i, timeUnit);
            if (j1.a(Cache.access$000(), this, scheduledFuture, scheduledFutureSchedule)) {
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    return;
                }
                return;
            }
            scheduledFutureSchedule.cancel(true);
        }
    }

    public void add(E e, int i, EventLoop eventLoop) {
        E e2;
        if (this.this$0.shouldReplaceAll(e)) {
            set(Collections.singletonList(e));
            scheduleCacheExpirationIfNeeded(i, eventLoop);
            return;
        }
        while (true) {
            List<E> list = get();
            if (!list.isEmpty()) {
                int i2 = 0;
                if (!this.this$0.shouldReplaceAll(list.get(0))) {
                    ArrayList arrayList = new ArrayList(list.size() + 1);
                    while (true) {
                        e2 = list.get(i2);
                        if (this.this$0.equals(e, e2)) {
                            arrayList.add(e);
                            while (true) {
                                i2++;
                                if (i2 >= list.size()) {
                                    break;
                                } else {
                                    arrayList.add(list.get(i2));
                                }
                            }
                        } else {
                            arrayList.add(e2);
                            i2++;
                            if (i2 >= list.size()) {
                                e2 = null;
                                break;
                            }
                        }
                    }
                    if (e2 == null) {
                        arrayList.add(e);
                    }
                    this.this$0.sortEntries(this.hostname, arrayList);
                    if (compareAndSet(list, Collections.unmodifiableList(arrayList))) {
                        scheduleCacheExpirationIfNeeded(i, eventLoop);
                        return;
                    }
                } else if (compareAndSet(list, Collections.singletonList(e))) {
                    scheduleCacheExpirationIfNeeded(i, eventLoop);
                    return;
                }
            } else if (compareAndSet(list, Collections.singletonList(e))) {
                scheduleCacheExpirationIfNeeded(i, eventLoop);
                return;
            }
        }
    }

    public boolean clearAndCancel() {
        if (getAndSet(Collections.EMPTY_LIST).isEmpty()) {
            return false;
        }
        ScheduledFuture scheduledFuture = (ScheduledFuture) Cache.access$000().getAndSet(this, Cache.access$100());
        if (scheduledFuture == null) {
            return true;
        }
        scheduledFuture.cancel(false);
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        Cache.access$200(this.this$0).remove(this.hostname, this);
        clearAndCancel();
    }
}
