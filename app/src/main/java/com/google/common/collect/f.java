package com.google.common.collect;

import defpackage.id2;
import java.util.Iterator;
import java.util.Map$Entry;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class f extends z$l implements NavigableMap {
    public abstract Iterator b();

    @Override // java.util.NavigableMap
    public Map$Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public Object ceilingKey(Object obj) {
        return z.m(ceilingEntry(obj));
    }

    @Override // java.util.NavigableMap
    public NavigableSet descendingKeySet() {
        return descendingMap().navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public NavigableMap descendingMap() {
        return new f$b(this, null);
    }

    @Override // java.util.NavigableMap
    public Map$Entry firstEntry() {
        return (Map$Entry) id2.m(a(), null);
    }

    @Override // java.util.SortedMap
    public Object firstKey() {
        Map$Entry map$EntryFirstEntry = firstEntry();
        if (map$EntryFirstEntry != null) {
            return map$EntryFirstEntry.getKey();
        }
        gv.a();
        return null;
    }

    @Override // java.util.NavigableMap
    public Map$Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public Object floorKey(Object obj) {
        return z.m(floorEntry(obj));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public Map$Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public Object higherKey(Object obj) {
        return z.m(higherEntry(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Set keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public Map$Entry lastEntry() {
        return (Map$Entry) id2.m(b(), null);
    }

    @Override // java.util.SortedMap
    public Object lastKey() {
        Map$Entry map$EntryLastEntry = lastEntry();
        if (map$EntryLastEntry != null) {
            return map$EntryLastEntry.getKey();
        }
        gv.a();
        return null;
    }

    @Override // java.util.NavigableMap
    public Map$Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public Object lowerKey(Object obj) {
        return z.m(lowerEntry(obj));
    }

    @Override // java.util.NavigableMap
    public NavigableSet navigableKeySet() {
        return new z$n(this);
    }

    @Override // java.util.NavigableMap
    public Map$Entry pollFirstEntry() {
        return (Map$Entry) id2.q(a());
    }

    @Override // java.util.NavigableMap
    public Map$Entry pollLastEntry() {
        return (Map$Entry) id2.q(b());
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
