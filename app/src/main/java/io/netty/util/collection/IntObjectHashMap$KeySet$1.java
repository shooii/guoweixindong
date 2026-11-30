package io.netty.util.collection;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class IntObjectHashMap$KeySet$1 implements Iterator<Integer> {
    private final Iterator<Map$Entry<Integer, V>> iter;
    final /* synthetic */ IntObjectHashMap$KeySet this$1;

    public IntObjectHashMap$KeySet$1(IntObjectHashMap$KeySet intObjectHashMap$KeySet) {
        this.this$1 = intObjectHashMap$KeySet;
        this.iter = IntObjectHashMap.access$500(intObjectHashMap$KeySet.this$0).iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public Integer next() {
        return (Integer) ((Map$Entry) this.iter.next()).getKey();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iter.remove();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Integer next() {
        return next();
    }
}
