package io.netty.util.collection;

import defpackage.gv;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ShortObjectHashMap$MapIterator<V> implements Iterator<Map$Entry<Short, V>> {

    /* JADX WARN: Incorrect inner types in field signature: Lio/netty/util/collection/ShortObjectHashMap<TV;>.PrimitiveIterator; */
    private final ShortObjectHashMap$PrimitiveIterator iter;
    final /* synthetic */ ShortObjectHashMap this$0;

    private ShortObjectHashMap$MapIterator(ShortObjectHashMap shortObjectHashMap) {
        this.this$0 = shortObjectHashMap;
        this.iter = new ShortObjectHashMap$PrimitiveIterator(shortObjectHashMap, null);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    public Map$Entry<Short, V> next() {
        if (hasNext()) {
            this.iter.next();
            return new ShortObjectHashMap$MapEntry(this.this$0, ShortObjectHashMap$PrimitiveIterator.access$1100(this.iter));
        }
        gv.a();
        return null;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iter.remove();
    }

    public /* synthetic */ ShortObjectHashMap$MapIterator(ShortObjectHashMap shortObjectHashMap, ShortObjectHashMap$1 shortObjectHashMap$1) {
        this(shortObjectHashMap);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
