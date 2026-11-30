package com.google.common.collect;

import defpackage.co3;
import defpackage.e65;
import defpackage.nj5;
import defpackage.qc2;
import defpackage.qt;
import defpackage.rx0;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Iterator;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class u$b extends y {
    private final k domain;

    @CheckForNull
    private transient Integer size;
    final /* synthetic */ u this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u$b(u uVar, k kVar) {
        super(co3.natural());
        this.this$0 = uVar;
        this.domain = kVar;
    }

    public static /* synthetic */ k access$100(u$b u_b) {
        return u_b.domain;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return this.this$0.contains((Comparable) obj);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // com.google.common.collect.y
    public y createDescendingSet() {
        return new rx0(this);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public e65 descendingIterator() {
        return new u$b$b(this);
    }

    public y headSetImpl(Comparable comparable, boolean z) {
        return subSet(g0.upTo(comparable, qt.forBoolean(z)));
    }

    @Override // com.google.common.collect.y
    public int indexOf(@CheckForNull Object obj) {
        if (!contains(obj)) {
            return -1;
        }
        Objects.requireNonNull(obj);
        Comparable comparable = (Comparable) obj;
        e65 it = u.access$000(this.this$0).iterator();
        long size = 0;
        while (it.hasNext()) {
            g0 g0Var = (g0) it.next();
            boolean zContains = g0Var.contains(comparable);
            k kVar = this.domain;
            if (zContains) {
                return qc2.m(size + ((long) j.create(g0Var, kVar).indexOf(comparable)));
            }
            size += (long) j.create(g0Var, kVar).size();
        }
        nj5.a("impossible");
        return 0;
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return u.access$000(this.this$0).isPartialView();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public e65 iterator() {
        return new u$b$a(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Integer numValueOf = this.size;
        if (numValueOf == null) {
            e65 it = u.access$000(this.this$0).iterator();
            long size = 0;
            while (it.hasNext()) {
                size += (long) j.create((g0) it.next(), this.domain).size();
                if (size >= 2147483647L) {
                    break;
                }
            }
            numValueOf = Integer.valueOf(qc2.m(size));
            this.size = numValueOf;
        }
        return numValueOf.intValue();
    }

    public y subSet(g0 g0Var) {
        return this.this$0.subRangeSet(g0Var).asSet(this.domain);
    }

    public y subSetImpl(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        return (z || z2 || g0.compareOrThrow(comparable, comparable2) != 0) ? subSet(g0.range(comparable, qt.forBoolean(z), comparable2, qt.forBoolean(z2))) : y.of();
    }

    public y tailSetImpl(Comparable comparable, boolean z) {
        return subSet(g0.downTo(comparable, qt.forBoolean(z)));
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return u.access$000(this.this$0).toString();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o
    public Object writeReplace() {
        return new u$c(u.access$000(this.this$0), this.domain);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return descendingIterator();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // com.google.common.collect.y
    public /* bridge */ /* synthetic */ y headSetImpl(Object obj, boolean z) {
        return headSetImpl((Comparable) obj, z);
    }

    @Override // com.google.common.collect.y
    public /* bridge */ /* synthetic */ y tailSetImpl(Object obj, boolean z) {
        return tailSetImpl((Comparable) obj, z);
    }

    @Override // com.google.common.collect.y
    public /* bridge */ /* synthetic */ y subSetImpl(Object obj, boolean z, Object obj2, boolean z2) {
        return subSetImpl((Comparable) obj, z, (Comparable) obj2, z2);
    }
}
