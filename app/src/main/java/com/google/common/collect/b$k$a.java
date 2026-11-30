package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$k$a implements Iterator {
    public final Iterator a;
    public final Collection b;
    public final /* synthetic */ b$k c;

    public b$k$a(b$k b_k) {
        this.c = b_k;
        Collection collection = b_k.b;
        this.b = collection;
        this.a = b.access$100(collection);
    }

    public Iterator a() {
        b();
        return this.a;
    }

    public void b() {
        this.c.g();
        if (this.c.b == this.b) {
            return;
        }
        td.a();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        b();
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        b();
        return this.a.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.a.remove();
        b.access$210(this.c.e);
        this.c.h();
    }

    public b$k$a(b$k b_k, Iterator it) {
        this.c = b_k;
        this.b = b_k.b;
        this.a = it;
    }
}
