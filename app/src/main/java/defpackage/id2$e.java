package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class id2$e implements Iterator {
    public Iterator a;
    public Iterator b = id2.g();
    public Iterator c;
    public Deque d;

    public id2$e(Iterator it) {
        this.c = (Iterator) fw3.n(it);
    }

    public final Iterator a() {
        while (true) {
            Iterator it = this.c;
            if (it != null && it.hasNext()) {
                return this.c;
            }
            Deque deque = this.d;
            if (deque == null || deque.isEmpty()) {
                return null;
            }
            this.c = (Iterator) this.d.removeFirst();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (!((Iterator) fw3.n(this.b)).hasNext()) {
            Iterator itA = a();
            this.c = itA;
            if (itA == null) {
                return false;
            }
            Iterator it = (Iterator) itA.next();
            this.b = it;
            if (it instanceof id2$e) {
                id2$e id2_e = (id2$e) it;
                this.b = id2_e.b;
                Deque arrayDeque = this.d;
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    this.d = arrayDeque;
                }
                arrayDeque.addFirst(this.c);
                if (id2_e.d != null) {
                    while (!id2_e.d.isEmpty()) {
                        this.d.addFirst((Iterator) id2_e.d.removeLast());
                    }
                }
                this.c = id2_e.c;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        Iterator it = this.b;
        this.a = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        Iterator it = this.a;
        if (it == null) {
            uk5.a("no calls to next() since the last call to remove()");
        } else {
            it.remove();
            this.a = null;
        }
    }
}
