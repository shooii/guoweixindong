package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class id2$g implements gq3 {
    public final Iterator a;
    public boolean b;
    public Object c;

    public id2$g(Iterator it) {
        this.a = (Iterator) fw3.n(it);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b || this.a.hasNext();
    }

    @Override // defpackage.gq3, java.util.Iterator
    public Object next() {
        if (!this.b) {
            return this.a.next();
        }
        Object objA = o53.a(this.c);
        this.b = false;
        this.c = null;
        return objA;
    }

    @Override // defpackage.gq3
    public Object peek() {
        if (!this.b) {
            this.c = this.a.next();
            this.b = true;
        }
        return o53.a(this.c);
    }

    @Override // java.util.Iterator
    public void remove() {
        fw3.t(!this.b, "Can't remove after you've peeked at next");
        this.a.remove();
    }
}
