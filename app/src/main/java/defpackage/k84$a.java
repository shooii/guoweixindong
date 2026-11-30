package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class k84$a implements ListIterator, yh2 {
    public final ListIterator a;
    public final /* synthetic */ k84 b;

    public k84$a(k84 k84Var, int i) {
        this.b = k84Var;
        this.a = k84.a(k84Var).listIterator(nf0.I(k84Var, i));
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        this.a.add(obj);
        this.a.previous();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.a.hasPrevious();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.a.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        return this.a.previous();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return nf0.H(this.b, this.a.previousIndex());
    }

    @Override // java.util.ListIterator
    public Object previous() {
        return this.a.next();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return nf0.H(this.b, this.a.nextIndex());
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        this.a.remove();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        this.a.set(obj);
    }
}
