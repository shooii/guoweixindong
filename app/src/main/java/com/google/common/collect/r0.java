package com.google.common.collect;

import defpackage.fw3;
import defpackage.h1;
import defpackage.i34;
import defpackage.tm0;
import java.io.Serializable;
import java.util.Map$Entry;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r0 extends h1 implements Serializable {

    @CheckForNull
    private transient Set<g0> asDescendingSetOfRanges;

    @CheckForNull
    private transient Set<g0> asRanges;

    @CheckForNull
    private transient i34 complement;
    final NavigableMap<tm0, g0> rangesByLowerBound;

    private r0(NavigableMap<tm0, g0> navigableMap) {
        this.rangesByLowerBound = navigableMap;
    }

    public static /* synthetic */ g0 access$600(r0 r0Var, g0 g0Var) {
        return r0Var.rangeEnclosing(g0Var);
    }

    public static <C extends Comparable<?>> r0 create() {
        return new r0(new TreeMap());
    }

    @CheckForNull
    private g0 rangeEnclosing(g0 g0Var) {
        fw3.n(g0Var);
        Map$Entry<tm0, g0> map$EntryFloorEntry = this.rangesByLowerBound.floorEntry(g0Var.lowerBound);
        if (map$EntryFloorEntry == null || !map$EntryFloorEntry.getValue().encloses(g0Var)) {
            return null;
        }
        return map$EntryFloorEntry.getValue();
    }

    private void replaceRangeWithSameLowerBound(g0 g0Var) {
        boolean zIsEmpty = g0Var.isEmpty();
        NavigableMap<tm0, g0> navigableMap = this.rangesByLowerBound;
        if (zIsEmpty) {
            navigableMap.remove(g0Var.lowerBound);
        } else {
            navigableMap.put(g0Var.lowerBound, g0Var);
        }
    }

    @Override // defpackage.h1
    public void add(g0 g0Var) {
        fw3.n(g0Var);
        if (g0Var.isEmpty()) {
            return;
        }
        tm0 tm0Var = g0Var.lowerBound;
        tm0 tm0Var2 = g0Var.upperBound;
        Map$Entry<tm0, g0> map$EntryLowerEntry = this.rangesByLowerBound.lowerEntry(tm0Var);
        if (map$EntryLowerEntry != null) {
            g0 value = map$EntryLowerEntry.getValue();
            if (value.upperBound.compareTo(tm0Var) >= 0) {
                if (value.upperBound.compareTo(tm0Var2) >= 0) {
                    tm0Var2 = value.upperBound;
                }
                tm0Var = value.lowerBound;
            }
        }
        Map$Entry<tm0, g0> map$EntryFloorEntry = this.rangesByLowerBound.floorEntry(tm0Var2);
        if (map$EntryFloorEntry != null) {
            g0 value2 = map$EntryFloorEntry.getValue();
            if (value2.upperBound.compareTo(tm0Var2) >= 0) {
                tm0Var2 = value2.upperBound;
            }
        }
        this.rangesByLowerBound.subMap(tm0Var, tm0Var2).clear();
        replaceRangeWithSameLowerBound(g0.create(tm0Var, tm0Var2));
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ void addAll(i34 i34Var) {
        super.addAll(i34Var);
    }

    public Set<g0> asDescendingSetOfRanges() {
        Set<g0> set = this.asDescendingSetOfRanges;
        if (set != null) {
            return set;
        }
        r0$b r0_b = new r0$b(this, this.rangesByLowerBound.descendingMap().values());
        this.asDescendingSetOfRanges = r0_b;
        return r0_b;
    }

    @Override // defpackage.i34
    public Set<g0> asRanges() {
        Set<g0> set = this.asRanges;
        if (set != null) {
            return set;
        }
        r0$b r0_b = new r0$b(this, this.rangesByLowerBound.values());
        this.asRanges = r0_b;
        return r0_b;
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // defpackage.i34
    public i34 complement() {
        i34 i34Var = this.complement;
        if (i34Var != null) {
            return i34Var;
        }
        r0$c r0_c = new r0$c(this);
        this.complement = r0_c;
        return r0_c;
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return super.contains(comparable);
    }

    @Override // defpackage.h1, defpackage.i34
    public boolean encloses(g0 g0Var) {
        fw3.n(g0Var);
        Map$Entry<tm0, g0> map$EntryFloorEntry = this.rangesByLowerBound.floorEntry(g0Var.lowerBound);
        return map$EntryFloorEntry != null && map$EntryFloorEntry.getValue().encloses(g0Var);
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ boolean enclosesAll(i34 i34Var) {
        return super.enclosesAll(i34Var);
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    public boolean intersects(g0 g0Var) {
        fw3.n(g0Var);
        Map$Entry<tm0, g0> map$EntryCeilingEntry = this.rangesByLowerBound.ceilingEntry(g0Var.lowerBound);
        if (map$EntryCeilingEntry != null && map$EntryCeilingEntry.getValue().isConnected(g0Var) && !map$EntryCeilingEntry.getValue().intersection(g0Var).isEmpty()) {
            return true;
        }
        Map$Entry<tm0, g0> map$EntryLowerEntry = this.rangesByLowerBound.lowerEntry(g0Var.lowerBound);
        return (map$EntryLowerEntry == null || !map$EntryLowerEntry.getValue().isConnected(g0Var) || map$EntryLowerEntry.getValue().intersection(g0Var).isEmpty()) ? false : true;
    }

    @Override // defpackage.h1, defpackage.i34
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // defpackage.h1
    @CheckForNull
    public g0 rangeContaining(Comparable<?> comparable) {
        fw3.n(comparable);
        Map$Entry<tm0, g0> map$EntryFloorEntry = this.rangesByLowerBound.floorEntry(tm0.belowValue(comparable));
        if (map$EntryFloorEntry == null || !map$EntryFloorEntry.getValue().contains(comparable)) {
            return null;
        }
        return map$EntryFloorEntry.getValue();
    }

    @Override // defpackage.h1
    public void remove(g0 g0Var) {
        fw3.n(g0Var);
        if (g0Var.isEmpty()) {
            return;
        }
        Map$Entry<tm0, g0> map$EntryLowerEntry = this.rangesByLowerBound.lowerEntry(g0Var.lowerBound);
        if (map$EntryLowerEntry != null) {
            g0 value = map$EntryLowerEntry.getValue();
            if (value.upperBound.compareTo(g0Var.lowerBound) >= 0) {
                if (g0Var.hasUpperBound() && value.upperBound.compareTo(g0Var.upperBound) >= 0) {
                    replaceRangeWithSameLowerBound(g0.create(g0Var.upperBound, value.upperBound));
                }
                replaceRangeWithSameLowerBound(g0.create(value.lowerBound, g0Var.lowerBound));
            }
        }
        Map$Entry<tm0, g0> map$EntryFloorEntry = this.rangesByLowerBound.floorEntry(g0Var.upperBound);
        if (map$EntryFloorEntry != null) {
            g0 value2 = map$EntryFloorEntry.getValue();
            if (g0Var.hasUpperBound() && value2.upperBound.compareTo(g0Var.upperBound) >= 0) {
                replaceRangeWithSameLowerBound(g0.create(g0Var.upperBound, value2.upperBound));
            }
        }
        this.rangesByLowerBound.subMap(g0Var.lowerBound, g0Var.upperBound).clear();
    }

    @Override // defpackage.h1, defpackage.i34
    public /* bridge */ /* synthetic */ void removeAll(i34 i34Var) {
        super.removeAll(i34Var);
    }

    public g0 span() {
        Map$Entry<tm0, g0> map$EntryFirstEntry = this.rangesByLowerBound.firstEntry();
        Map$Entry<tm0, g0> map$EntryLastEntry = this.rangesByLowerBound.lastEntry();
        if (map$EntryFirstEntry != null && map$EntryLastEntry != null) {
            return g0.create(map$EntryFirstEntry.getValue().lowerBound, map$EntryLastEntry.getValue().upperBound);
        }
        gv.a();
        return null;
    }

    public i34 subRangeSet(g0 g0Var) {
        return g0Var.equals(g0.all()) ? this : new r0$f(this, g0Var);
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ void addAll(Iterable iterable) {
        super.addAll(iterable);
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ void removeAll(Iterable iterable) {
        super.removeAll(iterable);
    }

    @Override // defpackage.h1
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable iterable) {
        return super.enclosesAll(iterable);
    }

    public /* synthetic */ r0(NavigableMap navigableMap, r0$a r0_a) {
        this(navigableMap);
    }

    public static <C extends Comparable<?>> r0 create(i34 i34Var) {
        r0 r0VarCreate = create();
        r0VarCreate.addAll(i34Var);
        return r0VarCreate;
    }

    public static <C extends Comparable<?>> r0 create(Iterable<g0> iterable) {
        r0 r0VarCreate = create();
        r0VarCreate.addAll(iterable);
        return r0VarCreate;
    }
}
