package io.netty.util.collection;

import defpackage.gv;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class IntObjectHashMap$MapIterator<V> implements Iterator<Map$Entry<Integer, V>> {

    /* JADX WARN: Incorrect inner types in field signature: Lio/netty/util/collection/IntObjectHashMap<TV;>.PrimitiveIterator; */
    private final IntObjectHashMap$PrimitiveIterator iter;
    final /* synthetic */ IntObjectHashMap this$0;

    private IntObjectHashMap$MapIterator(IntObjectHashMap intObjectHashMap) {
        this.this$0 = intObjectHashMap;
        this.iter = new IntObjectHashMap$PrimitiveIterator(intObjectHashMap, null);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    public Map$Entry<Integer, V> next() {
        if (hasNext()) {
            this.iter.next();
            return new IntObjectHashMap$MapEntry(this.this$0, IntObjectHashMap$PrimitiveIterator.access$1100(this.iter));
        }
        gv.a();
        return null;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iter.remove();
    }

    public /* synthetic */ IntObjectHashMap$MapIterator(IntObjectHashMap intObjectHashMap, IntObjectHashMap$1 intObjectHashMap$1) {
        this(intObjectHashMap);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
