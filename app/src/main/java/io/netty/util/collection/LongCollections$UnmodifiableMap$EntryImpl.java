package io.netty.util.collection;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LongCollections$UnmodifiableMap$EntryImpl<V> implements LongObjectMap$PrimitiveEntry<V> {
    private final LongObjectMap$PrimitiveEntry<V> entry;
    final /* synthetic */ LongCollections$UnmodifiableMap this$0;

    public LongCollections$UnmodifiableMap$EntryImpl(LongCollections$UnmodifiableMap longCollections$UnmodifiableMap, LongObjectMap$PrimitiveEntry<V> longObjectMap$PrimitiveEntry) {
        this.this$0 = longCollections$UnmodifiableMap;
        this.entry = longObjectMap$PrimitiveEntry;
    }

    @Override // io.netty.util.collection.LongObjectMap$PrimitiveEntry
    public long key() {
        return this.entry.key();
    }

    @Override // io.netty.util.collection.LongObjectMap$PrimitiveEntry
    public void setValue(V v) {
        throw new UnsupportedOperationException("setValue");
    }

    @Override // io.netty.util.collection.LongObjectMap$PrimitiveEntry
    public V value() {
        return this.entry.value();
    }
}
