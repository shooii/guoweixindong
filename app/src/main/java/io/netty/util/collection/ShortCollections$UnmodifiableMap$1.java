package io.netty.util.collection;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ShortCollections$UnmodifiableMap$1<V> implements Iterable<ShortObjectMap$PrimitiveEntry<V>> {
    final /* synthetic */ ShortCollections$UnmodifiableMap this$0;

    public ShortCollections$UnmodifiableMap$1(ShortCollections$UnmodifiableMap shortCollections$UnmodifiableMap) {
        this.this$0 = shortCollections$UnmodifiableMap;
    }

    @Override // java.lang.Iterable
    public Iterator<ShortObjectMap$PrimitiveEntry<V>> iterator() {
        ShortCollections$UnmodifiableMap shortCollections$UnmodifiableMap = this.this$0;
        return new ShortCollections$UnmodifiableMap$IteratorImpl(shortCollections$UnmodifiableMap, ShortCollections$UnmodifiableMap.access$100(shortCollections$UnmodifiableMap).entries().iterator());
    }
}
