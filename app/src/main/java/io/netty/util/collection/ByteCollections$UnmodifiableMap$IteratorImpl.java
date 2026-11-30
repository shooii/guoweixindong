package io.netty.util.collection;

import defpackage.gv;
import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ByteCollections$UnmodifiableMap$IteratorImpl<V> implements Iterator<ByteObjectMap$PrimitiveEntry<V>> {
    final Iterator<ByteObjectMap$PrimitiveEntry<V>> iter;
    final /* synthetic */ ByteCollections$UnmodifiableMap this$0;

    public ByteCollections$UnmodifiableMap$IteratorImpl(ByteCollections$UnmodifiableMap byteCollections$UnmodifiableMap, Iterator<ByteObjectMap$PrimitiveEntry<V>> it) {
        this.this$0 = byteCollections$UnmodifiableMap;
        this.iter = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    public ByteObjectMap$PrimitiveEntry<V> next() {
        if (hasNext()) {
            return new ByteCollections$UnmodifiableMap$EntryImpl(this.this$0, this.iter.next());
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
