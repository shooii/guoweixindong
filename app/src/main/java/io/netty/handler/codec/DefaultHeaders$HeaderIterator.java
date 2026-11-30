package io.netty.handler.codec;

import defpackage.gv;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHeaders$HeaderIterator<K, V> implements Iterator<Map$Entry<K, V>> {
    private DefaultHeaders$HeaderEntry<K, V> current;
    final /* synthetic */ DefaultHeaders this$0;

    private DefaultHeaders$HeaderIterator(DefaultHeaders defaultHeaders) {
        this.this$0 = defaultHeaders;
        this.current = defaultHeaders.head;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.current.after != this.this$0.head;
    }

    @Override // java.util.Iterator
    public Map$Entry<K, V> next() {
        DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry = this.current.after;
        this.current = defaultHeaders$HeaderEntry;
        if (defaultHeaders$HeaderEntry != this.this$0.head) {
            return defaultHeaders$HeaderEntry;
        }
        gv.a();
        return null;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("read only");
    }

    public /* synthetic */ DefaultHeaders$HeaderIterator(DefaultHeaders defaultHeaders, DefaultHeaders$1 defaultHeaders$1) {
        this(defaultHeaders);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
