package io.netty.util.collection;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LongCollections$UnmodifiableMap$1<V> implements Iterable<LongObjectMap$PrimitiveEntry<V>> {
    final /* synthetic */ LongCollections$UnmodifiableMap this$0;

    public LongCollections$UnmodifiableMap$1(LongCollections$UnmodifiableMap longCollections$UnmodifiableMap) {
        this.this$0 = longCollections$UnmodifiableMap;
    }

    @Override // java.lang.Iterable
    public Iterator<LongObjectMap$PrimitiveEntry<V>> iterator() {
        LongCollections$UnmodifiableMap longCollections$UnmodifiableMap = this.this$0;
        return new LongCollections$UnmodifiableMap$IteratorImpl(longCollections$UnmodifiableMap, LongCollections$UnmodifiableMap.access$100(longCollections$UnmodifiableMap).entries().iterator());
    }
}
