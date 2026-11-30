package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ol2$a$a implements ListIterator, yh2 {
    public final ol2$a a;
    public int b;
    public int c;
    public int d;

    public ol2$a$a(ol2$a ol2_a, int i) {
        ol2_a.getClass();
        this.a = ol2_a;
        this.b = i;
        this.c = -1;
        this.d = ol2$a.access$getModCount$p$s1462993667(ol2_a);
    }

    public final void a() {
        if (ol2.m273access$getModCount$p$s2084097795(ol2$a.access$getRoot$p(this.a)) == this.d) {
            return;
        }
        td.a();
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        a();
        ol2$a ol2_a = this.a;
        int i = this.b;
        this.b = i + 1;
        ol2_a.add(i, obj);
        this.c = -1;
        this.d = ol2$a.access$getModCount$p$s1462993667(this.a);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.b < ol2$a.access$getLength$p(this.a);
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        a();
        if (this.b >= ol2$a.access$getLength$p(this.a)) {
            gv.a();
            return null;
        }
        int i = this.b;
        this.b = i + 1;
        this.c = i;
        return ol2$a.access$getBacking$p(this.a)[ol2$a.access$getOffset$p(this.a) + this.c];
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.b;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        a();
        int i = this.b;
        if (i <= 0) {
            gv.a();
            return null;
        }
        int i2 = i - 1;
        this.b = i2;
        this.c = i2;
        return ol2$a.access$getBacking$p(this.a)[ol2$a.access$getOffset$p(this.a) + this.c];
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        a();
        int i = this.c;
        if (i == -1) {
            uk5.a("Call next() or previous() before removing element from the iterator.");
            return;
        }
        this.a.removeAt(i);
        this.b = this.c;
        this.c = -1;
        this.d = ol2$a.access$getModCount$p$s1462993667(this.a);
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        a();
        int i = this.c;
        if (i != -1) {
            this.a.set(i, obj);
        } else {
            uk5.a("Call next() or previous() before replacing element from the iterator.");
        }
    }
}
