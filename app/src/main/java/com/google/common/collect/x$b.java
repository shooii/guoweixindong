package com.google.common.collect;

import defpackage.df0;
import defpackage.fw3;
import defpackage.qn5;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class x$b extends r$b {
    public transient Object[] f;
    public transient Object[] g;
    public final Comparator h;

    public x$b(Comparator comparator, int i) {
        this.h = (Comparator) fw3.n(comparator);
        this.f = new Object[i];
        this.g = new Object[i];
    }

    @Override // com.google.common.collect.r$b
    public /* bridge */ /* synthetic */ r a() {
        return m();
    }

    @Override // com.google.common.collect.r$b
    public /* bridge */ /* synthetic */ r c() {
        return n();
    }

    @Override // com.google.common.collect.r$b
    public /* bridge */ /* synthetic */ r d() {
        return o();
    }

    public final void f(int i) {
        Object[] objArr = this.f;
        if (i > objArr.length) {
            int iF = o$b.f(objArr.length, i);
            this.f = Arrays.copyOf(this.f, iF);
            this.g = Arrays.copyOf(this.g, iF);
        }
    }

    @Override // com.google.common.collect.r$b
    public /* bridge */ /* synthetic */ r$b h(Object obj, Object obj2) {
        return q(obj, obj2);
    }

    @Override // com.google.common.collect.r$b
    public /* bridge */ /* synthetic */ r$b i(Map$Entry map$Entry) {
        return r(map$Entry);
    }

    @Override // com.google.common.collect.r$b
    public /* bridge */ /* synthetic */ r$b j(Iterable iterable) {
        return s(iterable);
    }

    @Override // com.google.common.collect.r$b
    public /* bridge */ /* synthetic */ r$b k(Map map) {
        return t(map);
    }

    public x m() {
        return o();
    }

    public final x n() {
        throw new UnsupportedOperationException("ImmutableSortedMap.Builder does not yet implement buildKeepingLast()");
    }

    public x o() {
        int i = this.c;
        if (i == 0) {
            return x.emptyMap(this.h);
        }
        if (i == 1) {
            Comparator comparator = this.h;
            Object obj = this.f[0];
            Objects.requireNonNull(obj);
            Object obj2 = this.g[0];
            Objects.requireNonNull(obj2);
            return x.access$000(comparator, obj, obj2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.f, i);
        Arrays.sort(objArrCopyOf, this.h);
        Object[] objArr = new Object[this.c];
        for (int i2 = 0; i2 < this.c; i2++) {
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (this.h.compare(objArrCopyOf[i3], objArrCopyOf[i2]) == 0) {
                    StringBuilder sb = new StringBuilder("keys required to be distinct but compared as equal: ");
                    sb.append(objArrCopyOf[i3]);
                    qn5.a(sb, " and ", objArrCopyOf[i2]);
                    return null;
                }
            }
            Object obj3 = this.f[i2];
            Objects.requireNonNull(obj3);
            int iBinarySearch = Arrays.binarySearch(objArrCopyOf, obj3, this.h);
            Object obj4 = this.g[i2];
            Objects.requireNonNull(obj4);
            objArr[iBinarySearch] = obj4;
        }
        return new x(new m0(p.asImmutableList(objArrCopyOf), this.h), p.asImmutableList(objArr));
    }

    public x$b p(x$b x_b) {
        f(this.c + x_b.c);
        System.arraycopy(x_b.f, 0, this.f, this.c, x_b.c);
        System.arraycopy(x_b.g, 0, this.g, this.c, x_b.c);
        this.c += x_b.c;
        return this;
    }

    public x$b q(Object obj, Object obj2) {
        f(this.c + 1);
        df0.a(obj, obj2);
        Object[] objArr = this.f;
        int i = this.c;
        objArr[i] = obj;
        this.g[i] = obj2;
        this.c = i + 1;
        return this;
    }

    public x$b r(Map$Entry map$Entry) {
        super.i(map$Entry);
        return this;
    }

    public x$b s(Iterable iterable) {
        super.j(iterable);
        return this;
    }

    public x$b t(Map map) {
        super.k(map);
        return this;
    }

    public x$b(Comparator comparator) {
        this(comparator, 4);
    }
}
