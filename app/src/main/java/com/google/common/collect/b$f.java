package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map$Entry;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b$f extends b$i implements NavigableMap {
    public final /* synthetic */ b g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$f(b bVar, NavigableMap navigableMap) {
        super(bVar, navigableMap);
        this.g = bVar;
    }

    @Override // java.util.NavigableMap
    public Map$Entry ceilingEntry(Object obj) {
        Map$Entry map$EntryCeilingEntry = l().ceilingEntry(obj);
        if (map$EntryCeilingEntry == null) {
            return null;
        }
        return e(map$EntryCeilingEntry);
    }

    @Override // java.util.NavigableMap
    public Object ceilingKey(Object obj) {
        return l().ceilingKey(obj);
    }

    @Override // java.util.NavigableMap
    public NavigableSet descendingKeySet() {
        return descendingMap().navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public NavigableMap descendingMap() {
        return new b$f(this.g, l().descendingMap());
    }

    @Override // com.google.common.collect.b$i
    public /* bridge */ /* synthetic */ SortedSet f() {
        return i();
    }

    @Override // java.util.NavigableMap
    public Map$Entry firstEntry() {
        Map$Entry map$EntryFirstEntry = l().firstEntry();
        if (map$EntryFirstEntry == null) {
            return null;
        }
        return e(map$EntryFirstEntry);
    }

    @Override // java.util.NavigableMap
    public Map$Entry floorEntry(Object obj) {
        Map$Entry map$EntryFloorEntry = l().floorEntry(obj);
        if (map$EntryFloorEntry == null) {
            return null;
        }
        return e(map$EntryFloorEntry);
    }

    @Override // java.util.NavigableMap
    public Object floorKey(Object obj) {
        return l().floorKey(obj);
    }

    @Override // com.google.common.collect.b$i
    public /* bridge */ /* synthetic */ SortedSet g() {
        return keySet();
    }

    @Override // com.google.common.collect.b$i
    public /* bridge */ /* synthetic */ SortedMap h() {
        return l();
    }

    @Override // java.util.NavigableMap
    public NavigableMap headMap(Object obj, boolean z) {
        return new b$f(this.g, l().headMap(obj, z));
    }

    @Override // java.util.NavigableMap
    public Map$Entry higherEntry(Object obj) {
        Map$Entry map$EntryHigherEntry = l().higherEntry(obj);
        if (map$EntryHigherEntry == null) {
            return null;
        }
        return e(map$EntryHigherEntry);
    }

    @Override // java.util.NavigableMap
    public Object higherKey(Object obj) {
        return l().higherKey(obj);
    }

    public NavigableSet i() {
        return new b$g(this.g, l());
    }

    public NavigableMap j(Object obj) {
        return headMap(obj, false);
    }

    public Map$Entry k(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Map$Entry map$Entry = (Map$Entry) it.next();
        Collection<Object> collectionCreateCollection = this.g.createCollection();
        collectionCreateCollection.addAll((Collection) map$Entry.getValue());
        it.remove();
        return z.i(map$Entry.getKey(), this.g.unmodifiableCollectionSubclass(collectionCreateCollection));
    }

    @Override // com.google.common.collect.b$i, com.google.common.collect.b$c, java.util.AbstractMap, java.util.Map
    public NavigableSet keySet() {
        return (NavigableSet) super.g();
    }

    public NavigableMap l() {
        return (NavigableMap) super.h();
    }

    @Override // java.util.NavigableMap
    public Map$Entry lastEntry() {
        Map$Entry map$EntryLastEntry = l().lastEntry();
        if (map$EntryLastEntry == null) {
            return null;
        }
        return e(map$EntryLastEntry);
    }

    @Override // java.util.NavigableMap
    public Map$Entry lowerEntry(Object obj) {
        Map$Entry map$EntryLowerEntry = l().lowerEntry(obj);
        if (map$EntryLowerEntry == null) {
            return null;
        }
        return e(map$EntryLowerEntry);
    }

    @Override // java.util.NavigableMap
    public Object lowerKey(Object obj) {
        return l().lowerKey(obj);
    }

    public NavigableMap m(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    public NavigableMap n(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.NavigableMap
    public NavigableSet navigableKeySet() {
        return keySet();
    }

    @Override // java.util.NavigableMap
    public Map$Entry pollFirstEntry() {
        return k(entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public Map$Entry pollLastEntry() {
        return k(descendingMap().entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return new b$f(this.g, l().subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableMap
    public NavigableMap tailMap(Object obj, boolean z) {
        return new b$f(this.g, l().tailMap(obj, z));
    }

    @Override // com.google.common.collect.b$i, com.google.common.collect.b$c, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.common.collect.b$i, java.util.SortedMap, java.util.NavigableMap
    public /* bridge */ /* synthetic */ SortedMap headMap(Object obj) {
        return j(obj);
    }

    @Override // com.google.common.collect.b$i, java.util.SortedMap, java.util.NavigableMap
    public /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return m(obj, obj2);
    }

    @Override // com.google.common.collect.b$i, java.util.SortedMap, java.util.NavigableMap
    public /* bridge */ /* synthetic */ SortedMap tailMap(Object obj) {
        return n(obj);
    }
}
