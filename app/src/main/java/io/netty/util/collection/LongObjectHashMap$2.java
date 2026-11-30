package io.netty.util.collection;

import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LongObjectHashMap$2<V> extends AbstractCollection<V> {
    final /* synthetic */ LongObjectHashMap this$0;

    public LongObjectHashMap$2(LongObjectHashMap longObjectHashMap) {
        this.this$0 = longObjectHashMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<V> iterator() {
        return new LongObjectHashMap$2$1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return LongObjectHashMap.access$300(this.this$0);
    }
}
