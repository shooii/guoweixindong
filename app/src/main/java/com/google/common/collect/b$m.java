package com.google.common.collect;

import defpackage.id2;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$m extends b$o implements NavigableSet {
    public final /* synthetic */ b g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$m(b bVar, Object obj, NavigableSet navigableSet, b$k b_k) {
        super(bVar, obj, navigableSet, b_k);
        this.g = bVar;
    }

    @Override // java.util.NavigableSet
    public Object ceiling(Object obj) {
        return j().ceiling(obj);
    }

    @Override // java.util.NavigableSet
    public Iterator descendingIterator() {
        return new b$k$a(this, j().descendingIterator());
    }

    @Override // java.util.NavigableSet
    public NavigableSet descendingSet() {
        return m(j().descendingSet());
    }

    @Override // java.util.NavigableSet
    public Object floor(Object obj) {
        return j().floor(obj);
    }

    @Override // java.util.NavigableSet
    public NavigableSet headSet(Object obj, boolean z) {
        return m(j().headSet(obj, z));
    }

    @Override // java.util.NavigableSet
    public Object higher(Object obj) {
        return j().higher(obj);
    }

    @Override // com.google.common.collect.b$o
    public /* bridge */ /* synthetic */ SortedSet i() {
        return j();
    }

    public NavigableSet j() {
        return (NavigableSet) super.i();
    }

    @Override // java.util.NavigableSet
    public Object lower(Object obj) {
        return j().lower(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.common.collect.b$k] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final NavigableSet m(NavigableSet navigableSet) {
        b bVar = this.g;
        Object obj = this.a;
        b$k b_kC = c();
        ?? C = this;
        if (b_kC != null) {
            C = c();
        }
        return new b$m(bVar, obj, navigableSet, C);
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
        return m(j().subSet(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableSet
    public NavigableSet tailSet(Object obj, boolean z) {
        return m(j().tailSet(obj, z));
    }
}
