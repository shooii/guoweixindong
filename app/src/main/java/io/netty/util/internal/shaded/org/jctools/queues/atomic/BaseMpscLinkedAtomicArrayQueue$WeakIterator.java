package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import defpackage.gv;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BaseMpscLinkedAtomicArrayQueue$WeakIterator<E> implements Iterator<E> {
    private AtomicReferenceArray<E> currentBuffer;
    private int mask;
    private E nextElement;
    private long nextIndex;
    private final long pIndex;

    public BaseMpscLinkedAtomicArrayQueue$WeakIterator(AtomicReferenceArray<E> atomicReferenceArray, long j, long j2) {
        this.pIndex = j2 >> 1;
        this.nextIndex = j >> 1;
        setBuffer(atomicReferenceArray);
        this.nextElement = getNext();
    }

    private E getNext() {
        while (true) {
            long j = this.nextIndex;
            if (j >= this.pIndex) {
                break;
            }
            this.nextIndex = 1 + j;
            E e = (E) AtomicQueueUtil.lvRefElement(this.currentBuffer, AtomicQueueUtil.calcCircularRefElementOffset(j, this.mask));
            if (e != null) {
                if (e != BaseMpscLinkedAtomicArrayQueue.access$000()) {
                    return e;
                }
                Object objLvRefElement = AtomicQueueUtil.lvRefElement(this.currentBuffer, AtomicQueueUtil.calcRefElementOffset(this.mask + 1));
                if (objLvRefElement == BaseMpscLinkedAtomicArrayQueue.access$100() || objLvRefElement == null) {
                    break;
                }
                setBuffer((AtomicReferenceArray) objLvRefElement);
                E e2 = (E) AtomicQueueUtil.lvRefElement(this.currentBuffer, AtomicQueueUtil.calcCircularRefElementOffset(j, this.mask));
                if (e2 != null) {
                    return e2;
                }
            }
        }
        return null;
    }

    private void setBuffer(AtomicReferenceArray<E> atomicReferenceArray) {
        this.currentBuffer = atomicReferenceArray;
        this.mask = AtomicQueueUtil.length(atomicReferenceArray) - 2;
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
