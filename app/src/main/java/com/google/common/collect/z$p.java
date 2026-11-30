package com.google.common.collect;

import defpackage.fw3;
import defpackage.id2;
import defpackage.o53;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class z$p extends z$l {
    public final Map a;
    public final z$k b;

    public z$p(Map map, z$k z_k) {
        this.a = (Map) fw3.n(map);
        this.b = (z$k) fw3.n(z_k);
    }

    @Override // com.google.common.collect.z$l
    public Iterator a() {
        return id2.x(this.a.entrySet().iterator(), z.a(this.b));
    }

    @Override // com.google.common.collect.z$l, java.util.AbstractMap, java.util.Map
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Object obj2 = this.a.get(obj);
        if (obj2 != null || this.a.containsKey(obj)) {
            return this.b.a(obj, o53.a(obj2));
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.a.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (this.a.containsKey(obj)) {
            return this.b.a(obj, o53.a(this.a.remove(obj)));
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.a.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        return new z$q(this);
    }
}
