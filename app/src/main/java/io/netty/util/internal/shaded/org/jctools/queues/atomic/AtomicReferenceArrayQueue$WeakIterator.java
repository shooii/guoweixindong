package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import defpackage.gv;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AtomicReferenceArrayQueue$WeakIterator<E> implements Iterator<E> {
    private final AtomicReferenceArray<E> buffer;
    private final int mask;
    private E nextElement = getNext();
    private long nextIndex;
    private final long pIndex;

    public AtomicReferenceArrayQueue$WeakIterator(long j, long j2, int i, AtomicReferenceArray<E> atomicReferenceArray) {
        this.nextIndex = j;
        this.pIndex = j2;
        this.mask = i;
        this.buffer = atomicReferenceArray;
    }

    private E getNext() {
        E e;
        int i = this.mask;
        AtomicReferenceArray<E> atomicReferenceArray = this.buffer;
        do {
            long j = this.nextIndex;
            if (j >= this.pIndex) {
                return null;
            }
            this.nextIndex = 1 + j;
            e = (E) AtomicQueueUtil.lvRefElement(atomicReferenceArray, AtomicQueueUtil.calcCircularRefElementOffset(j, i));
        } while (e == null);
        return e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.nextElement != null;
    }

    @Override // java.util.Iterator
    public E next() {
        E e = this.nextElement;
        if (e != null) {
            this.nextElement = getNext();
            return e;
        }
        gv.a();
        return null;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }
}
