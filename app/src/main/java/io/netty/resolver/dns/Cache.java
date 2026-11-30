package io.netty.resolver.dns;

import io.netty.channel.EventLoop;
import io.netty.util.internal.PlatformDependent;
import java.util.Iterator;
import java.util.List;
import java.util.Map$Entry;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
abstract class Cache<E> {
    private final ConcurrentMap<String, Cache<E>.Cache$Entries> resolveCache = PlatformDependent.newConcurrentHashMap();
    private static final AtomicReferenceFieldUpdater<Cache$Entries, ScheduledFuture> FUTURE_UPDATER = AtomicReferenceFieldUpdater.newUpdater(Cache$Entries.class, ScheduledFuture.class, "expirationFuture");
    private static final ScheduledFuture<?> CANCELLED = new Cache$1();
    static final int MAX_SUPPORTED_TTL_SECS = 63072000;

    public static /* synthetic */ AtomicReferenceFieldUpdater access$000() {
        return FUTURE_UPDATER;
    }

    public static /* synthetic */ ScheduledFuture access$100() {
        return CANCELLED;
    }

    public static /* synthetic */ ConcurrentMap access$200(Cache cache) {
        return cache.resolveCache;
    }

    public final void cache(String str, E e, int i, EventLoop eventLoop) {
        Cache<E>.Cache$Entries cache$EntriesPutIfAbsent;
        Cache<E>.Cache$Entries cache$Entries = this.resolveCache.get(str);
        if (cache$Entries == null && (cache$EntriesPutIfAbsent = this.resolveCache.putIfAbsent(str, (cache$Entries = new Cache$Entries(this, str)))) != null) {
            cache$Entries = cache$EntriesPutIfAbsent;
        }
        cache$Entries.add(e, i, eventLoop);
    }

    public final void clear() {
        while (!this.resolveCache.isEmpty()) {
            Iterator<Map$Entry<String, Cache<E>.Cache$Entries>> it = this.resolveCache.entrySet().iterator();
            while (it.hasNext()) {
                Map$Entry<String, Cache<E>.Cache$Entries> next = it.next();
                it.remove();
                next.getValue().clearAndCancel();
            }
        }
    }

    public abstract boolean equals(E e, E e2);

    public final List<? extends E> get(String str) {
        Cache<E>.Cache$Entries cache$Entries = this.resolveCache.get(str);
        if (cache$Entries == null) {
            return null;
        }
        return cache$Entries.get();
    }

    public abstract boolean shouldReplaceAll(E e);

    public final int size() {
        return this.resolveCache.size();
    }

    public final boolean clear(String str) {
        Cache<E>.Cache$Entries cache$EntriesRemove = this.resolveCache.remove(str);
        return cache$EntriesRemove != null && cache$EntriesRemove.clearAndCancel();
    }

    public void sortEntries(String str, List<E> list) {
    }
}
