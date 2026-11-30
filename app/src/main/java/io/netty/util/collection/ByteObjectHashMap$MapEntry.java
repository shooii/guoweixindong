package io.netty.util.collection;

import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ByteObjectHashMap$MapEntry<V> implements Map$Entry<Byte, V> {
    private final int entryIndex;
    final /* synthetic */ ByteObjectHashMap this$0;

    public ByteObjectHashMap$MapEntry(ByteObjectHashMap byteObjectHashMap, int i) {
        this.this$0 = byteObjectHashMap;
        this.entryIndex = i;
    }

    private void verifyExists() {
        if (ByteObjectHashMap.access$600(this.this$0)[this.entryIndex] != null) {
            return;
        }
        uk5.a("The map entry has been removed");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map$Entry
    public Byte getKey() {
        verifyExists();
        return Byte.valueOf(ByteObjectHashMap.access$800(this.this$0)[this.entryIndex]);
    }

    @Override // java.util.Map$Entry
    public V getValue() {
        verifyExists();
        return (V) ByteObjectHashMap.access$900(ByteObjectHashMap.access$600(this.this$0)[this.entryIndex]);
    }

    @Override // java.util.Map$Entry
    public V setValue(V v) {
        verifyExists();
        V v2 = (V) ByteObjectHashMap.access$900(ByteObjectHashMap.access$600(this.this$0)[this.entryIndex]);
        ByteObjectHashMap.access$600(this.this$0)[this.entryIndex] = ByteObjectHashMap.access$1000(v);
        return v2;
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ Byte getKey() {
        return getKey();
    }
}
