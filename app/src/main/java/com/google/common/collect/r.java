package com.google.common.collect;

import defpackage.df0;
import defpackage.e65;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap$SimpleImmutableEntry;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class r implements Map, Serializable {
    static final Map$Entry<?, ?>[] EMPTY_ENTRY_ARRAY = new Map$Entry[0];
    private static final long serialVersionUID = 912559;

    @CheckForNull
    private transient v entrySet;

    @CheckForNull
    private transient v keySet;

    @CheckForNull
    private transient w multimapView;

    @CheckForNull
    private transient o values;

    public static <K, V> r$b builder() {
        return new r$b();
    }

    public static <K, V> r$b builderWithExpectedSize(int i) {
        df0.b(i, "expectedSize");
        return new r$b(i);
    }

    public static void checkNoConflict(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw conflictException(str, obj, obj2);
        }
    }

    public static IllegalArgumentException conflictException(String str, Object obj, Object obj2) {
        return new IllegalArgumentException("Multiple entries with same " + str + ": " + obj + " and " + obj2);
    }

    public static <K, V> r copyOf(Map<? extends K, ? extends V> map) {
        if ((map instanceof r) && !(map instanceof SortedMap)) {
            r rVar = (r) map;
            if (!rVar.isPartialView()) {
                return rVar;
            }
        }
        return copyOf(map.entrySet());
    }

    public static <K, V> Map$Entry<K, V> entryOf(K k, V v) {
        df0.a(k, v);
        return new AbstractMap$SimpleImmutableEntry(k, v);
    }

    public static <K, V> r of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        df0.a(k, v);
        df0.a(k2, v2);
        df0.a(k3, v3);
        df0.a(k4, v4);
        df0.a(k5, v5);
        df0.a(k6, v6);
        df0.a(k7, v7);
        df0.a(k8, v8);
        df0.a(k9, v9);
        df0.a(k10, v10);
        return j0.create(10, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9, k10, v10});
    }

    @SafeVarargs
    public static <K, V> r ofEntries(Map$Entry<? extends K, ? extends V>... map$EntryArr) {
        return copyOf(Arrays.asList(map$EntryArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K, V> Collector<T, ?, r> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return h.v(function, function2);
    }

    public w asMultimap() {
        if (isEmpty()) {
            return w.of();
        }
        w wVar = this.multimapView;
        if (wVar != null) {
            return wVar;
        }
        w wVar2 = new w(new r$d(this, null), size(), null);
        this.multimapView = wVar2;
        return wVar2;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    public abstract v createEntrySet();

    public abstract v createKeySet();

    public abstract o createValues();

    @Override // java.util.Map
    public v entrySet() {
        v vVar = this.entrySet;
        if (vVar != null) {
            return vVar;
        }
        v vVarCreateEntrySet = createEntrySet();
        this.entrySet = vVarCreateEntrySet;
        return vVarCreateEntrySet;
    }

    @Override // java.util.Map
    public boolean equals(@CheckForNull Object obj) {
        return z.h(this, obj);
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract Object get(@CheckForNull Object obj);

    @Override // java.util.Map
    @CheckForNull
    public final Object getOrDefault(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public int hashCode() {
        return p0.d(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isHashCodeFast() {
        return false;
    }

    public abstract boolean isPartialView();

    public e65 keyIterator() {
        return new r$a(this, entrySet().iterator());
    }

    @Override // java.util.Map
    public v keySet() {
        v vVar = this.keySet;
        if (vVar != null) {
            return vVar;
        }
        v vVarCreateKeySet = createKeySet();
        this.keySet = vVarCreateKeySet;
        return vVarCreateKeySet;
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<Object, Object> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return z.u(this);
    }

    @Override // java.util.Map
    public o values() {
        o oVar = this.values;
        if (oVar != null) {
            return oVar;
        }
        o oVarCreateValues = createValues();
        this.values = oVarCreateValues;
        return oVarCreateValues;
    }

    public Object writeReplace() {
        return new r$e(this);
    }

    public static <T, K, V> Collector<T, ?, r> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        return h.w(function, function2, binaryOperator);
    }

    public static <K, V> r of(K k, V v) {
        df0.a(k, v);
        return j0.create(1, new Object[]{k, v});
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return entrySet();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public static <K, V> r of(K k, V v, K k2, V v2) {
        df0.a(k, v);
        df0.a(k2, v2);
        return j0.create(2, new Object[]{k, v, k2, v2});
    }

    public static <K, V> r of(K k, V v, K k2, V v2, K k3, V v3) {
        df0.a(k, v);
        df0.a(k2, v2);
        df0.a(k3, v3);
        return j0.create(3, new Object[]{k, v, k2, v2, k3, v3});
    }

    public static <K, V> r of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        df0.a(k, v);
        df0.a(k2, v2);
        df0.a(k3, v3);
        df0.a(k4, v4);
        return j0.create(4, new Object[]{k, v, k2, v2, k3, v3, k4, v4});
    }

    public static <K, V> r of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        df0.a(k, v);
        df0.a(k2, v2);
        df0.a(k3, v3);
        df0.a(k4, v4);
        df0.a(k5, v5);
        return j0.create(5, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5});
    }

    public static <K, V> r copyOf(Iterable<? extends Map$Entry<? extends K, ? extends V>> iterable) {
        r$b r_b = new r$b(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        r_b.j(iterable);
        return r_b.a();
    }

    public static <K, V> r of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        df0.a(k, v);
        df0.a(k2, v2);
        df0.a(k3, v3);
        df0.a(k4, v4);
        df0.a(k5, v5);
        df0.a(k6, v6);
        return j0.create(6, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6});
    }

    public static <K, V> r of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        df0.a(k, v);
        df0.a(k2, v2);
        df0.a(k3, v3);
        df0.a(k4, v4);
        df0.a(k5, v5);
        df0.a(k6, v6);
        df0.a(k7, v7);
        return j0.create(7, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7});
    }

    public static <K, V> r of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        df0.a(k, v);
        df0.a(k2, v2);
        df0.a(k3, v3);
        df0.a(k4, v4);
        df0.a(k5, v5);
        df0.a(k6, v6);
        df0.a(k7, v7);
        df0.a(k8, v8);
        return j0.create(8, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8});
    }

    public static <K, V> r of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        df0.a(k, v);
        df0.a(k2, v2);
        df0.a(k3, v3);
        df0.a(k4, v4);
        df0.a(k5, v5);
        df0.a(k6, v6);
        df0.a(k7, v7);
        df0.a(k8, v8);
        df0.a(k9, v9);
        return j0.create(9, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9});
    }

    public static <K, V> r of() {
        return j0.EMPTY;
    }
}
