package io.netty.util.collection;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class IntCollections$UnmodifiableMap$EntryImpl<V> implements IntObjectMap$PrimitiveEntry<V> {
    private final IntObjectMap$PrimitiveEntry<V> entry;
    final /* synthetic */ IntCollections$UnmodifiableMap this$0;

    public IntCollections$UnmodifiableMap$EntryImpl(IntCollections$UnmodifiableMap intCollections$UnmodifiableMap, IntObjectMap$PrimitiveEntry<V> intObjectMap$PrimitiveEntry) {
        this.this$0 = intCollections$UnmodifiableMap;
        this.entry = intObjectMap$PrimitiveEntry;
    }

    @Override // io.netty.util.collection.IntObjectMap$PrimitiveEntry
    public int key() {
        return this.entry.key();
    }

    @Override // io.netty.util.collection.IntObjectMap$PrimitiveEntry
    public void setValue(V v) {
        throw new UnsupportedOperationException("setValue");
    }

    @Override // io.netty.util.collection.IntObjectMap$PrimitiveEntry
    public V value() {
        return this.entry.value();
    }
}
