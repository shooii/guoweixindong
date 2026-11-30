package io.netty.util.collection;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class IntObjectHashMap$1<V> implements Iterable<IntObjectMap$PrimitiveEntry<V>> {
    final /* synthetic */ IntObjectHashMap this$0;

    public IntObjectHashMap$1(IntObjectHashMap intObjectHashMap) {
        this.this$0 = intObjectHashMap;
    }

    @Override // java.lang.Iterable
    public Iterator<IntObjectMap$PrimitiveEntry<V>> iterator() {
        return new IntObjectHashMap$PrimitiveIterator(this.this$0, null);
    }
}
