package com.google.common.collect;

import defpackage.b33;
import defpackage.df0;
import defpackage.e65;
import defpackage.yn;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class s extends yn implements Serializable {
    private static final long serialVersionUID = 0;
    final transient r map;
    final transient int size;

    public s(r rVar, int i) {
        this.map = rVar;
        this.size = i;
    }

    public static <K, V> s$c builder() {
        return new s$c();
    }

    public static <K, V> s$c builderWithExpectedKeys(int i) {
        df0.b(i, "expectedKeys");
        return new s$c(i);
    }

    public static <K, V> s copyOf(b33 b33Var) {
        if (b33Var instanceof s) {
            s sVar = (s) b33Var;
            if (!sVar.isPartialView()) {
                return sVar;
            }
        }
        return q.copyOf(b33Var);
    }

    public static <K, V> s of() {
        return q.of();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public /* bridge */ /* synthetic */ Map asMap() {
        return asMap();
    }

    @Override // defpackage.b33
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public /* bridge */ /* synthetic */ boolean containsEntry(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // defpackage.b33
    public boolean containsKey(@CheckForNull Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.d
    public boolean containsValue(@CheckForNull Object obj) {
        return obj != null && super.containsValue(obj);
    }

    @Override // com.google.common.collect.d
    public Map<Object, Collection<Object>> createAsMap() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.d
    public o createEntries() {
        return new s$d(this);
    }

    @Override // com.google.common.collect.d
    public Set<Object> createKeySet() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.d
    public t createKeys() {
        return new s$f(this);
    }

    @Override // com.google.common.collect.d
    public o createValues() {
        return new s$h(this);
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public o entries() {
        return (o) super.entries();
    }

    @Override // com.google.common.collect.d
    public e65 entryIterator() {
        return new s$a(this);
    }

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    @Override // defpackage.b33
    public abstract o get(Object obj);

    @Override // defpackage.b33
    public /* bridge */ /* synthetic */ Collection get(Object obj) {
        return get(obj);
    }

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public abstract s inverse();

    @Override // com.google.common.collect.d, defpackage.b33
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    public boolean isPartialView() {
        return this.map.isPartialView();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public v keySet() {
        return this.map.keySet();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public t keys() {
        return (t) super.keys();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    @Deprecated
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.d
    @Deprecated
    public final boolean putAll(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    @Deprecated
    public final boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public o removeAll(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public o replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.b33
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.d
    public e65 valueIterator() {
        return new s$b(this);
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public o values() {
        return (o) super.values();
    }

    public static <K, V> s of(K k, V v) {
        return q.of((Object) k, (Object) v);
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public r asMap() {
        return this.map;
    }

    public static <K, V> s of(K k, V v, K k2, V v2) {
        return q.of((Object) k, (Object) v, (Object) k2, (Object) v2);
    }

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ Collection createEntries() {
        return createEntries();
    }

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ d0 createKeys() {
        return createKeys();
    }

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ Collection createValues() {
        return createValues();
    }

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ Iterator entryIterator() {
        return entryIterator();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    @Deprecated
    public final boolean putAll(b33 b33Var) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    /* JADX INFO: renamed from: removeAll, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Collection mo2removeAll(@CheckForNull Object obj) {
        return removeAll(obj);
    }

    @Deprecated
    /* JADX INFO: renamed from: replaceValues, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Collection mo3replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.d
    public /* bridge */ /* synthetic */ Iterator valueIterator() {
        return valueIterator();
    }

    public static <K, V> s of(K k, V v, K k2, V v2, K k3, V v3) {
        return q.of((Object) k, (Object) v, (Object) k2, (Object) v2, (Object) k3, (Object) v3);
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public /* bridge */ /* synthetic */ Collection entries() {
        return entries();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public /* bridge */ /* synthetic */ d0 keys() {
        return keys();
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    public static <K, V> s of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        return q.of((Object) k, (Object) v, (Object) k2, (Object) v2, (Object) k3, (Object) v3, (Object) k4, (Object) v4);
    }

    public static <K, V> s of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return q.of((Object) k, (Object) v, (Object) k2, (Object) v2, (Object) k3, (Object) v3, (Object) k4, (Object) v4, (Object) k5, (Object) v5);
    }

    public static <K, V> s copyOf(Iterable<? extends Map$Entry<? extends K, ? extends V>> iterable) {
        return q.copyOf((Iterable) iterable);
    }
}
