package com.google.common.collect;

import defpackage.co3;
import defpackage.ks1;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class z$h extends ks1 implements NavigableMap {
    public transient Comparator a;
    public transient Set b;
    public transient NavigableSet c;

    public static co3 f(Comparator comparator) {
        return co3.from(comparator).reverse();
    }

    public Set a() {
        return new z$h$a(this);
    }

    public abstract Iterator c();

    @Override // java.util.NavigableMap
    public Map$Entry ceilingEntry(Object obj) {
        return d().floorEntry(obj);
    }

    @Override // java.util.NavigableMap
    public Object ceilingKey(Object obj) {
        return d().floorKey(obj);
    }

    @Override // java.util.SortedMap
    public Comparator comparator() {
        Comparator comparator = this.a;
        if (comparator != null) {
            return comparator;
        }
        Comparator comparator2 = d().comparator();
        if (comparator2 == null) {
            comparator2 = co3.natural();
        }
        co3 co3VarF = f(comparator2);
        this.a = co3VarF;
        return co3VarF;
    }

    public abstract NavigableMap d();

    @Override // defpackage.ls1
    public /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // java.util.NavigableMap
    public NavigableSet descendingKeySet() {
        return d().navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public NavigableMap descendingMap() {
        return d();
    }

    @Override // defpackage.ks1, java.util.Map, java.util.SortedMap
    public Set entrySet() {
        Set set = this.b;
        if (set != null) {
            return set;
        }
        Set setA = a();
        this.b = setA;
        return setA;
    }

    @Override // java.util.NavigableMap
    public Map$Entry firstEntry() {
        return d().lastEntry();
    }

    @Override // java.util.SortedMap
    public Object firstKey() {
        return d().lastKey();
    }

    @Override // java.util.NavigableMap
    public Map$Entry floorEntry(Object obj) {
        return d().ceilingEntry(obj);
    }

    @Override // java.util.NavigableMap
    public Object floorKey(Object obj) {
        return d().ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public NavigableMap headMap(Object obj, boolean z) {
        return d().tailMap(obj, z).descendingMap();
    }

    @Override // java.util.NavigableMap
    public Map$Entry higherEntry(Object obj) {
        return d().lowerEntry(obj);
    }

    @Override // java.util.NavigableMap
    public Object higherKey(Object obj) {
        return d().lowerKey(obj);
    }

    @Override // defpackage.ks1, java.util.Map, java.util.SortedMap
    public Set keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public Map$Entry lastEntry() {
        return d().firstEntry();
    }

    @Override // java.util.SortedMap
    public Object lastKey() {
        return d().firstKey();
    }

    @Override // java.util.NavigableMap
    public Map$Entry lowerEntry(Object obj) {
        return d().higherEntry(obj);
    }

    @Override // java.util.NavigableMap
    public Object lowerKey(Object obj) {
        return d().higherKey(obj);
    }

    @Override // java.util.NavigableMap
    public NavigableSet navigableKeySet() {
        NavigableSet navigableSet = this.c;
        if (navigableSet != null) {
            return navigableSet;
        }
        z$n z_n = new z$n(this);
        this.c = z_n;
        return z_n;
    }

    @Override // java.util.NavigableMap
    public Map$Entry pollFirstEntry() {
        return d().pollLastEntry();
    }

    @Override // java.util.NavigableMap
    public Map$Entry pollLastEntry() {
        return d().pollFirstEntry();
    }

    @Override // java.util.NavigableMap
    public NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return d().subMap(obj2, z2, obj, z).descendingMap();
    }

    @Override // java.util.NavigableMap
    public NavigableMap tailMap(Object obj, boolean z) {
        return d().headMap(obj, z).descendingMap();
    }

    @Override // defpackage.ls1
    public String toString() {
        return standardToString();
    }

    @Override // defpackage.ks1, java.util.Map, java.util.SortedMap
    public Collection values() {
        return new z$q(this);
    }

    @Override // defpackage.ks1, defpackage.ls1
    public final Map delegate() {
        return d();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }
}
