package com.google.common.collect;

import defpackage.co3;
import defpackage.fw3;
import defpackage.h34;
import defpackage.hd2;
import defpackage.jw3;
import defpackage.mj5;
import defpackage.qt;
import defpackage.tm0;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class g0 extends h34 implements jw3, Serializable {
    private static final g0 ALL = new g0(tm0.belowAll(), tm0.aboveAll());
    private static final long serialVersionUID = 0;
    final tm0 lowerBound;
    final tm0 upperBound;

    private g0(tm0 tm0Var, tm0 tm0Var2) {
        this.lowerBound = (tm0) fw3.n(tm0Var);
        this.upperBound = (tm0) fw3.n(tm0Var2);
        if (tm0Var.compareTo(tm0Var2) > 0 || tm0Var == tm0.aboveAll() || tm0Var2 == tm0.belowAll()) {
            yt.a("Invalid range: ", toString(tm0Var, tm0Var2));
            throw null;
        }
    }

    public static <C extends Comparable<?>> g0 all() {
        return ALL;
    }

    public static <C extends Comparable<?>> g0 atLeast(C c) {
        return create(tm0.belowValue(c), tm0.aboveAll());
    }

    public static <C extends Comparable<?>> g0 atMost(C c) {
        return create(tm0.belowAll(), tm0.aboveValue(c));
    }

    public static <C extends Comparable<?>> g0 closed(C c, C c2) {
        return create(tm0.belowValue(c), tm0.aboveValue(c2));
    }

    public static <C extends Comparable<?>> g0 closedOpen(C c, C c2) {
        return create(tm0.belowValue(c), tm0.belowValue(c2));
    }

    public static int compareOrThrow(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    public static <C extends Comparable<?>> g0 create(tm0 tm0Var, tm0 tm0Var2) {
        return new g0(tm0Var, tm0Var2);
    }

    public static <C extends Comparable<?>> g0 downTo(C c, qt qtVar) {
        int i = g0$a.a[qtVar.ordinal()];
        if (i == 1) {
            return greaterThan(c);
        }
        if (i == 2) {
            return atLeast(c);
        }
        mj5.a();
        return null;
    }

    public static <C extends Comparable<?>> g0 encloseAll(Iterable<C> iterable) {
        fw3.n(iterable);
        if (iterable instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) iterable;
            Comparator comparator = sortedSet.comparator();
            if (co3.natural().equals(comparator) || comparator == null) {
                return closed((Comparable) sortedSet.first(), (Comparable) sortedSet.last());
            }
        }
        Iterator<C> it = iterable.iterator();
        Comparable comparable = (Comparable) fw3.n(it.next());
        Comparable comparable2 = comparable;
        while (it.hasNext()) {
            Comparable comparable3 = (Comparable) fw3.n(it.next());
            comparable = (Comparable) co3.natural().min(comparable, comparable3);
            comparable2 = (Comparable) co3.natural().max(comparable2, comparable3);
        }
        return closed(comparable, comparable2);
    }

    public static <C extends Comparable<?>> g0 greaterThan(C c) {
        return create(tm0.aboveValue(c), tm0.aboveAll());
    }

    public static <C extends Comparable<?>> g0 lessThan(C c) {
        return create(tm0.belowAll(), tm0.belowValue(c));
    }

    public static <C extends Comparable<?>> g0 open(C c, C c2) {
        return create(tm0.aboveValue(c), tm0.belowValue(c2));
    }

    public static <C extends Comparable<?>> g0 openClosed(C c, C c2) {
        return create(tm0.aboveValue(c), tm0.aboveValue(c2));
    }

    public static <C extends Comparable<?>> g0 range(C c, qt qtVar, C c2, qt qtVar2) {
        fw3.n(qtVar);
        fw3.n(qtVar2);
        qt qtVar3 = qt.OPEN;
        return create(qtVar == qtVar3 ? tm0.aboveValue(c) : tm0.belowValue(c), qtVar2 == qtVar3 ? tm0.belowValue(c2) : tm0.aboveValue(c2));
    }

    public static <C extends Comparable<?>> co3 rangeLexOrdering() {
        return g0$b.INSTANCE;
    }

    public static <C extends Comparable<?>> g0 singleton(C c) {
        return closed(c, c);
    }

    private static String toString(tm0 tm0Var, tm0 tm0Var2) {
        StringBuilder sb = new StringBuilder(16);
        tm0Var.describeAsLowerBound(sb);
        sb.append("..");
        tm0Var2.describeAsUpperBound(sb);
        return sb.toString();
    }

    public static <C extends Comparable<?>> g0 upTo(C c, qt qtVar) {
        int i = g0$a.a[qtVar.ordinal()];
        if (i == 1) {
            return lessThan(c);
        }
        if (i == 2) {
            return atMost(c);
        }
        mj5.a();
        return null;
    }

    @Override // defpackage.jw3
    @Deprecated
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        return apply((Comparable) obj);
    }

    public g0 canonical(k kVar) {
        fw3.n(kVar);
        tm0 tm0VarCanonical = this.lowerBound.canonical(kVar);
        tm0 tm0VarCanonical2 = this.upperBound.canonical(kVar);
        return (tm0VarCanonical == this.lowerBound && tm0VarCanonical2 == this.upperBound) ? this : create(tm0VarCanonical, tm0VarCanonical2);
    }

    public boolean contains(Comparable comparable) {
        fw3.n(comparable);
        return this.lowerBound.isLessThan(comparable) && !this.upperBound.isLessThan(comparable);
    }

    public boolean containsAll(Iterable<Comparable> iterable) {
        if (hd2.i(iterable)) {
            return true;
        }
        if (iterable instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) iterable;
            Comparator comparator = sortedSet.comparator();
            if (co3.natural().equals(comparator) || comparator == null) {
                return contains((Comparable) sortedSet.first()) && contains((Comparable) sortedSet.last());
            }
        }
        Iterator<Comparable> it = iterable.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean encloses(g0 g0Var) {
        return this.lowerBound.compareTo(g0Var.lowerBound) <= 0 && this.upperBound.compareTo(g0Var.upperBound) >= 0;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof g0) {
            g0 g0Var = (g0) obj;
            if (this.lowerBound.equals(g0Var.lowerBound) && this.upperBound.equals(g0Var.upperBound)) {
                return true;
            }
        }
        return false;
    }

    public g0 gap(g0 g0Var) {
        if (this.lowerBound.compareTo(g0Var.upperBound) < 0 && g0Var.lowerBound.compareTo(this.upperBound) < 0) {
            jm0.a("Ranges have a nonempty intersection: ", this, ", ", g0Var);
            return null;
        }
        boolean z = this.lowerBound.compareTo(g0Var.lowerBound) < 0;
        g0 g0Var2 = z ? this : g0Var;
        if (z) {
            this = g0Var;
        }
        return create(g0Var2.upperBound, this.lowerBound);
    }

    public boolean hasLowerBound() {
        return this.lowerBound != tm0.belowAll();
    }

    public boolean hasUpperBound() {
        return this.upperBound != tm0.aboveAll();
    }

    public int hashCode() {
        return (this.lowerBound.hashCode() * 31) + this.upperBound.hashCode();
    }

    public g0 intersection(g0 g0Var) {
        int iCompareTo = this.lowerBound.compareTo(g0Var.lowerBound);
        int iCompareTo2 = this.upperBound.compareTo(g0Var.upperBound);
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return this;
        }
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return g0Var;
        }
        tm0 tm0Var = iCompareTo >= 0 ? this.lowerBound : g0Var.lowerBound;
        tm0 tm0Var2 = iCompareTo2 <= 0 ? this.upperBound : g0Var.upperBound;
        fw3.k(tm0Var.compareTo(tm0Var2) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, g0Var);
        return create(tm0Var, tm0Var2);
    }

    public boolean isConnected(g0 g0Var) {
        return this.lowerBound.compareTo(g0Var.upperBound) <= 0 && g0Var.lowerBound.compareTo(this.upperBound) <= 0;
    }

    public boolean isEmpty() {
        return this.lowerBound.equals(this.upperBound);
    }

    public tm0 lowerBound() {
        return this.lowerBound;
    }

    public qt lowerBoundType() {
        return this.lowerBound.typeAsLowerBound();
    }

    public Comparable lowerEndpoint() {
        return this.lowerBound.endpoint();
    }

    public Object readResolve() {
        return equals(ALL) ? all() : this;
    }

    public g0 span(g0 g0Var) {
        int iCompareTo = this.lowerBound.compareTo(g0Var.lowerBound);
        int iCompareTo2 = this.upperBound.compareTo(g0Var.upperBound);
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return this;
        }
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return g0Var;
        }
        tm0 tm0Var = iCompareTo <= 0 ? this.lowerBound : g0Var.lowerBound;
        if (iCompareTo2 < 0) {
            this = g0Var;
        }
        return create(tm0Var, this.upperBound);
    }

    public tm0 upperBound() {
        return this.upperBound;
    }

    public qt upperBoundType() {
        return this.upperBound.typeAsUpperBound();
    }

    public Comparable upperEndpoint() {
        return this.upperBound.endpoint();
    }

    @Deprecated
    public boolean apply(Comparable comparable) {
        return contains(comparable);
    }

    public String toString() {
        return toString(this.lowerBound, this.upperBound);
    }
}
