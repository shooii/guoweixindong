package io.netty.util.collection;

import defpackage.gv;
import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CharObjectHashMap$PrimitiveIterator<V> implements Iterator<CharObjectMap$PrimitiveEntry<V>>, CharObjectMap$PrimitiveEntry<V> {
    private int entryIndex;
    private int nextIndex;
    private int prevIndex;
    final /* synthetic */ CharObjectHashMap this$0;

    private CharObjectHashMap$PrimitiveIterator(CharObjectHashMap charObjectHashMap) {
        this.this$0 = charObjectHashMap;
        this.prevIndex = -1;
        this.nextIndex = -1;
        this.entryIndex = -1;
    }

    public static /* synthetic */ int access$1100(CharObjectHashMap$PrimitiveIterator charObjectHashMap$PrimitiveIterator) {
        return charObjectHashMap$PrimitiveIterator.entryIndex;
    }

    private void scanNext() {
        do {
            int i = this.nextIndex + 1;
            this.nextIndex = i;
            if (i == CharObjectHashMap.access$600(this.this$0).length) {
                return;
            }
        } while (CharObjectHashMap.access$600(this.this$0)[this.nextIndex] == null);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.nextIndex == -1) {
            scanNext();
        }
        return this.nextIndex != CharObjectHashMap.access$600(this.this$0).length;
    }

    @Override // io.netty.util.collection.CharObjectMap$PrimitiveEntry
    public char key() {
        return CharObjectHashMap.access$800(this.this$0)[this.entryIndex];
    }

    @Override // java.util.Iterator
    public CharObjectMap$PrimitiveEntry<V> next() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        this.prevIndex = this.nextIndex;
        scanNext();
        this.entryIndex = this.prevIndex;
        return this;
    }

    @Override // java.util.Iterator
    public void remove() {
        int i = this.prevIndex;
        if (i == -1) {
            uk5.a("next must be called before each remove.");
            return;
        }
        if (CharObjectHashMap.access$700(this.this$0, i)) {
            this.nextIndex = this.prevIndex;
        }
        this.prevIndex = -1;
    }

    @Override // io.netty.util.collection.CharObjectMap$PrimitiveEntry
    public void setValue(V v) {
        CharObjectHashMap.access$600(this.this$0)[this.entryIndex] = CharObjectHashMap.access$1000(v);
    }

    @Override // io.netty.util.collection.CharObjectMap$PrimitiveEntry
    public V value() {
        return (V) CharObjectHashMap.access$900(CharObjectHashMap.access$600(this.this$0)[this.entryIndex]);
    }

    public /* synthetic */ CharObjectHashMap$PrimitiveIterator(CharObjectHashMap charObjectHashMap, CharObjectHashMap$1 charObjectHashMap$1) {
        this(charObjectHashMap);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
