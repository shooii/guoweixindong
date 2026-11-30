package com.google.common.collect;

import defpackage.id2;
import defpackage.o53;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map$Entry;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class b$d implements Iterator {
    public final Iterator a;
    public Object b = null;
    public Collection c = null;
    public Iterator d = id2.i();
    public final /* synthetic */ b e;

    public b$d(b bVar) {
        this.e = bVar;
        this.a = b.access$000(bVar).entrySet().iterator();
    }

    public abstract Object a(Object obj, Object obj2);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext() || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.d.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) this.a.next();
            this.b = map$Entry.getKey();
            Collection collection = (Collection) map$Entry.getValue();
            this.c = collection;
            this.d = collection.iterator();
        }
        return a(o53.a(this.b), this.d.next());
    }

    @Override // java.util.Iterator
    public void remove() {
        this.d.remove();
        Collection collection = this.c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.a.remove();
        }
        b.access$210(this.e);
    }
}
