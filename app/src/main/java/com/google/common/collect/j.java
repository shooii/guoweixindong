package com.google.common.collect;

import defpackage.co3;
import defpackage.fw3;
import defpackage.qt;
import defpackage.rx0;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class j extends y {
    final k domain;

    public j(k kVar) {
        super(co3.natural());
        this.domain = kVar;
    }

    @Deprecated
    public static <E> y$a builder() {
        throw new UnsupportedOperationException();
    }

    public static j closed(int i, int i2) {
        return create(g0.closed(Integer.valueOf(i), Integer.valueOf(i2)), k.integers());
    }

    public static j closedOpen(int i, int i2) {
        return create(g0.closedOpen(Integer.valueOf(i), Integer.valueOf(i2)), k.integers());
    }

    public static <C extends Comparable> j create(g0 g0Var, k kVar) {
        fw3.n(g0Var);
        fw3.n(kVar);
        try {
            g0 g0VarIntersection = !g0Var.hasLowerBound() ? g0Var.intersection(g0.atLeast(kVar.minValue())) : g0Var;
            if (!g0Var.hasUpperBound()) {
                g0VarIntersection = g0VarIntersection.intersection(g0.atMost(kVar.maxValue()));
            }
            if (!g0VarIntersection.isEmpty()) {
                Comparable comparableLeastValueAbove = g0Var.lowerBound.leastValueAbove(kVar);
                Objects.requireNonNull(comparableLeastValueAbove);
                Comparable comparableGreatestValueBelow = g0Var.upperBound.greatestValueBelow(kVar);
                Objects.requireNonNull(comparableGreatestValueBelow);
                if (g0.compareOrThrow(comparableLeastValueAbove, comparableGreatestValueBelow) <= 0) {
                    return new h0(g0VarIntersection, kVar);
                }
            }
            return new l(kVar);
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // com.google.common.collect.y
    public y createDescendingSet() {
        return new rx0(this);
    }

    public j headSet(Comparable comparable) {
        return headSetImpl((Comparable) fw3.n(comparable), false);
    }

    public abstract j headSetImpl(Comparable comparable, boolean z);

    @Override // com.google.common.collect.y
    public /* bridge */ /* synthetic */ y headSetImpl(Object obj, boolean z) {
        return headSetImpl((Comparable) obj, z);
    }

    public abstract j intersection(j jVar);

    public abstract g0 range();

    public abstract g0 range(qt qtVar, qt qtVar2);

    public j subSet(Comparable comparable, Comparable comparable2) {
        fw3.n(comparable);
        fw3.n(comparable2);
        fw3.d(comparator().compare(comparable, comparable2) <= 0);
        return subSetImpl(comparable, true, comparable2, false);
    }

    public abstract j subSetImpl(Comparable comparable, boolean z, Comparable comparable2, boolean z2);

    @Override // com.google.common.collect.y
    public /* bridge */ /* synthetic */ y subSetImpl(Object obj, boolean z, Object obj2, boolean z2) {
        return subSetImpl((Comparable) obj, z, (Comparable) obj2, z2);
    }

    public j tailSet(Comparable comparable) {
        return tailSetImpl((Comparable) fw3.n(comparable), true);
    }

    public abstract j tailSetImpl(Comparable comparable, boolean z);

    @Override // com.google.common.collect.y
    public /* bridge */ /* synthetic */ y tailSetImpl(Object obj, boolean z) {
        return tailSetImpl((Comparable) obj, z);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return range().toString();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public /* bridge */ /* synthetic */ y headSet(Object obj, boolean z) {
        return headSet((Comparable) obj, z);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public /* bridge */ /* synthetic */ y tailSet(Object obj, boolean z) {
        return tailSet((Comparable) obj, z);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public /* bridge */ /* synthetic */ NavigableSet headSet(Object obj, boolean z) {
        return headSet((Comparable) obj, z);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public /* bridge */ /* synthetic */ NavigableSet tailSet(Object obj, boolean z) {
        return tailSet((Comparable) obj, z);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ SortedSet headSet(Object obj) {
        return headSet((Comparable) obj);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ SortedSet tailSet(Object obj) {
        return tailSet((Comparable) obj);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ y headSet(Object obj) {
        return headSet((Comparable) obj);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ y tailSet(Object obj) {
        return tailSet((Comparable) obj);
    }

    public j headSet(Comparable comparable, boolean z) {
        return headSetImpl((Comparable) fw3.n(comparable), z);
    }

    public j tailSet(Comparable comparable, boolean z) {
        return tailSetImpl((Comparable) fw3.n(comparable), z);
    }

    public static j closed(long j, long j2) {
        return create(g0.closed(Long.valueOf(j), Long.valueOf(j2)), k.longs());
    }

    public static j closedOpen(long j, long j2) {
        return create(g0.closedOpen(Long.valueOf(j), Long.valueOf(j2)), k.longs());
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public /* bridge */ /* synthetic */ y subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return subSet((Comparable) obj, z, (Comparable) obj2, z2);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public /* bridge */ /* synthetic */ NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return subSet((Comparable) obj, z, (Comparable) obj2, z2);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet((Comparable) obj, (Comparable) obj2);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet, java.util.SortedSet
    public /* bridge */ /* synthetic */ y subSet(Object obj, Object obj2) {
        return subSet((Comparable) obj, (Comparable) obj2);
    }

    public j subSet(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        fw3.n(comparable);
        fw3.n(comparable2);
        fw3.d(comparator().compare(comparable, comparable2) <= 0);
        return subSetImpl(comparable, z, comparable2, z2);
    }
}
