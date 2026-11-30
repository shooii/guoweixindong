package com.google.common.collect;

import defpackage.e65;
import defpackage.id2;
import java.util.Iterator;
import java.util.Map$Entry;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class s$a extends e65 {
    public final Iterator a;
    public Object b = null;
    public Iterator c = id2.g();
    public final /* synthetic */ s d;

    public s$a(s sVar) {
        this.d = sVar;
        this.a = sVar.map.entrySet().iterator();
    }

    public Map$Entry a() {
        if (!this.c.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) this.a.next();
            this.b = map$Entry.getKey();
            this.c = ((o) map$Entry.getValue()).iterator();
        }
        Object obj = this.b;
        Objects.requireNonNull(obj);
        return z.i(obj, this.c.next());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c.hasNext() || this.a.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return a();
    }
}
