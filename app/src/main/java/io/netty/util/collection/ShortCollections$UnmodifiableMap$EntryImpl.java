package io.netty.util.collection;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ShortCollections$UnmodifiableMap$EntryImpl<V> implements ShortObjectMap$PrimitiveEntry<V> {
    private final ShortObjectMap$PrimitiveEntry<V> entry;
    final /* synthetic */ ShortCollections$UnmodifiableMap this$0;

    public ShortCollections$UnmodifiableMap$EntryImpl(ShortCollections$UnmodifiableMap shortCollections$UnmodifiableMap, ShortObjectMap$PrimitiveEntry<V> shortObjectMap$PrimitiveEntry) {
        this.this$0 = shortCollections$UnmodifiableMap;
        this.entry = shortObjectMap$PrimitiveEntry;
    }

    @Override // io.netty.util.collection.ShortObjectMap$PrimitiveEntry
    public short key() {
        return this.entry.key();
    }

    @Override // io.netty.util.collection.ShortObjectMap$PrimitiveEntry
    public void setValue(V v) {
        throw new UnsupportedOperationException("setValue");
    }

    @Override // io.netty.util.collection.ShortObjectMap$PrimitiveEntry
    public V value() {
        return this.entry.value();
    }
}
