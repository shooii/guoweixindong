package io.netty.util.collection;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CharCollections$UnmodifiableMap$EntryImpl<V> implements CharObjectMap$PrimitiveEntry<V> {
    private final CharObjectMap$PrimitiveEntry<V> entry;
    final /* synthetic */ CharCollections$UnmodifiableMap this$0;

    public CharCollections$UnmodifiableMap$EntryImpl(CharCollections$UnmodifiableMap charCollections$UnmodifiableMap, CharObjectMap$PrimitiveEntry<V> charObjectMap$PrimitiveEntry) {
        this.this$0 = charCollections$UnmodifiableMap;
        this.entry = charObjectMap$PrimitiveEntry;
    }

    @Override // io.netty.util.collection.CharObjectMap$PrimitiveEntry
    public char key() {
        return this.entry.key();
    }

    @Override // io.netty.util.collection.CharObjectMap$PrimitiveEntry
    public void setValue(V v) {
        throw new UnsupportedOperationException("setValue");
    }

    @Override // io.netty.util.collection.CharObjectMap$PrimitiveEntry
    public V value() {
        return this.entry.value();
    }
}
