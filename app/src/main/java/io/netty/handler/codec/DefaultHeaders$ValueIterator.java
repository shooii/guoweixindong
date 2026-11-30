package io.netty.handler.codec;

import defpackage.gv;
import io.netty.util.internal.ObjectUtil;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHeaders$ValueIterator<V> implements Iterator<V> {
    private final int hash;
    private final K name;
    private DefaultHeaders$HeaderEntry<K, V> next;
    private DefaultHeaders$HeaderEntry<K, V> previous;
    private DefaultHeaders$HeaderEntry<K, V> removalPrevious;
    final /* synthetic */ DefaultHeaders this$0;

    /* JADX WARN: Type inference failed for: r0v1, types: [K, java.lang.Object] */
    public DefaultHeaders$ValueIterator(DefaultHeaders defaultHeaders, K k) {
        this.this$0 = defaultHeaders;
        this.name = ObjectUtil.checkNotNull(k, "name");
        int iHashCode = DefaultHeaders.access$100(defaultHeaders).hashCode(k);
        this.hash = iHashCode;
        calculateNext(DefaultHeaders.access$200(defaultHeaders)[DefaultHeaders.access$300(defaultHeaders, iHashCode)]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [io.netty.handler.codec.DefaultHeaders$HeaderEntry<K, V>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [io.netty.handler.codec.DefaultHeaders$HeaderEntry, io.netty.handler.codec.DefaultHeaders$HeaderEntry<K, V>] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    private void calculateNext(DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry) {
        for (?? r4 = defaultHeaders$HeaderEntry; r4 != 0; r4 = r4.next) {
            if (r4.hash == this.hash && DefaultHeaders.access$100(this.this$0).equals(this.name, r4.key)) {
                this.next = r4;
                return;
            }
        }
        this.next = null;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.next != null;
    }

    @Override // java.util.Iterator
    public V next() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry = this.previous;
        if (defaultHeaders$HeaderEntry != 0) {
            this.removalPrevious = defaultHeaders$HeaderEntry;
        }
        DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry2 = this.next;
        this.previous = defaultHeaders$HeaderEntry2;
        calculateNext(defaultHeaders$HeaderEntry2.next);
        return this.previous.value;
    }

    @Override // java.util.Iterator
    public void remove() {
        Map$Entry map$Entry = this.previous;
        if (map$Entry == null) {
            mq5.a();
        } else {
            this.removalPrevious = this.this$0.remove0(map$Entry, this.removalPrevious);
            this.previous = null;
        }
    }
}
