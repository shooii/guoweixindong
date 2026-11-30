package com.google.common.collect;

import defpackage.fw3;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$c$b implements Iterator {
    public final Iterator a;
    public Collection b;
    public final /* synthetic */ b$c c;

    public b$c$b(b$c b_c) {
        this.c = b_c;
        this.a = b_c.c.entrySet().iterator();
    }

    public Map$Entry a() {
        Map$Entry map$Entry = (Map$Entry) this.a.next();
        this.b = (Collection) map$Entry.getValue();
        return this.c.e(map$Entry);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.Iterator
    public void remove() {
        fw3.t(this.b != null, "no calls to next() since the last call to remove()");
        this.a.remove();
        b.access$220(this.c.d, this.b.size());
        this.b.clear();
        this.b = null;
    }
}
