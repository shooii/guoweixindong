package io.netty.util.collection;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ShortObjectHashMap$KeySet$1 implements Iterator<Short> {
    private final Iterator<Map$Entry<Short, V>> iter;
    final /* synthetic */ ShortObjectHashMap$KeySet this$1;

    public ShortObjectHashMap$KeySet$1(ShortObjectHashMap$KeySet shortObjectHashMap$KeySet) {
        this.this$1 = shortObjectHashMap$KeySet;
        this.iter = ShortObjectHashMap.access$500(shortObjectHashMap$KeySet.this$0).iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public Short next2() {
        return (Short) ((Map$Entry) this.iter.next()).getKey();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iter.remove();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Short next() {
        return next2();
    }
}
