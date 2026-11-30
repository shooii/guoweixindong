package io.netty.util.collection;

import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CharObjectHashMap$2<V> extends AbstractCollection<V> {
    final /* synthetic */ CharObjectHashMap this$0;

    public CharObjectHashMap$2(CharObjectHashMap charObjectHashMap) {
        this.this$0 = charObjectHashMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<V> iterator() {
        return new CharObjectHashMap$2$1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return CharObjectHashMap.access$300(this.this$0);
    }
}
