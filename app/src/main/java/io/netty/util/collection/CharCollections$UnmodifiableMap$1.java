package io.netty.util.collection;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CharCollections$UnmodifiableMap$1<V> implements Iterable<CharObjectMap$PrimitiveEntry<V>> {
    final /* synthetic */ CharCollections$UnmodifiableMap this$0;

    public CharCollections$UnmodifiableMap$1(CharCollections$UnmodifiableMap charCollections$UnmodifiableMap) {
        this.this$0 = charCollections$UnmodifiableMap;
    }

    @Override // java.lang.Iterable
    public Iterator<CharObjectMap$PrimitiveEntry<V>> iterator() {
        CharCollections$UnmodifiableMap charCollections$UnmodifiableMap = this.this$0;
        return new CharCollections$UnmodifiableMap$IteratorImpl(charCollections$UnmodifiableMap, CharCollections$UnmodifiableMap.access$100(charCollections$UnmodifiableMap).entries().iterator());
    }
}
