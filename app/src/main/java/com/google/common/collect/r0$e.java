package com.google.common.collect;

import defpackage.co3;
import defpackage.gq3;
import defpackage.id2;
import defpackage.qt;
import defpackage.tm0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map$Entry;
import java.util.NavigableMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r0$e extends f {
    public final NavigableMap a;
    public final g0 b;

    public r0$e(NavigableMap navigableMap) {
        this.a = navigableMap;
        this.b = g0.all();
    }

    public static /* synthetic */ g0 c(r0$e r0_e) {
        return r0_e.b;
    }

    private NavigableMap g(g0 g0Var) {
        return g0Var.isConnected(this.b) ? new r0$e(this.a, g0Var.intersection(this.b)) : x.of();
    }

    @Override // com.google.common.collect.z$l
    public Iterator a() {
        Iterator it;
        boolean zHasLowerBound = this.b.hasLowerBound();
        NavigableMap navigableMap = this.a;
        if (zHasLowerBound) {
            Map$Entry map$EntryLowerEntry = navigableMap.lowerEntry((tm0) this.b.lowerEndpoint());
            if (map$EntryLowerEntry == null) {
                it = this.a.values().iterator();
            } else {
                boolean zIsLessThan = this.b.lowerBound.isLessThan(((g0) map$EntryLowerEntry.getValue()).upperBound);
                NavigableMap navigableMap2 = this.a;
                it = zIsLessThan ? navigableMap2.tailMap((tm0) map$EntryLowerEntry.getKey(), true).values().iterator() : navigableMap2.tailMap((tm0) this.b.lowerEndpoint(), true).values().iterator();
            }
        } else {
            it = navigableMap.values().iterator();
        }
        return new r0$e$a(this, it);
    }

    @Override // com.google.common.collect.f
    public Iterator b() {
        boolean zHasUpperBound = this.b.hasUpperBound();
        NavigableMap navigableMap = this.a;
        gq3 gq3VarP = id2.p((zHasUpperBound ? navigableMap.headMap((tm0) this.b.upperEndpoint(), false).descendingMap().values() : navigableMap.descendingMap().values()).iterator());
        if (gq3VarP.hasNext() && this.b.upperBound.isLessThan(((g0) gq3VarP.peek()).upperBound)) {
            gq3VarP.next();
        }
        return new r0$e$b(this, gq3VarP);
    }

    @Override // java.util.SortedMap
    public Comparator comparator() {
        return co3.natural();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return d(obj) != null;
    }

    public g0 d(Object obj) {
        Map$Entry map$EntryLowerEntry;
        if (obj instanceof tm0) {
            try {
                tm0 tm0Var = (tm0) obj;
                if (this.b.contains(tm0Var) && (map$EntryLowerEntry = this.a.lowerEntry(tm0Var)) != null && ((g0) map$EntryLowerEntry.getValue()).upperBound.equals(tm0Var)) {
                    return (g0) map$EntryLowerEntry.getValue();
                }
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public NavigableMap e(tm0 tm0Var, boolean z) {
        return g(g0.upTo(tm0Var, qt.forBoolean(z)));
    }

    public NavigableMap f(tm0 tm0Var, boolean z, tm0 tm0Var2, boolean z2) {
        return g(g0.range(tm0Var, qt.forBoolean(z), tm0Var2, qt.forBoolean(z2)));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return d(obj);
    }

    public NavigableMap h(tm0 tm0Var, boolean z) {
        return g(g0.downTo(tm0Var, qt.forBoolean(z)));
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap headMap(Object obj, boolean z) {
        return e((tm0) obj, z);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        if (this.b.equals(g0.all())) {
            return this.a.isEmpty();
        }
        return !a().hasNext();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.b.equals(g0.all()) ? this.a.size() : id2.v(a());
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return f((tm0) obj, z, (tm0) obj2, z2);
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap tailMap(Object obj, boolean z) {
        return h((tm0) obj, z);
    }

    public r0$e(NavigableMap navigableMap, g0 g0Var) {
        this.a = navigableMap;
        this.b = g0Var;
    }
}
