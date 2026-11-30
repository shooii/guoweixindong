package io.netty.util.collection;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class LongObjectHashMap$KeySet extends AbstractSet<Long> {
    final /* synthetic */ LongObjectHashMap this$0;

    private LongObjectHashMap$KeySet(LongObjectHashMap longObjectHashMap) {
        this.this$0 = longObjectHashMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.this$0.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.this$0.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Long> iterator() {
        return new LongObjectHashMap$KeySet$1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.this$0.remove(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        Iterator it = this.this$0.entries().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (!collection.contains(Long.valueOf(((LongObjectMap$PrimitiveEntry) it.next()).key()))) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.this$0.size();
    }

    public /* synthetic */ LongObjectHashMap$KeySet(LongObjectHashMap longObjectHashMap, LongObjectHashMap$1 longObjectHashMap$1) {
        this(longObjectHashMap);
    }
}
