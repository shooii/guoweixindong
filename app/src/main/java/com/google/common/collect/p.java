package com.google.common.collect;

import defpackage.d63;
import defpackage.df0;
import defpackage.dm2;
import defpackage.e65;
import defpackage.f65;
import defpackage.fw3;
import defpackage.hd2;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class p extends o implements List, RandomAccess {
    private static final f65 EMPTY_ITR = new p$b(i0.EMPTY, 0);
    private static final long serialVersionUID = -889275714;

    public static <E> p asImmutableList(Object[] objArr, int i) {
        return i == 0 ? of() : new i0(objArr, i);
    }

    public static <E> p$a builder() {
        return new p$a();
    }

    public static <E> p$a builderWithExpectedSize(int i) {
        df0.b(i, "expectedSize");
        return new p$a(i);
    }

    private static <E> p construct(Object... objArr) {
        return asImmutableList(d63.b(objArr));
    }

    public static <E> p copyOf(Iterator<? extends E> it) {
        if (!it.hasNext()) {
            return of();
        }
        E next = it.next();
        return !it.hasNext() ? of((Object) next) : new p$a().j(next).m(it).n();
    }

    @SafeVarargs
    public static <E> p of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10, E e11, E e12, E... eArr) {
        fw3.e(eArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr = new Object[eArr.length + 12];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        objArr[6] = e7;
        objArr[7] = e8;
        objArr[8] = e9;
        objArr[9] = e10;
        objArr[10] = e11;
        objArr[11] = e12;
        System.arraycopy(eArr, 0, objArr, 12, eArr.length);
        return construct(objArr);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> p sortedCopyOf(Iterable<? extends E> iterable) {
        Comparable[] comparableArr = (Comparable[]) hd2.n(iterable, new Comparable[0]);
        d63.b(comparableArr);
        Arrays.sort(comparableArr);
        return asImmutableList(comparableArr);
    }

    public static <E> Collector<E, ?, p> toImmutableList() {
        return h.t();
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<Object> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // com.google.common.collect.o
    public int copyIntoArray(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@CheckForNull Object obj) {
        return dm2.b(this, obj);
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~((i * 31) + get(i2).hashCode()));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(@CheckForNull Object obj) {
        if (obj == null) {
            return -1;
        }
        return dm2.c(this, obj);
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(@CheckForNull Object obj) {
        if (obj == null) {
            return -1;
        }
        return dm2.e(this, obj);
    }

    @Override // java.util.List
    public f65 listIterator(int i) {
        fw3.p(i, size());
        return isEmpty() ? EMPTY_ITR : new p$b(this, i);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    public p reverse() {
        return size() <= 1 ? this : new p$c(this);
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public p subList(int i, int i2) {
        fw3.r(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? of() : subListUnchecked(i, i2);
    }

    public p subListUnchecked(int i, int i2) {
        return new p$e(this, i, i2 - i);
    }

    @Override // com.google.common.collect.o
    public Object writeReplace() {
        return new p$d(toArray());
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public e65 iterator() {
        return listIterator();
    }

    public static <E> p asImmutableList(Object[] objArr) {
        return asImmutableList(objArr, objArr.length);
    }

    @Override // com.google.common.collect.o
    @Deprecated
    public final p asList() {
        return this;
    }

    public static <E> p sortedCopyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        fw3.n(comparator);
        Object[] objArrM = hd2.m(iterable);
        d63.b(objArrM);
        Arrays.sort(objArrM, comparator);
        return asImmutableList(objArrM);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }

    @Override // java.util.List
    public f65 listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator() {
        return listIterator();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }

    public static <E> p copyOf(Collection<? extends E> collection) {
        if (collection instanceof o) {
            p pVarAsList = ((o) collection).asList();
            return pVarAsList.isPartialView() ? asImmutableList(pVarAsList.toArray()) : pVarAsList;
        }
        return construct(collection.toArray());
    }

    public static <E> p copyOf(Iterable<? extends E> iterable) {
        fw3.n(iterable);
        if (iterable instanceof Collection) {
            return copyOf((Collection) iterable);
        }
        return copyOf(iterable.iterator());
    }

    public static <E> p copyOf(E[] eArr) {
        if (eArr.length == 0) {
            return of();
        }
        return construct((Object[]) eArr.clone());
    }

    public static <E> p of(E e) {
        return construct(e);
    }

    public static <E> p of(E e, E e2) {
        return construct(e, e2);
    }

    public static <E> p of(E e, E e2, E e3) {
        return construct(e, e2, e3);
    }

    public static <E> p of(E e, E e2, E e3, E e4) {
        return construct(e, e2, e3, e4);
    }

    public static <E> p of(E e, E e2, E e3, E e4, E e5) {
        return construct(e, e2, e3, e4, e5);
    }

    public static <E> p of(E e, E e2, E e3, E e4, E e5, E e6) {
        return construct(e, e2, e3, e4, e5, e6);
    }

    public static <E> p of(E e, E e2, E e3, E e4, E e5, E e6, E e7) {
        return construct(e, e2, e3, e4, e5, e6, e7);
    }

    public static <E> p of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8) {
        return construct(e, e2, e3, e4, e5, e6, e7, e8);
    }

    public static <E> p of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9) {
        return construct(e, e2, e3, e4, e5, e6, e7, e8, e9);
    }

    public static <E> p of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10) {
        return construct(e, e2, e3, e4, e5, e6, e7, e8, e9, e10);
    }

    public static <E> p of(E e, E e2, E e3, E e4, E e5, E e6, E e7, E e8, E e9, E e10, E e11) {
        return construct(e, e2, e3, e4, e5, e6, e7, e8, e9, e10, e11);
    }

    public static <E> p of() {
        return i0.EMPTY;
    }
}
