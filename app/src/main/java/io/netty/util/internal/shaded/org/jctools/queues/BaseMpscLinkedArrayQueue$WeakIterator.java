package io.netty.util.internal.shaded.org.jctools.queues;

import defpackage.gv;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BaseMpscLinkedArrayQueue$WeakIterator<E> implements Iterator<E> {
    private E[] currentBuffer;
    private int mask;
    private E nextElement;
    private long nextIndex;
    private final long pIndex;

    public BaseMpscLinkedArrayQueue$WeakIterator(E[] eArr, long j, long j2) {
        this.pIndex = j2 >> 1;
        this.nextIndex = j >> 1;
        setBuffer(eArr);
        this.nextElement = getNext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private E getNext() {
        while (true) {
            long j = this.nextIndex;
            if (j >= this.pIndex) {
                break;
            }
            this.nextIndex = 1 + j;
            E e = (E) UnsafeRefArrayAccess.lvRefElement(this.currentBuffer, UnsafeRefArrayAccess.calcCircularRefElementOffset(j, this.mask));
            if (e != null) {
                if (e != BaseMpscLinkedArrayQueue.access$000()) {
                    return e;
                }
                Object objLvRefElement = UnsafeRefArrayAccess.lvRefElement(this.currentBuffer, UnsafeRefArrayAccess.calcRefElementOffset(this.mask + 1));
                if (objLvRefElement == BaseMpscLinkedArrayQueue.access$100() || objLvRefElement == null) {
                    break;
                }
                setBuffer((Object[]) objLvRefElement);
                E e2 = (E) UnsafeRefArrayAccess.lvRefElement(this.currentBuffer, UnsafeRefArrayAccess.calcCircularRefElementOffset(j, this.mask));
                if (e2 != null) {
                    return e2;
                }
            }
        }
        return null;
    }

    private void setBuffer(E[] eArr) {
        this.currentBuffer = eArr;
        this.mask = LinkedArrayQueueUtil.length(eArr) - 2;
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
