package com.google.common.collect;

import defpackage.b33;
import defpackage.bg0;
import defpackage.df0;
import defpackage.e65;
import defpackage.fw3;
import defpackage.sf4;
import defpackage.z03;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class w extends s implements sf4 {
    private static final long serialVersionUID = 0;
    private final transient v emptySet;

    @CheckForNull
    private transient v entries;

    @CheckForNull
    private transient w inverse;

    public w(r rVar, int i, @CheckForNull Comparator<Object> comparator) {
        super(rVar, i);
        this.emptySet = emptySet(comparator);
    }

    public static <K, V> w$a builder() {
        return new w$a();
    }

    public static <K, V> w$a builderWithExpectedKeys(int i) {
        df0.b(i, "expectedKeys");
        return new w$a(i);
    }

    private static <K, V> w copyOf(b33 b33Var, @CheckForNull Comparator<? super V> comparator) {
        fw3.n(b33Var);
        if (b33Var.isEmpty() && comparator == null) {
            return of();
        }
        if (b33Var instanceof w) {
            w wVar = (w) b33Var;
            if (!wVar.isPartialView()) {
                return wVar;
            }
        }
        return fromMapEntries(b33Var.asMap().entrySet(), comparator);
    }

    private static <V> v emptySet(@CheckForNull Comparator<? super V> comparator) {
        return comparator == null ? v.of() : y.emptySet(comparator);
    }

    public static <T, K, V> Collector<T, ?, w> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        return h.r(function, function2);
    }

    public static <K, V> w fromMapBuilderEntries(Collection<? extends Map$Entry<K, o$b>> collection, @CheckForNull Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        r$b r_b = new r$b(collection.size());
        int size = 0;
        for (Map$Entry<K, o$b> map$Entry : collection) {
            K key = map$Entry.getKey();
            v vVarValueSet = valueSet(comparator, ((v$a) map$Entry.getValue()).o());
            if (!vVarValueSet.isEmpty()) {
                r_b.h(key, vVarValueSet);
                size += vVarValueSet.size();
            }
        }
        return new w(r_b.d(), size, comparator);
    }

    public static <K, V> w fromMapEntries(Collection<? extends Map$Entry<? extends K, ? extends Collection<? extends V>>> collection, @CheckForNull Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        r$b r_b = new r$b(collection.size());
        int size = 0;
        for (Map$Entry<? extends K, ? extends Collection<? extends V>> map$Entry : collection) {
            K key = map$Entry.getKey();
            v vVarValueSet = valueSet(comparator, map$Entry.getValue());
            if (!vVarValueSet.isEmpty()) {
                r_b.h(key, vVarValueSet);
                size += vVarValueSet.size();
            }
        }
        return new w(r_b.d(), size, comparator);
    }

    private w invert() {
        w$a w_aBuilder = builder();
        e65 it = entries().iterator();
        while (it.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) it.next();
            w_aBuilder.l(map$Entry.getValue(), map$Entry.getKey());
        }
        w wVarJ = w_aBuilder.j();
        wVarJ.inverse = this;
        return wVarJ;
    }

    public static <K, V> w of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        w$a w_aBuilder = builder();
        w_aBuilder.l(k, v);
        w_aBuilder.l(k2, v2);
        w_aBuilder.l(k3, v3);
        w_aBuilder.l(k4, v4);
        w_aBuilder.l(k5, v5);
        return w_aBuilder.j();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            bg0.a("Invalid key count ", i);
            return;
        }
        r$b r_bBuilder = r.builder();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i4 = objectInputStream.readInt();
            if (i4 <= 0) {
                bg0.a("Invalid value count ", i4);
                return;
            }
            v$a v_aValuesBuilder = valuesBuilder(comparator);
            for (int i5 = 0; i5 < i4; i5++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                v_aValuesBuilder.j(object2);
            }
            v vVarO = v_aValuesBuilder.o();
            if (vVarO.size() != i4) {
                throw new InvalidObjectException("Duplicate key-value pairs exist for key " + object);
            }
            r_bBuilder.h(object, vVarO);
            i2 += i4;
        }
        try {
            s$e.a.b(this, r_bBuilder.d());
            s$e.b.a(this, i2);
            w$c.a.b(this, emptySet(comparator));
        } catch (IllegalArgumentException e) {
            throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
        }
    }

    public static <T, K, V> Collector<T, ?, w> toImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return h.A(function, function2);
    }

    private static <V> v valueSet(@CheckForNull Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? v.copyOf((Collection) collection) : y.copyOf((Comparator) comparator, (Collection) collection);
    }

    private static <V> v$a valuesBuilder(@CheckForNull Comparator<? super V> comparator) {
        return comparator == null ? new v$a() : new y$a(comparator);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        n0.d(this, objectOutputStream);
    }

    @Override // com.google.common.collect.s, com.google.common.collect.d, defpackage.b33
    public v entries() {
        v vVar = this.entries;
        if (vVar != null) {
            return vVar;
        }
        w$b w_b = new w$b(this);
        this.entries = w_b;
        return w_b;
    }

    @Override // com.google.common.collect.s, defpackage.b33
    public v get(Object obj) {
        return (v) z03.a((v) this.map.get(obj), this.emptySet);
    }

    @Override // com.google.common.collect.s
    public w inverse() {
        w wVar = this.inverse;
        if (wVar != null) {
            return wVar;
        }
        w wVarInvert = invert();
        this.inverse = wVarInvert;
        return wVarInvert;
    }

    @Override // com.google.common.collect.s
    @Deprecated
    public final v removeAll(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.s
    @Deprecated
    public final v replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    @CheckForNull
    public Comparator<Object> valueComparator() {
        v vVar = this.emptySet;
        if (vVar instanceof y) {
            return ((y) vVar).comparator();
        }
        return null;
    }

    @Override // com.google.common.collect.s
    @Deprecated
    /* JADX INFO: renamed from: removeAll */
    public /* bridge */ /* synthetic */ Collection mo2removeAll(@CheckForNull Object obj) {
        return removeAll(obj);
    }

    @Override // com.google.common.collect.s
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */
    public /* bridge */ /* synthetic */ Collection mo3replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.s
    @Deprecated
    /* JADX INFO: renamed from: removeAll */
    public /* bridge */ /* synthetic */ Set mo2removeAll(@CheckForNull Object obj) {
        return removeAll(obj);
    }

    @Override // com.google.common.collect.s
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */
    public /* bridge */ /* synthetic */ Set mo3replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.s
    @Deprecated
    public /* bridge */ /* synthetic */ o removeAll(@CheckForNull Object obj) {
        return removeAll(obj);
    }

    @Override // com.google.common.collect.s
    @Deprecated
    public /* bridge */ /* synthetic */ o replaceValues(Object obj, Iterable iterable) {
        return replaceValues(obj, (Iterable<Object>) iterable);
    }

    @Override // com.google.common.collect.s
    public /* bridge */ /* synthetic */ s inverse() {
        return inverse();
    }

    @Override // com.google.common.collect.s, com.google.common.collect.d, defpackage.b33
    public /* bridge */ /* synthetic */ Collection entries() {
        return entries();
    }

    @Override // com.google.common.collect.s, com.google.common.collect.d, defpackage.b33
    public /* bridge */ /* synthetic */ Set entries() {
        return entries();
    }

    @Override // com.google.common.collect.s, com.google.common.collect.d, defpackage.b33
    public /* bridge */ /* synthetic */ o entries() {
        return entries();
    }

    @Override // com.google.common.collect.s, defpackage.b33
    public /* bridge */ /* synthetic */ Collection get(Object obj) {
        return get(obj);
    }

    @Override // com.google.common.collect.s, defpackage.b33
    public /* bridge */ /* synthetic */ Set get(Object obj) {
        return get(obj);
    }

    @Override // com.google.common.collect.s, defpackage.b33
    public /* bridge */ /* synthetic */ o get(Object obj) {
        return get(obj);
    }

    public static <K, V> w of(K k, V v) {
        w$a w_aBuilder = builder();
        w_aBuilder.l(k, v);
        return w_aBuilder.j();
    }

    public static <K, V> w of(K k, V v, K k2, V v2) {
        w$a w_aBuilder = builder();
        w_aBuilder.l(k, v);
        w_aBuilder.l(k2, v2);
        return w_aBuilder.j();
    }

    public static <K, V> w of(K k, V v, K k2, V v2, K k3, V v3) {
        w$a w_aBuilder = builder();
        w_aBuilder.l(k, v);
        w_aBuilder.l(k2, v2);
        w_aBuilder.l(k3, v3);
        return w_aBuilder.j();
    }

    public static <K, V> w of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        w$a w_aBuilder = builder();
        w_aBuilder.l(k, v);
        w_aBuilder.l(k2, v2);
        w_aBuilder.l(k3, v3);
        w_aBuilder.l(k4, v4);
        return w_aBuilder.j();
    }

    public static <K, V> w of() {
        return n.INSTANCE;
    }

    public static <K, V> w copyOf(b33 b33Var) {
        return copyOf(b33Var, null);
    }

    public static <K, V> w copyOf(Iterable<? extends Map$Entry<? extends K, ? extends V>> iterable) {
        return new w$a().n(iterable).j();
    }
}
