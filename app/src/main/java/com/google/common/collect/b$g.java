package com.google.common.collect;

import defpackage.id2;
import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b$g extends b$j implements NavigableSet {
    public final /* synthetic */ b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$g(b bVar, NavigableMap navigableMap) {
        super(bVar, navigableMap);
        this.d = bVar;
    }

    @Override // com.google.common.collect.b$j
    public /* bridge */ /* synthetic */ SortedMap c() {
        return f();
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object obj) {
        return f().ceilingKey(obj);
    }

    public NavigableSet d(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    public Iterator descendingIterator() {
        return descendingSet().iterator();
    }

    @Override // java.util.NavigableSet
    public NavigableSet descendingSet() {
        return new b$g(this.d, f().descendingMap());
    }

    public NavigableMap f() {
        return (NavigableMap) super.c();
    }

    @Override // java.util.NavigableSet
    public Object floor(Object obj) {
        return f().floorKey(obj);
    }

    public NavigableSet g(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    public NavigableSet h(Object obj) {
        return tailSet(obj, true);
    }

    @Override // java.util.NavigableSet
    public NavigableSet headSet(Object obj, boolean z) {
        return new b$g(this.d, f().headMap(obj, z));
    }

    @Override // java.util.NavigableSet
    public Object higher(Object obj) {
        return f().higherKey(obj);
    }

    @Override // java.util.NavigableSet
    public Object lower(Object obj) {
        return f().lowerKey(obj);
    }

    @Override // java.util.NavigableSet
    public Object pollFirst() {
        return id2.q(iterator());
    }

    @Override // java.util.NavigableSet
    public Object pollLast() {
        return id2.q(descendingIterator());
    }

    @Override // java.util.NavigableSet
    public NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return new b$g(this.d, f().subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableSet
    public NavigableSet tailSet(Object obj, boolean z) {
        return new b$g(this.d, f().tailMap(obj, z));
    }

    @Override // com.google.common.collect.b$j, java.util.SortedSet, java.util.NavigableSet
    public /* bridge */ /* synthetic */ SortedSet headSet(Object obj) {
        return d(obj);
    }

    @Override // com.google.common.collect.b$j, java.util.SortedSet, java.util.NavigableSet
    public /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return g(obj, obj2);
    }

    @Override // com.google.common.collect.b$j, java.util.SortedSet, java.util.NavigableSet
    public /* bridge */ /* synthetic */ SortedSet tailSet(Object obj) {
        return h(obj);
    }
}
