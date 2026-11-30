package com.google.common.collect;

import defpackage.co3;
import defpackage.df0;
import defpackage.hd2;
import defpackage.rt3;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class s$c {
    public Map a;
    public Comparator b;
    public Comparator c;
    public int d = 4;

    public s$c(int i) {
        if (i > 0) {
            this.a = rt3.f(i);
        }
    }

    public s a() {
        Map map = this.a;
        if (map == null) {
            return q.of();
        }
        Collection collectionEntrySet = map.entrySet();
        Comparator comparator = this.b;
        if (comparator != null) {
            collectionEntrySet = co3.from(comparator).onKeys().immutableSortedCopy(collectionEntrySet);
        }
        return q.fromMapBuilderEntries(collectionEntrySet, this.c);
    }

    public s$c b(s$c s_c) {
        Map map = s_c.a;
        if (map != null) {
            for (Map$Entry map$Entry : map.entrySet()) {
                i(map$Entry.getKey(), ((o$b) map$Entry.getValue()).e());
            }
        }
        return this;
    }

    public Map c() {
        Map map = this.a;
        if (map != null) {
            return map;
        }
        Map mapE = rt3.e();
        this.a = mapE;
        return mapE;
    }

    public int d(int i, Iterable iterable) {
        return iterable instanceof Collection ? Math.max(i, ((Collection) iterable).size()) : i;
    }

    public o$b e(int i) {
        return p.builderWithExpectedSize(i);
    }

    public s$c f(Object obj, Object obj2) {
        df0.a(obj, obj2);
        o$b o_bE = (o$b) c().get(obj);
        if (o_bE == null) {
            o_bE = e(this.d);
            c().put(obj, o_bE);
        }
        o_bE.a(obj2);
        return this;
    }

    public s$c g(Map$Entry map$Entry) {
        return f(map$Entry.getKey(), map$Entry.getValue());
    }

    public s$c h(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            g((Map$Entry) it.next());
        }
        return this;
    }

    public s$c i(Object obj, Iterable iterable) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + hd2.o(iterable));
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            o$b o_bE = (o$b) c().get(obj);
            if (o_bE == null) {
                o_bE = e(d(this.d, iterable));
                c().put(obj, o_bE);
            }
            while (it.hasNext()) {
                Object next = it.next();
                df0.a(obj, next);
                o_bE.a(next);
            }
        }
        return this;
    }

    public s$c() {
    }
}
