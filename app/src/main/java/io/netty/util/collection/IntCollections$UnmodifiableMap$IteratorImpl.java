package io.netty.util.collection;

import defpackage.gv;
import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class IntCollections$UnmodifiableMap$IteratorImpl<V> implements Iterator<IntObjectMap$PrimitiveEntry<V>> {
    final Iterator<IntObjectMap$PrimitiveEntry<V>> iter;
    final /* synthetic */ IntCollections$UnmodifiableMap this$0;

    public IntCollections$UnmodifiableMap$IteratorImpl(IntCollections$UnmodifiableMap intCollections$UnmodifiableMap, Iterator<IntObjectMap$PrimitiveEntry<V>> it) {
        this.this$0 = intCollections$UnmodifiableMap;
        this.iter = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    public IntObjectMap$PrimitiveEntry<V> next() {
        if (hasNext()) {
            return new IntCollections$UnmodifiableMap$EntryImpl(this.this$0, this.iter.next());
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
