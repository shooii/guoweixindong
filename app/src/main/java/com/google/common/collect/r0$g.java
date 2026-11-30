package com.google.common.collect;

import defpackage.co3;
import defpackage.fw3;
import defpackage.id2;
import defpackage.qt;
import defpackage.tm0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r0$g extends f {
    public final g0 a;
    public final g0 b;
    public final NavigableMap c;
    public final NavigableMap d;

    public r0$g(g0 g0Var, g0 g0Var2, NavigableMap navigableMap) {
        this.a = (g0) fw3.n(g0Var);
        this.b = (g0) fw3.n(g0Var2);
        this.c = (NavigableMap) fw3.n(navigableMap);
        this.d = new r0$e(navigableMap);
    }

    public static /* synthetic */ g0 c(r0$g r0_g) {
        return r0_g.b;
    }

    public static /* synthetic */ g0 d(r0$g r0_g) {
        return r0_g.a;
    }

    private NavigableMap h(g0 g0Var) {
        return !g0Var.isConnected(this.a) ? x.of() : new r0$g(this.a.intersection(g0Var), this.b, this.c);
    }

    @Override // com.google.common.collect.z$l
    public Iterator a() {
        Iterator it;
        if (this.b.isEmpty()) {
            return id2.g();
        }
        if (this.a.upperBound.isLessThan(this.b.lowerBound)) {
            return id2.g();
        }
        if (this.a.lowerBound.isLessThan(this.b.lowerBound)) {
            it = this.d.tailMap(this.b.lowerBound, false).values().iterator();
        } else {
            it = this.c.tailMap((tm0) this.a.lowerBound.endpoint(), this.a.lowerBoundType() == qt.CLOSED).values().iterator();
        }
        return new r0$g$a(this, it, (tm0) co3.natural().min(this.a.upperBound, tm0.belowValue(this.b.upperBound)));
    }

    @Override // com.google.common.collect.f
    public Iterator b() {
        if (this.b.isEmpty()) {
            return id2.g();
        }
        tm0 tm0Var = (tm0) co3.natural().min(this.a.upperBound, tm0.belowValue(this.b.upperBound));
        return new r0$g$b(this, this.c.headMap((tm0) tm0Var.endpoint(), tm0Var.typeAsUpperBound() == qt.CLOSED).descendingMap().values().iterator());
    }

    @Override // java.util.SortedMap
    public Comparator comparator() {
        return co3.natural();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return e(obj) != null;
    }

    public g0 e(Object obj) {
        if (obj instanceof tm0) {
            try {
                tm0 tm0Var = (tm0) obj;
                if (this.a.contains(tm0Var) && tm0Var.compareTo(this.b.lowerBound) >= 0 && tm0Var.compareTo(this.b.upperBound) < 0) {
                    boolean zEquals = tm0Var.equals(this.b.lowerBound);
                    NavigableMap navigableMap = this.c;
                    if (zEquals) {
                        g0 g0Var = (g0) z.A(navigableMap.floorEntry(tm0Var));
                        if (g0Var != null && g0Var.upperBound.compareTo(this.b.lowerBound) > 0) {
                            return g0Var.intersection(this.b);
                        }
                    } else {
                        g0 g0Var2 = (g0) navigableMap.get(tm0Var);
                        if (g0Var2 != null) {
                            return g0Var2.intersection(this.b);
                        }
                    }
                }
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public NavigableMap f(tm0 tm0Var, boolean z) {
        return h(g0.upTo(tm0Var, qt.forBoolean(z)));
    }

    public NavigableMap g(tm0 tm0Var, boolean z, tm0 tm0Var2, boolean z2) {
        return h(g0.range(tm0Var, qt.forBoolean(z), tm0Var2, qt.forBoolean(z2)));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return e(obj);
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap headMap(Object obj, boolean z) {
        return f((tm0) obj, z);
    }

    public NavigableMap i(tm0 tm0Var, boolean z) {
        return h(g0.downTo(tm0Var, qt.forBoolean(z)));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return id2.v(a());
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return g((tm0) obj, z, (tm0) obj2, z2);
    }

    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap tailMap(Object obj, boolean z) {
        return i((tm0) obj, z);
    }

    public /* synthetic */ r0$g(g0 g0Var, g0 g0Var2, NavigableMap navigableMap, r0$a r0_a) {
        this(g0Var, g0Var2, navigableMap);
    }
}
