package io.netty.util.collection;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CharObjectHashMap$2$1<V> implements Iterator<V> {

    /* JADX WARN: Incorrect inner types in field signature: Lio/netty/util/collection/CharObjectHashMap<TV;>.PrimitiveIterator; */
    final CharObjectHashMap$PrimitiveIterator iter;
    final /* synthetic */ CharObjectHashMap$2 this$1;

    public CharObjectHashMap$2$1(CharObjectHashMap$2 charObjectHashMap$2) {
        this.this$1 = charObjectHashMap$2;
        this.iter = new CharObjectHashMap$PrimitiveIterator(charObjectHashMap$2.this$0, null);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    public V next() {
        return this.iter.next().value();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iter.remove();
    }
}
