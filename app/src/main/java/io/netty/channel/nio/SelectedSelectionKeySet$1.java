package io.netty.channel.nio;

import java.nio.channels.SelectionKey;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SelectedSelectionKeySet$1 implements Iterator<SelectionKey> {
    private int idx;
    final /* synthetic */ SelectedSelectionKeySet this$0;

    public SelectedSelectionKeySet$1(SelectedSelectionKeySet selectedSelectionKeySet) {
        this.this$0 = selectedSelectionKeySet;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.idx < this.this$0.size;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public SelectionKey next2() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        SelectionKey[] selectionKeyArr = this.this$0.keys;
        int i = this.idx;
        this.idx = i + 1;
        return selectionKeyArr[i];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ SelectionKey next() {
        return next2();
    }
}
