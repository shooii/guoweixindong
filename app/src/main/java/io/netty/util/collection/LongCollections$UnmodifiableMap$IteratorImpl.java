package io.netty.util.collection;

import defpackage.gv;
import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LongCollections$UnmodifiableMap$IteratorImpl<V> implements Iterator<LongObjectMap$PrimitiveEntry<V>> {
    final Iterator<LongObjectMap$PrimitiveEntry<V>> iter;
    final /* synthetic */ LongCollections$UnmodifiableMap this$0;

    public LongCollections$UnmodifiableMap$IteratorImpl(LongCollections$UnmodifiableMap longCollections$UnmodifiableMap, Iterator<LongObjectMap$PrimitiveEntry<V>> it) {
        this.this$0 = longCollections$UnmodifiableMap;
        this.iter = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    public LongObjectMap$PrimitiveEntry<V> next() {
        if (hasNext()) {
            return new LongCollections$UnmodifiableMap$EntryImpl(this.this$0, this.iter.next());
        }
        gv.a();
        return null;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
