package io.netty.util.internal;

import defpackage.gv;
import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultPriorityQueue$PriorityQueueIterator<T> implements Iterator<T> {
    private int index;
    final /* synthetic */ DefaultPriorityQueue this$0;

    private DefaultPriorityQueue$PriorityQueueIterator(DefaultPriorityQueue defaultPriorityQueue) {
        this.this$0 = defaultPriorityQueue;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.index < DefaultPriorityQueue.access$100(this.this$0);
    }

    /* JADX WARN: Incorrect return type in method signature: ()TT; */
    @Override // java.util.Iterator
    public PriorityQueueNode next() {
        if (this.index >= DefaultPriorityQueue.access$100(this.this$0)) {
            gv.a();
            return null;
        }
        PriorityQueueNode[] priorityQueueNodeArrAccess$200 = DefaultPriorityQueue.access$200(this.this$0);
        int i = this.index;
        this.index = i + 1;
        return priorityQueueNodeArrAccess$200[i];
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }

    public /* synthetic */ DefaultPriorityQueue$PriorityQueueIterator(DefaultPriorityQueue defaultPriorityQueue, DefaultPriorityQueue$1 defaultPriorityQueue$1) {
        this(defaultPriorityQueue);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return next();
    }
}
