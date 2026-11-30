package io.netty.util.collection;

import defpackage.gv;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CharObjectHashMap$MapIterator<V> implements Iterator<Map$Entry<Character, V>> {

    /* JADX WARN: Incorrect inner types in field signature: Lio/netty/util/collection/CharObjectHashMap<TV;>.PrimitiveIterator; */
    private final CharObjectHashMap$PrimitiveIterator iter;
    final /* synthetic */ CharObjectHashMap this$0;

    private CharObjectHashMap$MapIterator(CharObjectHashMap charObjectHashMap) {
        this.this$0 = charObjectHashMap;
        this.iter = new CharObjectHashMap$PrimitiveIterator(charObjectHashMap, null);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    public Map$Entry<Character, V> next() {
        if (hasNext()) {
            this.iter.next();
            return new CharObjectHashMap$MapEntry(this.this$0, CharObjectHashMap$PrimitiveIterator.access$1100(this.iter));
        }
        gv.a();
        return null;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iter.remove();
    }

    public /* synthetic */ CharObjectHashMap$MapIterator(CharObjectHashMap charObjectHashMap, CharObjectHashMap$1 charObjectHashMap$1) {
        this(charObjectHashMap);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
