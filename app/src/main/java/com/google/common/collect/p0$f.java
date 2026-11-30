package com.google.common.collect;

import defpackage.fw3;
import defpackage.id2;
import defpackage.ps1;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class p0$f extends ps1 implements NavigableSet, Serializable {
    private static final long serialVersionUID = 0;
    private final NavigableSet<Object> delegate;

    @CheckForNull
    private transient p0$f descendingSet;
    private final SortedSet<Object> unmodifiableDelegate;

    public p0$f(NavigableSet<Object> navigableSet) {
        this.delegate = (NavigableSet) fw3.n(navigableSet);
        this.unmodifiableDelegate = Collections.unmodifiableSortedSet(navigableSet);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object ceiling(Object obj) {
        return this.delegate.ceiling(obj);
    }

    @Override // defpackage.ls1
    public /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // java.util.NavigableSet
    public Iterator<Object> descendingIterator() {
        return id2.y(this.delegate.descendingIterator());
    }

    @Override // java.util.NavigableSet
    public NavigableSet<Object> descendingSet() {
        p0$f p0_f = this.descendingSet;
        if (p0_f != null) {
            return p0_f;
        }
        p0$f p0_f2 = new p0$f(this.delegate.descendingSet());
        this.descendingSet = p0_f2;
        p0_f2.descendingSet = this;
        return p0_f2;
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object floor(Object obj) {
        return this.delegate.floor(obj);
    }

    @Override // java.util.NavigableSet
    public NavigableSet<Object> headSet(Object obj, boolean z) {
        return p0.k(this.delegate.headSet(obj, z));
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object higher(Object obj) {
        return this.delegate.higher(obj);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object lower(Object obj) {
        return this.delegate.lower(obj);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public NavigableSet<Object> subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return p0.k(this.delegate.subSet(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableSet
    public NavigableSet<Object> tailSet(Object obj, boolean z) {
        return p0.k(this.delegate.tailSet(obj, z));
    }

    @Override // defpackage.gs1, defpackage.ls1
    public /* bridge */ /* synthetic */ Collection delegate() {
        return delegate();
    }

    @Override // defpackage.ns1, defpackage.gs1, defpackage.ls1
    public /* bridge */ /* synthetic */ Set delegate() {
        return delegate();
    }

    @Override // defpackage.ps1, defpackage.ns1, defpackage.gs1, defpackage.ls1
    public SortedSet<Object> delegate() {
        return this.unmodifiableDelegate;
    }
}
