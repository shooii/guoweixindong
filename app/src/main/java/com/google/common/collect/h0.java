package com.google.common.collect;

import defpackage.co3;
import defpackage.e65;
import defpackage.fw3;
import defpackage.qt;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class h0 extends j {
    private static final long serialVersionUID = 0;
    private final g0 range;

    public h0(g0 g0Var, k kVar) {
        super(kVar);
        this.range = g0Var;
    }

    public static /* synthetic */ boolean access$000(Comparable comparable, Comparable comparable2) {
        return equalsOrThrow(comparable, comparable2);
    }

    private static boolean equalsOrThrow(Comparable<?> comparable, @CheckForNull Comparable<?> comparable2) {
        return comparable2 != null && g0.compareOrThrow(comparable, comparable2) == 0;
    }

    private j intersectionInCurrentDomain(g0 g0Var) {
        return this.range.isConnected(g0Var) ? j.create(this.range.intersection(g0Var), this.domain) : new l(this.domain);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return this.range.contains((Comparable) obj);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        return i.a(this, collection);
    }

    @Override // com.google.common.collect.v
    public p createAsList() {
        return this.domain.supportsFastOffset ? new h0$c(this) : super.createAsList();
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public e65 descendingIterator() {
        return new h0$b(this, last());
    }

    @Override // com.google.common.collect.v, java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            if (this.domain.equals(h0Var.domain)) {
                return first().equals(h0Var.first()) && last().equals(h0Var.last());
            }
        }
        return super.equals(obj);
    }

    @Override // com.google.common.collect.y, java.util.SortedSet
    public Comparable first() {
        Comparable comparableLeastValueAbove = this.range.lowerBound.leastValueAbove(this.domain);
        Objects.requireNonNull(comparableLeastValueAbove);
        return comparableLeastValueAbove;
    }

    @Override // com.google.common.collect.v, java.util.Collection, java.util.Set
    public int hashCode() {
        return p0.d(this);
    }

    @Override // com.google.common.collect.j
    public j headSetImpl(Comparable comparable, boolean z) {
        return intersectionInCurrentDomain(g0.upTo(comparable, qt.forBoolean(z)));
    }

    @Override // com.google.common.collect.y
    public int indexOf(@CheckForNull Object obj) {
        if (!contains(obj)) {
            return -1;
        }
        Objects.requireNonNull(obj);
        return (int) this.domain.distance(first(), (Comparable) obj);
    }

    @Override // com.google.common.collect.j
    public j intersection(j jVar) {
        fw3.n(jVar);
        fw3.d(this.domain.equals(jVar.domain));
        if (jVar.isEmpty()) {
            return jVar;
        }
        Comparable comparable = (Comparable) co3.natural().max(first(), (Comparable) jVar.first());
        Comparable comparable2 = (Comparable) co3.natural().min(last(), (Comparable) jVar.last());
        return comparable.compareTo(comparable2) <= 0 ? j.create(g0.closed(comparable, comparable2), this.domain) : new l(this.domain);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return false;
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public e65 iterator() {
        return new h0$a(this, first());
    }

    @Override // com.google.common.collect.y, java.util.SortedSet
    public Comparable last() {
        Comparable comparableGreatestValueBelow = this.range.upperBound.greatestValueBelow(this.domain);
        Objects.requireNonNull(comparableGreatestValueBelow);
        return comparableGreatestValueBelow;
    }

    @Override // com.google.common.collect.j
    public g0 range(qt qtVar, qt qtVar2) {
        return g0.create(this.range.lowerBound.withLowerBoundType(qtVar, this.domain), this.range.upperBound.withUpperBoundType(qtVar2, this.domain));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        long jDistance = this.domain.distance(first(), last());
        if (jDistance >= 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return ((int) jDistance) + 1;
    }

    @Override // com.google.common.collect.j
    public j subSetImpl(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        return (comparable.compareTo(comparable2) != 0 || z || z2) ? intersectionInCurrentDomain(g0.range(comparable, qt.forBoolean(z), comparable2, qt.forBoolean(z2))) : new l(this.domain);
    }

    @Override // com.google.common.collect.j
    public j tailSetImpl(Comparable comparable, boolean z) {
        return intersectionInCurrentDomain(g0.downTo(comparable, qt.forBoolean(z)));
    }

    @Override // com.google.common.collect.j, com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o
    public Object writeReplace() {
        return new h0$d(this.range, this.domain, null);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return descendingIterator();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // com.google.common.collect.j, com.google.common.collect.y
    public /* bridge */ /* synthetic */ y headSetImpl(Object obj, boolean z) {
        return headSetImpl((Comparable) obj, z);
    }

    @Override // com.google.common.collect.j, com.google.common.collect.y
    public /* bridge */ /* synthetic */ y tailSetImpl(Object obj, boolean z) {
        return tailSetImpl((Comparable) obj, z);
    }

    @Override // com.google.common.collect.y, java.util.SortedSet
    public /* bridge */ /* synthetic */ Object first() {
        return first();
    }

    @Override // com.google.common.collect.y, java.util.SortedSet
    public /* bridge */ /* synthetic */ Object last() {
        return last();
    }

    @Override // com.google.common.collect.j
    public g0 range() {
        qt qtVar = qt.CLOSED;
        return range(qtVar, qtVar);
    }

    @Override // com.google.common.collect.j, com.google.common.collect.y
    public /* bridge */ /* synthetic */ y subSetImpl(Object obj, boolean z, Object obj2, boolean z2) {
        return subSetImpl((Comparable) obj, z, (Comparable) obj2, z2);
    }
}
