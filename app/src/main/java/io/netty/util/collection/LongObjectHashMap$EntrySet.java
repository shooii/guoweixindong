package io.netty.util.collection;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class LongObjectHashMap$EntrySet<V> extends AbstractSet<Map$Entry<Long, V>> {
    final /* synthetic */ LongObjectHashMap this$0;

    private LongObjectHashMap$EntrySet(LongObjectHashMap longObjectHashMap) {
        this.this$0 = longObjectHashMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Map$Entry<Long, V>> iterator() {
        return new LongObjectHashMap$MapIterator(this.this$0, null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.this$0.size();
    }

    public /* synthetic */ LongObjectHashMap$EntrySet(LongObjectHashMap longObjectHashMap, LongObjectHashMap$1 longObjectHashMap$1) {
        this(longObjectHashMap);
    }
}
