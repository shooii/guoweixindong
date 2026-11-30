package io.netty.util.collection;

import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ShortObjectHashMap$MapEntry<V> implements Map$Entry<Short, V> {
    private final int entryIndex;
    final /* synthetic */ ShortObjectHashMap this$0;

    public ShortObjectHashMap$MapEntry(ShortObjectHashMap shortObjectHashMap, int i) {
        this.this$0 = shortObjectHashMap;
        this.entryIndex = i;
    }

    private void verifyExists() {
        if (ShortObjectHashMap.access$600(this.this$0)[this.entryIndex] != null) {
            return;
        }
        uk5.a("The map entry has been removed");
    }

    @Override // java.util.Map$Entry
    /* JADX INFO: renamed from: getKey, reason: avoid collision after fix types in other method */
    public Short getKey2() {
        verifyExists();
        return Short.valueOf(ShortObjectHashMap.access$800(this.this$0)[this.entryIndex]);
    }

    @Override // java.util.Map$Entry
    public V getValue() {
        verifyExists();
        return (V) ShortObjectHashMap.access$900(ShortObjectHashMap.access$600(this.this$0)[this.entryIndex]);
    }

    @Override // java.util.Map$Entry
    public V setValue(V v) {
        verifyExists();
        V v2 = (V) ShortObjectHashMap.access$900(ShortObjectHashMap.access$600(this.this$0)[this.entryIndex]);
        ShortObjectHashMap.access$600(this.this$0)[this.entryIndex] = ShortObjectHashMap.access$1000(v);
        return v2;
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ Short getKey() {
        return getKey2();
    }
}
