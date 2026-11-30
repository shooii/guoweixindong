package io.netty.util.collection;

import defpackage.gv;
import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ShortCollections$UnmodifiableMap$IteratorImpl<V> implements Iterator<ShortObjectMap$PrimitiveEntry<V>> {
    final Iterator<ShortObjectMap$PrimitiveEntry<V>> iter;
    final /* synthetic */ ShortCollections$UnmodifiableMap this$0;

    public ShortCollections$UnmodifiableMap$IteratorImpl(ShortCollections$UnmodifiableMap shortCollections$UnmodifiableMap, Iterator<ShortObjectMap$PrimitiveEntry<V>> it) {
        this.this$0 = shortCollections$UnmodifiableMap;
        this.iter = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    public ShortObjectMap$PrimitiveEntry<V> next() {
        if (hasNext()) {
            return new ShortCollections$UnmodifiableMap$EntryImpl(this.this$0, this.iter.next());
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
