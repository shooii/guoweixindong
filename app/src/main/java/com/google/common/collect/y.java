package com.google.common.collect;

import defpackage.a36;
import defpackage.ak4;
import defpackage.bk4;
import defpackage.co3;
import defpackage.d63;
import defpackage.e65;
import defpackage.fw3;
import defpackage.hd2;
import defpackage.id2;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class y extends v implements NavigableSet, ak4 {
    private static final long serialVersionUID = 912559;
    final transient Comparator<Object> comparator;

    @CheckForNull
    transient y descendingSet;

    public y(Comparator<Object> comparator) {
        this.comparator = comparator;
    }

    @Deprecated
    public static <E> y$a builder() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> y$a builderWithExpectedSize(int i) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> y construct(Comparator<? super E> comparator, int i, E... eArr) {
        if (i == 0) {
            return emptySet(comparator);
        }
        d63.c(eArr, i);
        Arrays.sort(eArr, 0, i, comparator);
        int i2 = 1;
        for (int i3 = 1; i3 < i; i3++) {
            a36 a36Var = (Object) eArr[i3];
            if (comparator.compare(a36Var, (Object) eArr[i2 - 1]) != 0) {
                eArr[i2] = a36Var;
                i2++;
            }
        }
        Arrays.fill(eArr, i2, i, (Object) null);
        if (i2 < eArr.length / 2) {
            eArr = (E[]) Arrays.copyOf(eArr, i2);
        }
        return new m0(p.asImmutableList(eArr, i2), comparator);
    }

    public static <E> y copyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        fw3.n(comparator);
        if (bk4.b(comparator, iterable) && (iterable instanceof y)) {
            y yVar = (y) iterable;
            if (!yVar.isPartialView()) {
                return yVar;
            }
        }
        Object[] objArrM = hd2.m(iterable);
        return construct(comparator, objArrM.length, objArrM);
    }

    public static <E> y copyOfSorted(SortedSet<E> sortedSet) {
        Comparator comparatorA = bk4.a(sortedSet);
        p pVarCopyOf = p.copyOf((Collection) sortedSet);
        return pVarCopyOf.isEmpty() ? emptySet(comparatorA) : new m0(pVarCopyOf, comparatorA);
    }

    public static <E> m0 emptySet(Comparator<? super E> comparator) {
        return co3.natural().equals(comparator) ? m0.NATURAL_EMPTY_SET : new m0(p.of(), comparator);
    }

    public static <E extends Comparable<?>> y$a naturalOrder() {
        return new y$a(co3.natural());
    }

    public static <E extends Comparable<? super E>> y of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        int length = eArr.length + 6;
        Comparable[] comparableArr = new Comparable[length];
        comparableArr[0] = e;
        comparableArr[1] = e2;
        comparableArr[2] = e3;
        comparableArr[3] = e4;
        comparableArr[4] = e5;
        comparableArr[5] = e6;
        System.arraycopy(eArr, 0, comparableArr, 6, eArr.length);
        return construct(co3.natural(), length, comparableArr);
    }

    public static <E> y$a orderedBy(Comparator<E> comparator) {
        return new y$a(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> y$a reverseOrder() {
        return new y$a(Collections.reverseOrder());
    }

    @Deprecated
    public static <E> Collector<E, ?, v> toImmutableSet() {
        throw new UnsupportedOperationException();
    }

    public static <E> Collector<E, ?, y> toImmutableSortedSet(Comparator<? super E> comparator) {
        return h.D(comparator);
    }

    @CheckForNull
    public Object ceiling(Object obj) {
        return hd2.e(tailSet(obj, true), null);
    }

    @Override // java.util.SortedSet, defpackage.ak4
    public Comparator<Object> comparator() {
        return this.comparator;
    }

    public abstract y createDescendingSet();

    public abstract e65 descendingIterator();

    public /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return descendingIterator();
    }

    @Override // java.util.NavigableSet
    public y descendingSet() {
        y yVar = this.descendingSet;
        if (yVar != null) {
            return yVar;
        }
        y yVarCreateDescendingSet = createDescendingSet();
        this.descendingSet = yVarCreateDescendingSet;
        yVarCreateDescendingSet.descendingSet = this;
        return yVarCreateDescendingSet;
    }

    public Object first() {
        return iterator().next();
    }

    @CheckForNull
    public Object floor(Object obj) {
        return id2.m(headSet(obj, true).descendingIterator(), null);
    }

    public y headSet(Object obj, boolean z) {
        return headSetImpl(fw3.n(obj), z);
    }

    public abstract y headSetImpl(Object obj, boolean z);

    @CheckForNull
    public Object higher(Object obj) {
        return hd2.e(tailSet(obj, false), null);
    }

    public abstract int indexOf(@CheckForNull Object obj);

    @Override // com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public abstract e65 iterator();

    @Override // com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    public Object last() {
        return descendingIterator().next();
    }

    @CheckForNull
    public Object lower(Object obj) {
        return id2.m(headSet(obj, false).descendingIterator(), null);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    @Deprecated
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    @Deprecated
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public y subSet(Object obj, boolean z, Object obj2, boolean z2) {
        fw3.n(obj);
        fw3.n(obj2);
        fw3.d(this.comparator.compare(obj, obj2) <= 0);
        return subSetImpl(obj, z, obj2, z2);
    }

    public abstract y subSetImpl(Object obj, boolean z, Object obj2, boolean z2);

    public y tailSet(Object obj, boolean z) {
        return tailSetImpl(fw3.n(obj), z);
    }

    public abstract y tailSetImpl(Object obj, boolean z);

    public int unsafeCompare(Object obj, @CheckForNull Object obj2) {
        return unsafeCompare(this.comparator, obj, obj2);
    }

    @Override // com.google.common.collect.v, com.google.common.collect.o
    public Object writeReplace() {
        return new y$b(this.comparator, toArray());
    }

    public static int unsafeCompare(Comparator<?> comparator, Object obj, @CheckForNull Object obj2) {
        return comparator.compare(obj, obj2);
    }

    public /* bridge */ /* synthetic */ SortedSet headSet(Object obj) {
        return headSet(obj);
    }

    public /* bridge */ /* synthetic */ SortedSet tailSet(Object obj) {
        return tailSet(obj);
    }

    public y headSet(Object obj) {
        return headSet(obj, false);
    }

    public y tailSet(Object obj) {
        return tailSet(obj, true);
    }

    public /* bridge */ /* synthetic */ NavigableSet headSet(Object obj, boolean z) {
        return headSet(obj, z);
    }

    public /* bridge */ /* synthetic */ NavigableSet tailSet(Object obj, boolean z) {
        return tailSet(obj, z);
    }

    @Override // java.util.NavigableSet
    public /* bridge */ /* synthetic */ NavigableSet descendingSet() {
        return descendingSet();
    }

    public /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, obj2);
    }

    public y subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    public /* bridge */ /* synthetic */ NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return subSet(obj, z, obj2, z2);
    }

    public static <E> y copyOf(Iterable<? extends E> iterable) {
        return copyOf(co3.natural(), iterable);
    }

    public static <E> y copyOf(Collection<? extends E> collection) {
        return copyOf((Comparator) co3.natural(), (Collection) collection);
    }

    public static <E extends Comparable<? super E>> y of(E e) {
        return new m0(p.of(e), co3.natural());
    }

    public static <E> y copyOf(Iterator<? extends E> it) {
        return copyOf(co3.natural(), it);
    }

    public static <E extends Comparable<? super E>> y of(E e, E e2) {
        return construct(co3.natural(), 2, e, e2);
    }

    public static <E extends Comparable<? super E>> y of(E e, E e2, E e3) {
        return construct(co3.natural(), 3, e, e2, e3);
    }

    public static <E> y copyOf(Comparator<? super E> comparator, Iterator<? extends E> it) {
        return new y$a(comparator).t(it).u();
    }

    public static <E extends Comparable<? super E>> y of(E e, E e2, E e3, E e4) {
        return construct(co3.natural(), 4, e, e2, e3, e4);
    }

    public static <E extends Comparable<? super E>> y copyOf(E[] eArr) {
        return construct(co3.natural(), eArr.length, (Comparable[]) eArr.clone());
    }

    public static <E extends Comparable<? super E>> y of(E e, E e2, E e3, E e4, E e5) {
        return construct(co3.natural(), 5, e, e2, e3, e4, e5);
    }

    public static <E> y copyOf(Comparator<? super E> comparator, Collection<? extends E> collection) {
        return copyOf((Comparator) comparator, (Iterable) collection);
    }

    public static <E> y of() {
        return m0.NATURAL_EMPTY_SET;
    }

    @Deprecated
    public static <Z> y copyOf(Z[] zArr) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> y of(E e) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> y of(E e, E e2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> y of(E e, E e2, E e3) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> y of(E e, E e2, E e3, E e4) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> y of(E e, E e2, E e3, E e4, E e5) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> y of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        throw new UnsupportedOperationException();
    }
}
