package com.google.common.collect;

import defpackage.co3;
import defpackage.gq3;
import defpackage.id2;
import defpackage.qt;
import defpackage.tm0;
import defpackage.z03;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map$Entry;
import java.util.NavigableMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r0$d extends f {
    public final NavigableMap a;
    public final NavigableMap b;
    public final g0 c;

    public r0$d(NavigableMap navigableMap, g0 g0Var) {
        this.a = navigableMap;
        this.b = new r0$e(navigableMap);
        this.c = g0Var;
    }

    public static /* synthetic */ g0 c(r0$d r0_d) {
        return r0_d.c;
    }

    @Override // com.google.common.collect.z$l
    public Iterator a() {
        Collection collectionValues;
        tm0 tm0VarBelowAll;
        boolean zHasLowerBound = this.c.hasLowerBound();
        NavigableMap navigableMap = this.b;
        if (zHasLowerBound) {
            collectionValues = navigableMap.tailMap((tm0) this.c.lowerEndpoint(), this.c.lowerBoundType() == qt.CLOSED).values();
        } else {
            collectionValues = navigableMap.values();
        }
        gq3 gq3VarP = id2.p(collectionValues.iterator());
        if (this.c.contains(tm0.belowAll()) && (!gq3VarP.hasNext() || ((g0) gq3VarP.peek()).lowerBound != tm0.belowAll())) {
            tm0VarBelowAll = tm0.belowAll();
        } else {
            if (!gq3VarP.hasNext()) {
                return id2.g();
            }
            tm0VarBelowAll = ((g0) gq3VarP.next()).upperBound;
        }
        return new r0$d$a(this, tm0VarBelowAll, gq3VarP);
    }

    @Override // com.google.common.collect.f
    public Iterator b() {
        tm0 tm0Var;
        gq3 gq3VarP = id2.p(this.b.headMap(this.c.hasUpperBound() ? (tm0) this.c.upperEndpoint() : tm0.aboveAll(), this.c.hasUpperBound() && this.c.upperBoundType() == qt.CLOSED).descendingMap().values().iterator());
        if (gq3VarP.hasNext()) {
            tm0Var = ((g0) gq3VarP.peek()).upperBound == tm0.aboveAll() ? ((g0) gq3VarP.next()).lowerBound : (tm0) this.a.higherKey(((g0) gq3VarP.peek()).upperBound);
        } else {
            if (!this.c.contains(tm0.belowAll()) || this.a.containsKey(tm0.belowAll())) {
                return id2.g();
            }
            tm0Var = (tm0) this.a.higherKey(tm0.belowAll());
        }
        return new r0$d$b(this, (tm0) z03.a(tm0Var, tm0.aboveAll()), gq3VarP);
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
        if (obj instanceof tm0) {
            try {
                tm0 tm0Var = (tm0) obj;
                Map$Entry map$EntryFirstEntry = h(tm0Var, true).firstEntry();
                if (map$EntryFirstEntry != null && ((tm0) map$EntryFirstEntry.getKey()).equals(tm0Var)) {
                    return (g0) map$EntryFirstEntry.getValue();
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

    public final NavigableMap g(g0 g0Var) {
        if (!this.c.isConnected(g0Var)) {
            return x.of();
        }
        return new r0$d(this.a, g0Var.intersection(this.c));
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
    public int size() {
        return id2.v(a());
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return f((tm0) obj, z, (tm0) obj2, z2);
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap tailMap(Object obj, boolean z) {
        return h((tm0) obj, z);
    }

    public r0$d(NavigableMap navigableMap) {
        this(navigableMap, g0.all());
    }
}
