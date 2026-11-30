package io.netty.util.collection;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CharObjectHashMap$EntrySet<V> extends AbstractSet<Map$Entry<Character, V>> {
    final /* synthetic */ CharObjectHashMap this$0;

    private CharObjectHashMap$EntrySet(CharObjectHashMap charObjectHashMap) {
        this.this$0 = charObjectHashMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Map$Entry<Character, V>> iterator() {
        return new CharObjectHashMap$MapIterator(this.this$0, null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.this$0.size();
    }

    public /* synthetic */ CharObjectHashMap$EntrySet(CharObjectHashMap charObjectHashMap, CharObjectHashMap$1 charObjectHashMap$1) {
        this(charObjectHashMap);
    }
}
