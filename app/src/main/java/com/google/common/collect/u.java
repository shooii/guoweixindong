package com.google.common.collect;

import defpackage.co3;
import defpackage.fw3;
import defpackage.h1;
import defpackage.hd2;
import defpackage.i34;
import defpackage.n82;
import defpackage.o82;
import defpackage.tm0;
import defpackage.xm5;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class u extends h1 implements Serializable {

    @CheckForNull
    private transient u complement;
    private final transient p ranges;
    private static final u EMPTY = new u(p.of());
    private static final u ALL = new u(p.of(g0.all()));

    private u(p pVar, u uVar) {
        this.ranges = pVar;
        this.complement = uVar;
    }

    public static /* synthetic */ p access$000(u uVar) {
        return uVar.ranges;
    }

    public static <C extends Comparable> u all() {
        return ALL;
    }

    public static <C extends Comparable<?>> u$d builder() {
        return new u$d();
    }

    public static <C extends Comparable> u copyOf(i34 i34Var) {
        fw3.n(i34Var);
        if (i34Var.isEmpty()) {
            return of();
        }
        if (i34Var.encloses(g0.all())) {
            return all();
        }
        if (i34Var instanceof u) {
            u uVar = (u) i34Var;
            if (!uVar.isPartialView()) {
                return uVar;
            }
        }
        return new u(p.copyOf((Collection) i34Var.asRanges()));
    }

    private p intersectRanges(g0 g0Var) {
        if (this.ranges.isEmpty() || g0Var.isEmpty()) {
            return p.of();
        }
        if (g0Var.encloses(span())) {
            return this.ranges;
        }
        int iA = g0Var.hasLowerBound() ? q0.a(this.ranges, new o82(), g0Var.lowerBound, q0$c.FIRST_AFTER, q0$b.NEXT_HIGHER) : 0;
        boolean zHasUpperBound = g0Var.hasUpperBound();
        p pVar = this.ranges;
        int iA2 = (zHasUpperBound ? q0.a(pVar, new n82(), g0Var.upperBound, q0$c.FIRST_PRESENT, q0$b.NEXT_HIGHER) : pVar.size()) - iA;
        return iA2 == 0 ? p.of() : new u$a(this, iA2, iA, g0Var);
    }

    public static <C extends Comparable> u of(g0 g0Var) {
        fw3.n(g0Var);
        if (g0Var.isEmpty()) {
            return of();
        }
        return g0Var.equals(g0.all()) ? all() : new u(p.of(g0Var));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<? super E>> Collector<g0, ?, u> toImmutableRangeSet() {
        return h.y();
    }

    public static <C extends Comparable<?>> u unionOf(Iterable<g0> iterable) {
        return copyOf(r0.create(iterable));
    }

    @Override // defpackage.h1
    @Deprecated
    public void add(g0 g0Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.h1
    @Deprecated
    public void addAll(i34 i34Var) {
        throw new UnsupportedOperationException();
    }

    public v asDescendingSetOfRanges() {
        return this.ranges.isEmpty() ? v.of() : new m0(this.ranges.reverse(), g0.rangeLexOrdering().reverse());
    }

    @Override // defpackage.i34
    public v asRanges() {
        return this.ranges.isEmpty() ? v.of() : new m0(this.ranges, g0.rangeLexOrdering());
    }

    public y asSet(k kVar) {
        fw3.n(kVar);
        if (isEmpty()) {
            return y.of();
        }
        g0 g0VarCanonical = span().canonical(kVar);
        if (!g0VarCanonical.hasLowerBound()) {
            xm5.a("Neither the DiscreteDomain nor this range set are bounded below");
            return null;
        }
        if (!g0VarCanonical.hasUpperBound()) {
            try {
                kVar.maxValue();
            } catch (NoSuchElementException unused) {
                xm5.a("Neither the DiscreteDomain nor this range set are bounded above");
                return null;
            }
        }
        return new u$b(this, kVar);
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // defpackage.i34
    public u complement() {
        u uVar = this.complement;
        if (uVar != null) {
            return uVar;
        }
        if (this.ranges.isEmpty()) {
            u uVarAll = all();
            this.complement = uVarAll;
            return uVarAll;
        }
        if (this.ranges.size() == 1 && ((g0) this.ranges.get(0)).equals(g0.all())) {
            u uVarOf = of();
            this.complement = uVarOf;
            return uVarOf;
        }
        u uVar2 = new u(new u$e(this), this);
        this.complement = uVar2;
        return uVar2;
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    public u difference(i34 i34Var) {
        r0 r0VarCreate = r0.create(this);
        r0VarCreate.removeAll(i34Var);
        return copyOf(r0VarCreate);
    }

    @Override // defpackage.h1, defpackage.i34
    public boolean encloses(g0 g0Var) {
        int iB = q0.b(this.ranges, new n82(), g0Var.lowerBound, co3.natural(), q0$c.ANY_PRESENT, q0$b.NEXT_LOWER);
        return iB != -1 && ((g0) this.ranges.get(iB)).encloses(g0Var);
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ boolean enclosesAll(i34 i34Var) {
        return super.enclosesAll(i34Var);
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    public u intersection(i34 i34Var) {
        r0 r0VarCreate = r0.create(this);
        r0VarCreate.removeAll(i34Var.complement());
        return copyOf(r0VarCreate);
    }

    public boolean intersects(g0 g0Var) {
        int iB = q0.b(this.ranges, new n82(), g0Var.lowerBound, co3.natural(), q0$c.ANY_PRESENT, q0$b.NEXT_HIGHER);
        if (iB < this.ranges.size() && ((g0) this.ranges.get(iB)).isConnected(g0Var) && !((g0) this.ranges.get(iB)).intersection(g0Var).isEmpty()) {
            return true;
        }
        if (iB <= 0) {
            return false;
        }
        int i = iB - 1;
        return ((g0) this.ranges.get(i)).isConnected(g0Var) && !((g0) this.ranges.get(i)).intersection(g0Var).isEmpty();
    }

    @Override // defpackage.h1, defpackage.i34
    public boolean isEmpty() {
        return this.ranges.isEmpty();
    }

    public boolean isPartialView() {
        return this.ranges.isPartialView();
    }

    @Override // defpackage.h1
    @CheckForNull
    public g0 rangeContaining(Comparable comparable) {
        int iB = q0.b(this.ranges, new n82(), tm0.belowValue(comparable), co3.natural(), q0$c.ANY_PRESENT, q0$b.NEXT_LOWER);
        if (iB != -1) {
            g0 g0Var = (g0) this.ranges.get(iB);
            if (g0Var.contains(comparable)) {
                return g0Var;
            }
        }
        return null;
    }

    @Override // defpackage.h1
    @Deprecated
    public void remove(g0 g0Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.h1, defpackage.i34
    @Deprecated
    public void removeAll(i34 i34Var) {
        throw new UnsupportedOperationException();
    }

    public g0 span() {
        if (this.ranges.isEmpty()) {
            gv.a();
            return null;
        }
        tm0 tm0Var = ((g0) this.ranges.get(0)).lowerBound;
        p pVar = this.ranges;
        return g0.create(tm0Var, ((g0) pVar.get(pVar.size() - 1)).upperBound);
    }

    public u subRangeSet(g0 g0Var) {
        if (!isEmpty()) {
            g0 g0VarSpan = span();
            if (g0Var.encloses(g0VarSpan)) {
                return this;
            }
            if (g0Var.isConnected(g0VarSpan)) {
                return new u(intersectRanges(g0Var));
            }
        }
        return of();
    }

    public u union(i34 i34Var) {
        return unionOf(hd2.d(asRanges(), i34Var.asRanges()));
    }

    public Object writeReplace() {
        return new u$f(this.ranges);
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll(iterable);
    }

    @Override // defpackage.h1
    @Deprecated
    public void addAll(Iterable<g0> iterable) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.h1
    @Deprecated
    public void removeAll(Iterable<g0> iterable) {
        throw new UnsupportedOperationException();
    }

    public u(p pVar) {
        this.ranges = pVar;
    }

    @Override // defpackage.i34
    public /* bridge */ /* synthetic */ Set asRanges() {
        return asRanges();
    }

    /* JADX INFO: renamed from: asDescendingSetOfRanges, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Set m4asDescendingSetOfRanges() {
        return asDescendingSetOfRanges();
    }

    /* JADX INFO: renamed from: subRangeSet, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i34 m5subRangeSet(g0 g0Var) {
        return subRangeSet(g0Var);
    }

    public static <C extends Comparable> u of() {
        return EMPTY;
    }

    public static <C extends Comparable<?>> u copyOf(Iterable<g0> iterable) {
        return new u$d().b(iterable).c();
    }

    @Override // defpackage.i34
    public /* bridge */ /* synthetic */ i34 complement() {
        return complement();
    }
}
