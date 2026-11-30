package com.google.common.collect;

import defpackage.fw3;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$e$a implements Iterator {
    public Map$Entry a;
    public final /* synthetic */ Iterator b;
    public final /* synthetic */ b$e c;

    public b$e$a(b$e b_e, Iterator it) {
        this.b = it;
        this.c = b_e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Map$Entry map$Entry = (Map$Entry) this.b.next();
        this.a = map$Entry;
        return map$Entry.getKey();
    }

    @Override // java.util.Iterator
    public void remove() {
        fw3.t(this.a != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.a.getValue();
        this.b.remove();
        b.access$220(this.c.b, collection.size());
        collection.clear();
        this.a = null;
    }
}
