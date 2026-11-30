package io.netty.util.collection;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ByteObjectHashMap$KeySet$1 implements Iterator<Byte> {
    private final Iterator<Map$Entry<Byte, V>> iter;
    final /* synthetic */ ByteObjectHashMap$KeySet this$1;

    public ByteObjectHashMap$KeySet$1(ByteObjectHashMap$KeySet byteObjectHashMap$KeySet) {
        this.this$1 = byteObjectHashMap$KeySet;
        this.iter = ByteObjectHashMap.access$500(byteObjectHashMap$KeySet.this$0).iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iter.hasNext();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public Byte next() {
        return (Byte) ((Map$Entry) this.iter.next()).getKey();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.iter.remove();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Byte next() {
        return next();
    }
}
