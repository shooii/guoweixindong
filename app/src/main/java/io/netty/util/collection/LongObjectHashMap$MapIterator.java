package io.netty.util.collection;

import defpackage.gv;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class LongObjectHashMap$MapIterator<V> implements Iterator<Map$Entry<Long, V>> {

    /* JADX WARN: Incorrect inner types in field signature: Lio/netty/util/collection/LongObjectHashMap<TV;>.PrimitiveIterator; */
    private final LongObjectHashMap$PrimitiveIterator iter;
    final /* synthetic */ LongObjectHashMap this$0;

    private LongObjectHashMap$MapIterator(LongObjectHashMap longObjectHashMap) {
        this.this$0 = longObjectHashMap;
        this.iter = new LongObjectHashMap$PrimitiveIterator(longObjectHashMap, null);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    public Map$Entry<Long, V> next() {
        if (hasNext()) {
            this.iter.next();
            return new LongObjectHashMap$MapEntry(this.this$0, LongObjectHashMap$PrimitiveIterator.access$1100(this.iter));
        }
        gv.a();
        return null;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iter.remove();
    }

    public /* synthetic */ LongObjectHashMap$MapIterator(LongObjectHashMap longObjectHashMap, LongObjectHashMap$1 longObjectHashMap$1) {
        this(longObjectHashMap);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
