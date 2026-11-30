package io.netty.util.collection;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ByteCollections$UnmodifiableMap$EntryImpl<V> implements ByteObjectMap$PrimitiveEntry<V> {
    private final ByteObjectMap$PrimitiveEntry<V> entry;
    final /* synthetic */ ByteCollections$UnmodifiableMap this$0;

    public ByteCollections$UnmodifiableMap$EntryImpl(ByteCollections$UnmodifiableMap byteCollections$UnmodifiableMap, ByteObjectMap$PrimitiveEntry<V> byteObjectMap$PrimitiveEntry) {
        this.this$0 = byteCollections$UnmodifiableMap;
        this.entry = byteObjectMap$PrimitiveEntry;
    }

    @Override // io.netty.util.collection.ByteObjectMap$PrimitiveEntry
    public byte key() {
        return this.entry.key();
    }

    @Override // io.netty.util.collection.ByteObjectMap$PrimitiveEntry
    public void setValue(V v) {
        throw new UnsupportedOperationException("setValue");
    }

    @Override // io.netty.util.collection.ByteObjectMap$PrimitiveEntry
    public V value() {
        return this.entry.value();
    }
}
