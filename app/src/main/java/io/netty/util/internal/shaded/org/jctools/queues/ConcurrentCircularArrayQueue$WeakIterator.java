package io.netty.util.internal.shaded.org.jctools.queues;

import defpackage.gv;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ConcurrentCircularArrayQueue$WeakIterator<E> implements Iterator<E> {
    private final E[] buffer;
    private final long mask;
    private E nextElement = getNext();
    private long nextIndex;
    private final long pIndex;

    public ConcurrentCircularArrayQueue$WeakIterator(long j, long j2, long j3, E[] eArr) {
        this.nextIndex = j;
        this.pIndex = j2;
        this.mask = j3;
        this.buffer = eArr;
    }

    private E getNext() {
        E e;
        do {
            long j = this.nextIndex;
            if (j >= this.pIndex) {
                return null;
            }
            this.nextIndex = 1 + j;
            e = (E) UnsafeRefArrayAccess.lvRefElement(this.buffer, UnsafeRefArrayAccess.calcCircularRefElementOffset(j, this.mask));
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
