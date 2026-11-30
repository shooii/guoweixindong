package com.google.common.collect;

import defpackage.b33;
import defpackage.bg0;
import defpackage.df0;
import defpackage.e65;
import defpackage.vl2;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class q extends s implements vl2 {
    private static final long serialVersionUID = 0;

    @CheckForNull
    private transient q inverse;

    public q(r rVar, int i) {
        super(rVar, i);
    }

    public static <K, V> q$a builder() {
        return new q$a();
    }

    public static <K, V> q$a builderWithExpectedKeys(int i) {
        df0.b(i, "expectedKeys");
        return new q$a(i);
    }

    public static <K, V> q copyOf(b33 b33Var) {
        if (b33Var.isEmpty()) {
            return of();
        }
        if (b33Var instanceof q) {
            q qVar = (q) b33Var;
            if (!qVar.isPartialView()) {
                return qVar;
            }
        }
        return fromMapEntries(b33Var.asMap().entrySet(), null);
    }

    public static <T, K, V> Collector<T, ?, q> flatteningToImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        return h.q(function, function2);
    }

    public static <K, V> q fromMapBuilderEntries(Collection<? extends Map$Entry<K, o$b>> collection, @CheckForNull Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        r$b r_b = new r$b(collection.size());
        int size = 0;
        for (Map$Entry<K, o$b> map$Entry : collection) {
            K key = map$Entry.getKey();
            p$a p_a = (p$a) map$Entry.getValue();
            p pVarN = comparator == null ? p_a.n() : p_a.o(comparator);
            r_b.h(key, pVarN);
            size += pVarN.size();
        }
        return new q(r_b.d(), size);
    }

    public static <K, V> q fromMapEntries(Collection<? extends Map$Entry<? extends K, ? extends Collection<? extends V>>> collection, @CheckForNull Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        r$b r_b = new r$b(collection.size());
        int size = 0;
        for (Map$Entry<? extends K, ? extends Collection<? extends V>> map$Entry : collection) {
            K key = map$Entry.getKey();
            Collection<? extends V> value = map$Entry.getValue();
            p pVarCopyOf = comparator == null ? p.copyOf((Collection) value) : p.sortedCopyOf(comparator, value);
            if (!pVarCopyOf.isEmpty()) {
                r_b.h(key, pVarCopyOf);
                size += pVarCopyOf.size();
            }
        }
        return new q(r_b.d(), size);
    }

    private q invert() {
        q$a q_aBuilder = builder();
        e65 it = entries().iterator();
        while (it.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) it.next();
            q_aBuilder.l(map$Entry.getValue(), map$Entry.getKey());
        }
        q qVarJ = q_aBuilder.j();
        qVarJ.inverse = this;
        return qVarJ;
    }

    public static <K, V> q of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        q$a q_aBuilder = builder();
        q_aBuilder.l(k, v);
        q_aBuilder.l(k2, v2);
        q_aBuilder.l(k3, v3);
        q_aBuilder.l(k4, v4);
        q_aBuilder.l(k5, v5);
        return q_aBuilder.j();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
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
            p$a p_aBuilder = p.builder();
            for (int i5 = 0; i5 < i4; i5++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                p_aBuilder.j(object2);
            }
            r_bBuilder.h(object, p_aBuilder.n());
            i2 += i4;
        }
        try {
            s$e.a.b(this, r_bBuilder.d());
            s$e.b.a(this, i2);
        } catch (IllegalArgumentException e) {
            throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
        }
    }

    public static <T, K, V> Collector<T, ?, q> toImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return h.u(function, function2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        n0.d(this, objectOutputStream);
    }

    @Override // com.google.common.collect.s, defpackage.b33
    public p get(Object obj) {
        p pVar = (p) this.map.get(obj);
        return pVar == null ? p.of() : pVar;
    }

    @Override // com.google.common.collect.s
    public q inverse() {
        q qVar = this.inverse;
        if (qVar != null) {
            return qVar;
        }
        q qVarInvert = invert();
        this.inverse = qVarInvert;
        return qVarInvert;
    }

    @Override // com.google.common.collect.s
    @Deprecated
    public final p removeAll(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.s
    @Deprecated
    public final p replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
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
    public /* bridge */ /* synthetic */ List mo2removeAll(@CheckForNull Object obj) {
        return removeAll(obj);
    }

    @Override // com.google.common.collect.s
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */
    public /* bridge */ /* synthetic */ List mo3replaceValues(Object obj, Iterable iterable) {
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

    @Override // com.google.common.collect.s, defpackage.b33
    public /* bridge */ /* synthetic */ Collection get(Object obj) {
        return get(obj);
    }

    @Override // com.google.common.collect.s, defpackage.b33
    public /* bridge */ /* synthetic */ List get(Object obj) {
        return get(obj);
    }

    @Override // com.google.common.collect.s, defpackage.b33
    public /* bridge */ /* synthetic */ o get(Object obj) {
        return get(obj);
    }

    public static <K, V> q of(K k, V v) {
        q$a q_aBuilder = builder();
        q_aBuilder.l(k, v);
        return q_aBuilder.j();
    }

    public static <K, V> q of(K k, V v, K k2, V v2) {
        q$a q_aBuilder = builder();
        q_aBuilder.l(k, v);
        q_aBuilder.l(k2, v2);
        return q_aBuilder.j();
    }

    public static <K, V> q of(K k, V v, K k2, V v2, K k3, V v3) {
        q$a q_aBuilder = builder();
        q_aBuilder.l(k, v);
        q_aBuilder.l(k2, v2);
        q_aBuilder.l(k3, v3);
        return q_aBuilder.j();
    }

    public static <K, V> q of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        q$a q_aBuilder = builder();
        q_aBuilder.l(k, v);
        q_aBuilder.l(k2, v2);
        q_aBuilder.l(k3, v3);
        q_aBuilder.l(k4, v4);
        return q_aBuilder.j();
    }

    public static <K, V> q copyOf(Iterable<? extends Map$Entry<? extends K, ? extends V>> iterable) {
        return new q$a().n(iterable).j();
    }

    public static <K, V> q of() {
        return m.INSTANCE;
    }
}
