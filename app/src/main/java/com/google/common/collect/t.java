package com.google.common.collect;

import defpackage.e65;
import defpackage.l82;
import defpackage.m82;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class t extends m82 implements d0 {
    private static final long serialVersionUID = 912559;

    @CheckForNull
    private transient p asList;

    @CheckForNull
    private transient v entrySet;

    public static /* synthetic */ int a(Object obj) {
        return 1;
    }

    public static <E> t$b builder() {
        return new t$b();
    }

    private static <E> t copyFromElements(E... eArr) {
        return new t$b().h(eArr).l();
    }

    public static <E> t copyFromEntries(Collection<? extends d0$a> collection) {
        t$b t_b = new t$b(collection.size());
        for (d0$a d0_a : collection) {
            t_b.k(d0_a.getElement(), d0_a.getCount());
        }
        return t_b.l();
    }

    public static <E> t copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof t) {
            t tVar = (t) iterable;
            if (!tVar.isPartialView()) {
                return tVar;
            }
        }
        t$b t_b = new t$b(e0.g(iterable));
        t_b.i(iterable);
        return t_b.l();
    }

    private v createEntrySet() {
        return isEmpty() ? v.of() : new t$c(this, null);
    }

    public static <E> t of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        return new t$b().g(e).g(e2).g(e3).g(e4).g(e5).g(e6).h(eArr).l();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> Collector<E, ?, t> toImmutableMultiset() {
        return h.x(Function.identity(), new l82());
    }

    @Override // com.google.common.collect.d0
    @Deprecated
    public final int add(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.o
    public p asList() {
        p pVar = this.asList;
        if (pVar != null) {
            return pVar;
        }
        p pVarAsList = super.asList();
        this.asList = pVarAsList;
        return pVarAsList;
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return count(obj) > 0;
    }

    @Override // com.google.common.collect.o
    public int copyIntoArray(Object[] objArr, int i) {
        e65 it = entrySet().iterator();
        while (it.hasNext()) {
            d0$a d0_a = (d0$a) it.next();
            Arrays.fill(objArr, i, d0_a.getCount() + i, d0_a.getElement());
            i += d0_a.getCount();
        }
        return i;
    }

    public abstract /* synthetic */ int count(@CheckForNull Object obj);

    public abstract v elementSet();

    public /* bridge */ /* synthetic */ Set elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.d0
    public v entrySet() {
        v vVar = this.entrySet;
        if (vVar != null) {
            return vVar;
        }
        v vVarCreateEntrySet = createEntrySet();
        this.entrySet = vVarCreateEntrySet;
        return vVarCreateEntrySet;
    }

    @Override // java.util.Collection
    public boolean equals(@CheckForNull Object obj) {
        return e0.e(this, obj);
    }

    public abstract d0$a getEntry(int i);

    @Override // java.util.Collection
    public int hashCode() {
        return p0.d(entrySet());
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public e65 iterator() {
        return new t$a(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.d0
    @Deprecated
    public final int remove(@CheckForNull Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.d0
    @Deprecated
    public final int setCount(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.o
    public abstract Object writeReplace();

    @Override // com.google.common.collect.d0
    @Deprecated
    public final boolean setCount(Object obj, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.d0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return entrySet();
    }

    public static <T, E> Collector<T, ?, t> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        return h.x(function, toIntFunction);
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    public static <E> t copyOf(E[] eArr) {
        return copyFromElements(eArr);
    }

    public static <E> t copyOf(Iterator<? extends E> it) {
        return new t$b().j(it).l();
    }

    public static <E> t of(E e) {
        return copyFromElements(e);
    }

    public static <E> t of(E e, E e2) {
        return copyFromElements(e, e2);
    }

    public static <E> t of(E e, E e2, E e3) {
        return copyFromElements(e, e2, e3);
    }

    public static <E> t of(E e, E e2, E e3, E e4) {
        return copyFromElements(e, e2, e3, e4);
    }

    public static <E> t of(E e, E e2, E e3, E e4, E e5) {
        return copyFromElements(e, e2, e3, e4, e5);
    }

    public static <E> t of() {
        return k0.EMPTY;
    }
}
