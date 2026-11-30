package com.google.common.collect;

import defpackage.id2;
import java.util.Collection;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$c extends z$r {
    public final transient Map c;
    public final /* synthetic */ b d;

    public b$c(b bVar, Map map) {
        this.d = bVar;
        this.c = map;
    }

    @Override // com.google.common.collect.z$r
    public Set a() {
        return new b$c$a(this);
    }

    public Collection c(Object obj) {
        Collection<Object> collection = (Collection) z.s(this.c, obj);
        if (collection == null) {
            return null;
        }
        return this.d.wrapCollection(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (this.c == b.access$000(this.d)) {
            this.d.clear();
        } else {
            id2.c(new b$c$b(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return z.r(this.c, obj);
    }

    public Collection d(Object obj) {
        Collection<? extends Object> collection = (Collection) this.c.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection<Object> collectionCreateCollection = this.d.createCollection();
        collectionCreateCollection.addAll(collection);
        b.access$220(this.d, collection.size());
        collection.clear();
        return collectionCreateCollection;
    }

    public Map$Entry e(Map$Entry map$Entry) {
        Object key = map$Entry.getKey();
        return z.i(key, this.d.wrapCollection(key, (Collection) map$Entry.getValue()));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return this == obj || this.c.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return c(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.d.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object remove(Object obj) {
        return d(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.c.size();
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return this.c.toString();
    }
}
