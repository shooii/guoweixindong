package com.google.common.collect;

import defpackage.co3;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class w$a extends s$c {
    public w$a() {
    }

    @Override // com.google.common.collect.s$c
    public int d(int i, Iterable iterable) {
        return iterable instanceof Set ? Math.max(i, ((Set) iterable).size()) : i;
    }

    @Override // com.google.common.collect.s$c
    public o$b e(int i) {
        Comparator comparator = this.c;
        return comparator == null ? v.builderWithExpectedSize(i) : new y$a(comparator, i);
    }

    @Override // com.google.common.collect.s$c
    public /* bridge */ /* synthetic */ s$c f(Object obj, Object obj2) {
        return l(obj, obj2);
    }

    @Override // com.google.common.collect.s$c
    public /* bridge */ /* synthetic */ s$c g(Map$Entry map$Entry) {
        return m(map$Entry);
    }

    @Override // com.google.common.collect.s$c
    public /* bridge */ /* synthetic */ s$c i(Object obj, Iterable iterable) {
        return o(obj, iterable);
    }

    public w j() {
        Map map = this.a;
        if (map == null) {
            return w.of();
        }
        Collection collectionEntrySet = map.entrySet();
        Comparator comparator = this.b;
        if (comparator != null) {
            collectionEntrySet = co3.from(comparator).onKeys().immutableSortedCopy(collectionEntrySet);
        }
        return w.fromMapBuilderEntries(collectionEntrySet, this.c);
    }

    public w$a k(s$c s_c) {
        super.b(s_c);
        return this;
    }

    public w$a l(Object obj, Object obj2) {
        super.f(obj, obj2);
        return this;
    }

    public w$a m(Map$Entry map$Entry) {
        super.g(map$Entry);
        return this;
    }

    public w$a n(Iterable iterable) {
        super.h(iterable);
        return this;
    }

    public w$a o(Object obj, Iterable iterable) {
        super.i(obj, iterable);
        return this;
    }

    public w$a(int i) {
        super(i);
    }
}
