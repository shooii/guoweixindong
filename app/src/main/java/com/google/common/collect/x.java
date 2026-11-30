package com.google.common.collect;

import defpackage.co3;
import defpackage.df0;
import defpackage.fw3;
import defpackage.hd2;
import defpackage.p82;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class x extends r implements NavigableMap {
    private static final long serialVersionUID = 0;

    @CheckForNull
    private transient x descendingMap;
    private final transient m0 keySet;
    private final transient p valueList;
    private static final Comparator<?> NATURAL_ORDER = co3.natural();
    private static final x NATURAL_EMPTY_MAP = new x(y.emptySet(co3.natural()), p.of());

    public x(m0 m0Var, p pVar, @CheckForNull x xVar) {
        this.keySet = m0Var;
        this.valueList = pVar;
        this.descendingMap = xVar;
    }

    public static /* synthetic */ int a(Comparator comparator, Map$Entry map$Entry, Map$Entry map$Entry2) {
        Objects.requireNonNull(map$Entry);
        Objects.requireNonNull(map$Entry2);
        return comparator.compare(map$Entry.getKey(), map$Entry2.getKey());
    }

    public static /* synthetic */ x access$000(Comparator comparator, Object obj, Object obj2) {
        return of(comparator, obj, obj2);
    }

    public static /* synthetic */ m0 access$100(x xVar) {
        return xVar.keySet;
    }

    public static /* synthetic */ p access$200(x xVar) {
        return xVar.valueList;
    }

    @Deprecated
    public static <K, V> x$b builder() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> x$b builderWithExpectedSize(int i) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> x copyOf(Iterable<? extends Map$Entry<? extends K, ? extends V>> iterable, Comparator<? super K> comparator) {
        return fromEntries((Comparator) fw3.n(comparator), false, iterable);
    }

    private static <K, V> x copyOfInternal(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        boolean zEquals = false;
        if (map instanceof SortedMap) {
            Comparator<? super K> comparator2 = ((SortedMap) map).comparator();
            if (comparator2 != null) {
                zEquals = comparator.equals(comparator2);
            } else if (comparator == NATURAL_ORDER) {
                zEquals = true;
            }
        }
        if (zEquals && (map instanceof x)) {
            x xVar = (x) map;
            if (!xVar.isPartialView()) {
                return xVar;
            }
        }
        return fromEntries(comparator, zEquals, map.entrySet());
    }

    public static <K, V> x copyOfSorted(SortedMap<K, ? extends V> sortedMap) {
        Comparator comparator = sortedMap.comparator();
        if (comparator == null) {
            comparator = NATURAL_ORDER;
        }
        if (sortedMap instanceof x) {
            x xVar = (x) sortedMap;
            if (!xVar.isPartialView()) {
                return xVar;
            }
        }
        return fromEntries(comparator, true, sortedMap.entrySet());
    }

    public static <K, V> x emptyMap(Comparator<? super K> comparator) {
        return co3.natural().equals(comparator) ? of() : new x(y.emptySet(comparator), p.of());
    }

    private static <K, V> x fromEntries(Comparator<? super K> comparator, boolean z, Map$Entry<K, V>[] map$EntryArr, int i) {
        if (i == 0) {
            return emptyMap(comparator);
        }
        if (i == 1) {
            Map$Entry<K, V> map$Entry = map$EntryArr[0];
            Objects.requireNonNull(map$Entry);
            Map$Entry<K, V> map$Entry2 = map$Entry;
            return of(comparator, map$Entry2.getKey(), map$Entry2.getValue());
        }
        Object[] objArr = new Object[i];
        Object[] objArr2 = new Object[i];
        if (z) {
            for (int i2 = 0; i2 < i; i2++) {
                Map$Entry<K, V> map$Entry3 = map$EntryArr[i2];
                Objects.requireNonNull(map$Entry3);
                Map$Entry<K, V> map$Entry4 = map$Entry3;
                K key = map$Entry4.getKey();
                V value = map$Entry4.getValue();
                df0.a(key, value);
                objArr[i2] = key;
                objArr2[i2] = value;
            }
        } else {
            Arrays.sort(map$EntryArr, 0, i, new p82(comparator));
            Map$Entry<K, V> map$Entry5 = map$EntryArr[0];
            Objects.requireNonNull(map$Entry5);
            Map$Entry<K, V> map$Entry6 = map$Entry5;
            Object key2 = map$Entry6.getKey();
            objArr[0] = key2;
            V value2 = map$Entry6.getValue();
            objArr2[0] = value2;
            df0.a(objArr[0], value2);
            int i3 = 1;
            while (i3 < i) {
                Map$Entry<K, V> map$Entry7 = map$EntryArr[i3 - 1];
                Objects.requireNonNull(map$Entry7);
                Map$Entry<K, V> map$Entry8 = map$Entry7;
                Map$Entry<K, V> map$Entry9 = map$EntryArr[i3];
                Objects.requireNonNull(map$Entry9);
                Map$Entry<K, V> map$Entry10 = map$Entry9;
                Object key3 = map$Entry10.getKey();
                V value3 = map$Entry10.getValue();
                df0.a(key3, value3);
                objArr[i3] = key3;
                objArr2[i3] = value3;
                r.checkNoConflict(comparator.compare(key2, key3) != 0, "key", map$Entry8, map$Entry10);
                i3++;
                key2 = key3;
            }
        }
        return new x(new m0(p.asImmutableList(objArr), comparator), p.asImmutableList(objArr2));
    }

    private x getSubMap(int i, int i2) {
        if (i == 0 && i2 == size()) {
            return this;
        }
        return i == i2 ? emptyMap(comparator()) : new x(this.keySet.getSubSet(i, i2), this.valueList.subList(i, i2));
    }

    public static <K extends Comparable<?>, V> x$b naturalOrder() {
        return new x$b(co3.natural());
    }

    public static <K extends Comparable<? super K>, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        return fromEntries(r.entryOf(k, v), r.entryOf(k2, v2), r.entryOf(k3, v3), r.entryOf(k4, v4), r.entryOf(k5, v5), r.entryOf(k6, v6), r.entryOf(k7, v7), r.entryOf(k8, v8), r.entryOf(k9, v9), r.entryOf(k10, v10));
    }

    @SafeVarargs
    @Deprecated
    public static <K, V> x ofEntries(Map$Entry<? extends K, ? extends V>... map$EntryArr) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> x$b orderedBy(Comparator<K> comparator) {
        return new x$b(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <K extends Comparable<?>, V> x$b reverseOrder() {
        return new x$b(co3.natural().reverse());
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, r> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        throw new UnsupportedOperationException();
    }

    public static <T, K, V> Collector<T, ?, x> toImmutableSortedMap(Comparator<? super K> comparator, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return h.B(comparator, function, function2);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map$Entry<Object, Object> ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Object ceilingKey(Object obj) {
        return z.m(ceilingEntry(obj));
    }

    @Override // java.util.SortedMap
    public Comparator<Object> comparator() {
        return keySet().comparator();
    }

    @Override // com.google.common.collect.r
    public v createEntrySet() {
        return isEmpty() ? v.of() : new x$a(this);
    }

    @Override // com.google.common.collect.r
    public v createKeySet() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.r
    public o createValues() {
        throw new AssertionError("should never be called");
    }

    @Override // java.util.NavigableMap
    public y descendingKeySet() {
        return this.keySet.descendingSet();
    }

    @Override // java.util.NavigableMap
    public x descendingMap() {
        x xVar = this.descendingMap;
        if (xVar == null) {
            return isEmpty() ? emptyMap(co3.from(comparator()).reverse()) : new x((m0) this.keySet.descendingSet(), this.valueList.reverse(), this);
        }
        return xVar;
    }

    @Override // com.google.common.collect.r, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return entrySet();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map$Entry<Object, Object> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map$Entry) entrySet().asList().get(0);
    }

    @Override // java.util.SortedMap
    public Object firstKey() {
        return keySet().first();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map$Entry<Object, Object> floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Object floorKey(Object obj) {
        return z.m(floorEntry(obj));
    }

    @Override // com.google.common.collect.r, java.util.Map
    @CheckForNull
    public Object get(@CheckForNull Object obj) {
        int iIndexOf = this.keySet.indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        return this.valueList.get(iIndexOf);
    }

    @Override // java.util.NavigableMap
    public x headMap(Object obj, boolean z) {
        return getSubMap(0, this.keySet.headIndex(fw3.n(obj), z));
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map$Entry<Object, Object> higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Object higherKey(Object obj) {
        return z.m(higherEntry(obj));
    }

    @Override // com.google.common.collect.r
    public boolean isPartialView() {
        return this.keySet.isPartialView() || this.valueList.isPartialView();
    }

    @Override // com.google.common.collect.r, java.util.Map
    public /* bridge */ /* synthetic */ v keySet() {
        return keySet();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map$Entry<Object, Object> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map$Entry) entrySet().asList().get(size() - 1);
    }

    @Override // java.util.SortedMap
    public Object lastKey() {
        return keySet().last();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Map$Entry<Object, Object> lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public Object lowerKey(Object obj) {
        return z.m(lowerEntry(obj));
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableSet navigableKeySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    @Deprecated
    public final Map$Entry<Object, Object> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    @Deprecated
    public final Map$Entry<Object, Object> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public int size() {
        return this.valueList.size();
    }

    @Override // java.util.NavigableMap
    public x subMap(Object obj, boolean z, Object obj2, boolean z2) {
        fw3.n(obj);
        fw3.n(obj2);
        fw3.k(comparator().compare(obj, obj2) <= 0, "expected fromKey <= toKey but %s > %s", obj, obj2);
        return headMap(obj2, z2).tailMap(obj, z);
    }

    @Override // java.util.NavigableMap
    public x tailMap(Object obj, boolean z) {
        return getSubMap(this.keySet.tailIndex(fw3.n(obj), z), size());
    }

    @Override // com.google.common.collect.r, java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    @Override // com.google.common.collect.r
    public Object writeReplace() {
        return new x$c(this);
    }

    public static <T, K, V> Collector<T, ?, x> toImmutableSortedMap(Comparator<? super K> comparator, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        return h.C(comparator, function, function2, binaryOperator);
    }

    @Override // com.google.common.collect.r, java.util.Map
    public v entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.r, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // java.util.NavigableMap
    public y navigableKeySet() {
        return this.keySet;
    }

    @Override // com.google.common.collect.r, java.util.Map
    public o values() {
        return this.valueList;
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, r> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.r, java.util.Map
    public y keySet() {
        return this.keySet;
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableSet descendingKeySet() {
        return descendingKeySet();
    }

    public x(m0 m0Var, p pVar) {
        this(m0Var, pVar, null);
    }

    public static <K extends Comparable<? super K>, V> x of(K k, V v) {
        return of(co3.natural(), k, v);
    }

    public static <K, V> x copyOf(Map<? extends K, ? extends V> map, Comparator<? super K> comparator) {
        return copyOfInternal(map, (Comparator) fw3.n(comparator));
    }

    private static <K, V> x of(Comparator<? super K> comparator, K k, V v) {
        return new x(new m0(p.of(k), (Comparator) fw3.n(comparator)), p.of(v));
    }

    public static <K, V> x copyOf(Iterable<? extends Map$Entry<? extends K, ? extends V>> iterable) {
        return copyOf(iterable, (co3) NATURAL_ORDER);
    }

    public static <K, V> x copyOf(Map<? extends K, ? extends V> map) {
        return copyOfInternal(map, (co3) NATURAL_ORDER);
    }

    public static <K extends Comparable<? super K>, V> x of(K k, V v, K k2, V v2) {
        return fromEntries(r.entryOf(k, v), r.entryOf(k2, v2));
    }

    public static <K extends Comparable<? super K>, V> x of(K k, V v, K k2, V v2, K k3, V v3) {
        return fromEntries(r.entryOf(k, v), r.entryOf(k2, v2), r.entryOf(k3, v3));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public /* bridge */ /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj);
    }

    public static <K extends Comparable<? super K>, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        return fromEntries(r.entryOf(k, v), r.entryOf(k2, v2), r.entryOf(k3, v3), r.entryOf(k4, v4));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public x headMap(Object obj) {
        return headMap(obj, false);
    }

    public static <K extends Comparable<? super K>, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return fromEntries(r.entryOf(k, v), r.entryOf(k2, v2), r.entryOf(k3, v3), r.entryOf(k4, v4), r.entryOf(k5, v5));
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap headMap(Object obj, boolean z) {
        return headMap(obj, z);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public /* bridge */ /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj);
    }

    public static <K extends Comparable<? super K>, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        return fromEntries(r.entryOf(k, v), r.entryOf(k2, v2), r.entryOf(k3, v3), r.entryOf(k4, v4), r.entryOf(k5, v5), r.entryOf(k6, v6));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public x tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap tailMap(Object obj, boolean z) {
        return tailMap(obj, z);
    }

    public static <K extends Comparable<? super K>, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        return fromEntries(r.entryOf(k, v), r.entryOf(k2, v2), r.entryOf(k3, v3), r.entryOf(k4, v4), r.entryOf(k5, v5), r.entryOf(k6, v6), r.entryOf(k7, v7));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, obj2);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public x subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    public static <K extends Comparable<? super K>, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        return fromEntries(r.entryOf(k, v), r.entryOf(k2, v2), r.entryOf(k3, v3), r.entryOf(k4, v4), r.entryOf(k5, v5), r.entryOf(k6, v6), r.entryOf(k7, v7), r.entryOf(k8, v8));
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return subMap(obj, z, obj2, z2);
    }

    public static <K extends Comparable<? super K>, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        return fromEntries(r.entryOf(k, v), r.entryOf(k2, v2), r.entryOf(k3, v3), r.entryOf(k4, v4), r.entryOf(k5, v5), r.entryOf(k6, v6), r.entryOf(k7, v7), r.entryOf(k8, v8), r.entryOf(k9, v9));
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        return descendingMap();
    }

    public static <K, V> x of() {
        return NATURAL_EMPTY_MAP;
    }

    @Deprecated
    public static <K, V> x of(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> x of(K k, V v, K k2, V v2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> x of(K k, V v, K k2, V v2, K k3, V v3) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <K, V> x of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    private static <K, V> x fromEntries(Comparator<? super K> comparator, boolean z, Iterable<? extends Map$Entry<? extends K, ? extends V>> iterable) {
        Map$Entry[] map$EntryArr = (Map$Entry[]) hd2.n(iterable, r.EMPTY_ENTRY_ARRAY);
        return fromEntries(comparator, z, map$EntryArr, map$EntryArr.length);
    }

    private static <K extends Comparable<? super K>, V> x fromEntries(Map$Entry<K, V>... map$EntryArr) {
        return fromEntries(co3.natural(), false, map$EntryArr, map$EntryArr.length);
    }
}
