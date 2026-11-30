package com.google.common.collect;

import defpackage.fw3;
import defpackage.id2;
import defpackage.jw3;
import defpackage.kw3;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class p0 {
    public static boolean a(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static Set b(Set set, jw3 jw3Var) {
        if (set instanceof SortedSet) {
            return c((SortedSet) set, jw3Var);
        }
        if (!(set instanceof p0$b)) {
            return new p0$b((Set) fw3.n(set), (jw3) fw3.n(jw3Var));
        }
        p0$b p0_b = (p0$b) set;
        return new p0$b((Set) p0_b.a, kw3.c(p0_b.b, jw3Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SortedSet c(SortedSet sortedSet, jw3 jw3Var) {
        if (!(sortedSet instanceof p0$b)) {
            return new p0$c((SortedSet) fw3.n(sortedSet), (jw3) fw3.n(jw3Var));
        }
        p0$b p0_b = (p0$b) sortedSet;
        return new p0$c((SortedSet) p0_b.a, kw3.c(p0_b.b, jw3Var));
    }

    public static int d(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static p0$e e(Set set, Set set2) {
        fw3.o(set, "set1");
        fw3.o(set2, "set2");
        return new p0$a(set, set2);
    }

    public static HashSet f() {
        return new HashSet();
    }

    public static HashSet g(int i) {
        return new HashSet(z.e(i));
    }

    public static Set h() {
        return Collections.newSetFromMap(z.o());
    }

    public static boolean i(Set set, Collection collection) {
        fw3.n(collection);
        if (collection instanceof d0) {
            collection = ((d0) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? j(set, collection.iterator()) : id2.r(set.iterator(), collection);
    }

    public static boolean j(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    public static NavigableSet k(NavigableSet navigableSet) {
        return ((navigableSet instanceof o) || (navigableSet instanceof p0$f)) ? navigableSet : new p0$f(navigableSet);
    }
}
