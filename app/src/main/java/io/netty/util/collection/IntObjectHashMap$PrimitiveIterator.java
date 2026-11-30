package io.netty.util.collection;

import defpackage.gv;
import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class IntObjectHashMap$PrimitiveIterator<V> implements Iterator<IntObjectMap$PrimitiveEntry<V>>, IntObjectMap$PrimitiveEntry<V> {
    private int entryIndex;
    private int nextIndex;
    private int prevIndex;
    final /* synthetic */ IntObjectHashMap this$0;

    private IntObjectHashMap$PrimitiveIterator(IntObjectHashMap intObjectHashMap) {
        this.this$0 = intObjectHashMap;
        this.prevIndex = -1;
        this.nextIndex = -1;
        this.entryIndex = -1;
    }

    public static /* synthetic */ int access$1100(IntObjectHashMap$PrimitiveIterator intObjectHashMap$PrimitiveIterator) {
        return intObjectHashMap$PrimitiveIterator.entryIndex;
    }

    private void scanNext() {
        do {
            int i = this.nextIndex + 1;
            this.nextIndex = i;
            if (i == IntObjectHashMap.access$600(this.this$0).length) {
                return;
            }
        } while (IntObjectHashMap.access$600(this.this$0)[this.nextIndex] == null);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.nextIndex == -1) {
            scanNext();
        }
        return this.nextIndex != IntObjectHashMap.access$600(this.this$0).length;
    }

    @Override // io.netty.util.collection.IntObjectMap$PrimitiveEntry
    public int key() {
        return IntObjectHashMap.access$800(this.this$0)[this.entryIndex];
    }

    @Override // java.util.Iterator
    public IntObjectMap$PrimitiveEntry<V> next() {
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
        if (IntObjectHashMap.access$700(this.this$0, i)) {
            this.nextIndex = this.prevIndex;
        }
        this.prevIndex = -1;
    }

    @Override // io.netty.util.collection.IntObjectMap$PrimitiveEntry
    public void setValue(V v) {
        IntObjectHashMap.access$600(this.this$0)[this.entryIndex] = IntObjectHashMap.access$1000(v);
    }

    @Override // io.netty.util.collection.IntObjectMap$PrimitiveEntry
    public V value() {
        return (V) IntObjectHashMap.access$900(IntObjectHashMap.access$600(this.this$0)[this.entryIndex]);
    }

    public /* synthetic */ IntObjectHashMap$PrimitiveIterator(IntObjectHashMap intObjectHashMap, IntObjectHashMap$1 intObjectHashMap$1) {
        this(intObjectHashMap);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
