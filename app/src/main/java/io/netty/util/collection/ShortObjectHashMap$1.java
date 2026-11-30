package io.netty.util.collection;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ShortObjectHashMap$1<V> implements Iterable<ShortObjectMap$PrimitiveEntry<V>> {
    final /* synthetic */ ShortObjectHashMap this$0;

    public ShortObjectHashMap$1(ShortObjectHashMap shortObjectHashMap) {
        this.this$0 = shortObjectHashMap;
    }

    @Override // java.lang.Iterable
    public Iterator<ShortObjectMap$PrimitiveEntry<V>> iterator() {
        return new ShortObjectHashMap$PrimitiveIterator(this.this$0, null);
    }
}
