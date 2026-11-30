package io.netty.util.collection;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CharObjectHashMap$1<V> implements Iterable<CharObjectMap$PrimitiveEntry<V>> {
    final /* synthetic */ CharObjectHashMap this$0;

    public CharObjectHashMap$1(CharObjectHashMap charObjectHashMap) {
        this.this$0 = charObjectHashMap;
    }

    @Override // java.lang.Iterable
    public Iterator<CharObjectMap$PrimitiveEntry<V>> iterator() {
        return new CharObjectHashMap$PrimitiveIterator(this.this$0, null);
    }
}
