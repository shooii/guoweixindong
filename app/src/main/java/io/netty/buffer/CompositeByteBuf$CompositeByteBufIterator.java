package io.netty.buffer;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class CompositeByteBuf$CompositeByteBufIterator implements Iterator<ByteBuf> {
    private int index;
    private final int size;
    final /* synthetic */ CompositeByteBuf this$0;

    private CompositeByteBuf$CompositeByteBufIterator(CompositeByteBuf compositeByteBuf) {
        this.this$0 = compositeByteBuf;
        this.size = compositeByteBuf.numComponents();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.size > this.index;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public ByteBuf next() {
        if (this.size != this.this$0.numComponents()) {
            td.a();
            return null;
        }
        if (!hasNext()) {
            gv.a();
            return null;
        }
        try {
            CompositeByteBuf$Component[] compositeByteBuf$ComponentArrAccess$200 = CompositeByteBuf.access$200(this.this$0);
            int i = this.index;
            this.index = i + 1;
            return compositeByteBuf$ComponentArrAccess$200[i].slice();
        } catch (IndexOutOfBoundsException unused) {
            td.a();
            return null;
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Read-Only");
    }

    public /* synthetic */ CompositeByteBuf$CompositeByteBufIterator(CompositeByteBuf compositeByteBuf, CompositeByteBuf$1 compositeByteBuf$1) {
        this(compositeByteBuf);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ ByteBuf next() {
        return next();
    }
}
