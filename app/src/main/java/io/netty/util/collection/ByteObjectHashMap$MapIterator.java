package io.netty.util.collection;

import defpackage.gv;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: Add missing generic type declarations: [V] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ByteObjectHashMap$MapIterator<V> implements Iterator<Map$Entry<Byte, V>> {

    /* JADX WARN: Incorrect inner types in field signature: Lio/netty/util/collection/ByteObjectHashMap<TV;>.PrimitiveIterator; */
    private final ByteObjectHashMap$PrimitiveIterator iter;
    final /* synthetic */ ByteObjectHashMap this$0;

    private ByteObjectHashMap$MapIterator(ByteObjectHashMap byteObjectHashMap) {
        this.this$0 = byteObjectHashMap;
        this.iter = new ByteObjectHashMap$PrimitiveIterator(byteObjectHashMap, null);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    @Override // java.util.Iterator
    public Map$Entry<Byte, V> next() {
        if (hasNext()) {
            this.iter.next();
            return new ByteObjectHashMap$MapEntry(this.this$0, ByteObjectHashMap$PrimitiveIterator.access$1100(this.iter));
        }
        gv.a();
        return null;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iter.remove();
    }

    public /* synthetic */ ByteObjectHashMap$MapIterator(ByteObjectHashMap byteObjectHashMap, ByteObjectHashMap$1 byteObjectHashMap$1) {
        this(byteObjectHashMap);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
