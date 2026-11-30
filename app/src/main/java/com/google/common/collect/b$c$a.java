package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$c$a extends z$j {
    public final /* synthetic */ b$c a;

    public b$c$a(b$c b_c) {
        this.a = b_c;
    }

    @Override // com.google.common.collect.z$j
    public Map a() {
        return this.a;
    }

    @Override // com.google.common.collect.z$j, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return i.c(this.a.c.entrySet(), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new b$c$b(this.a);
    }

    @Override // com.google.common.collect.z$j, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map$Entry map$Entry = (Map$Entry) obj;
        Objects.requireNonNull(map$Entry);
        b.access$300(this.a.d, map$Entry.getKey());
        return true;
    }
}
