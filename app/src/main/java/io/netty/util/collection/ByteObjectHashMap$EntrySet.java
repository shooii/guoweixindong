package io.netty.util.collection;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ByteObjectHashMap$EntrySet<V> extends AbstractSet<Map$Entry<Byte, V>> {
    final /* synthetic */ ByteObjectHashMap this$0;

    private ByteObjectHashMap$EntrySet(ByteObjectHashMap byteObjectHashMap) {
        this.this$0 = byteObjectHashMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Map$Entry<Byte, V>> iterator() {
        return new ByteObjectHashMap$MapIterator(this.this$0, null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.this$0.size();
    }

    public /* synthetic */ ByteObjectHashMap$EntrySet(ByteObjectHashMap byteObjectHashMap, ByteObjectHashMap$1 byteObjectHashMap$1) {
        this(byteObjectHashMap);
    }
}
