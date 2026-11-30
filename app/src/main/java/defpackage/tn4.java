package defpackage;

import android.os.Build$VERSION;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tn4 {
    public static final tn4 a = new tn4();
    public static final bi0$a b;
    public static final Map c;
    public static final Map d;

    static {
        Class cls = Long.TYPE;
        cls.getClass();
        bi0$a bi0_aA = bi0$a.a("camera2.streamSpec.streamUseCase", cls);
        bi0_aA.getClass();
        b = bi0_aA;
        Map mapB = kr2.b();
        int i = Build$VERSION.SDK_INT;
        if (i >= 33) {
            k75$b k75_b = k75$b.PREVIEW;
            k75$b k75_b2 = k75$b.METERING_REPEATING;
            k75$b k75_b3 = k75$b.IMAGE_ANALYSIS;
            mapB.put(4L, uf4.f(new k75$b[]{k75_b, k75_b2, k75_b3}));
            mapB.put(1L, uf4.f(new k75$b[]{k75_b, k75_b2, k75_b3}));
            mapB.put(2L, tf4.c(k75$b.IMAGE_CAPTURE));
            mapB.put(3L, tf4.c(k75$b.VIDEO_CAPTURE));
        }
        c = kr2.a(mapB);
        Map mapB2 = kr2.b();
        if (i >= 33) {
            k75$b k75_b4 = k75$b.PREVIEW;
            k75$b k75_b5 = k75$b.IMAGE_CAPTURE;
            k75$b k75_b6 = k75$b.VIDEO_CAPTURE;
            mapB2.put(4L, uf4.f(new k75$b[]{k75_b4, k75_b5, k75_b6}));
            mapB2.put(3L, uf4.f(new k75$b[]{k75_b4, k75_b6}));
        }
        d = kr2.a(mapB2);
    }

    public static final boolean a(Map map, Map map2, List list) {
        List listK;
        map.getClass();
        map2.getClass();
        list.getClass();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            long value = ((ps4) list.get(i)).i().getValue();
            if (map.containsKey(Integer.valueOf(i))) {
                ff ffVar = (ff) map.get(Integer.valueOf(i));
                tn4 tn4Var = a;
                ffVar.getClass();
                k75$b k75_b = ffVar.b().size() == 1 ? (k75$b) ffVar.b().get(0) : k75$b.STREAM_SHARING;
                k75_b.getClass();
                List listB = ffVar.b();
                listB.getClass();
                if (!tn4Var.g(k75_b, value, listB)) {
                    return false;
                }
            } else {
                if (!map2.containsKey(Integer.valueOf(i))) {
                    nj5.a("SurfaceConfig does not map to any use case");
                    return false;
                }
                Object obj = map2.get(Integer.valueOf(i));
                obj.getClass();
                j75 j75Var = (j75) obj;
                tn4 tn4Var2 = a;
                k75$b k75_bS = j75Var.S();
                k75_bS.getClass();
                if (j75Var.S() == k75$b.STREAM_SHARING) {
                    listK = ((ln4) j75Var).e0();
                    listK.getClass();
                } else {
                    listK = hf0.k();
                }
                if (!tn4Var2.g(k75_bS, value, listK)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean c(r30 r30Var, List list) {
        long[] jArr;
        r30Var.getClass();
        list.getClass();
        if (Build$VERSION.SDK_INT < 33 || (jArr = (long[]) r30Var.a(sn4.a())) == null || jArr.length == 0) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (long j : jArr) {
            hashSet.add(Long.valueOf(j));
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(Long.valueOf(((ps4) it.next()).i().getValue()))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean d(List list, List list2) {
        list.getClass();
        list2.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ff ffVar = (ff) it.next();
            List listB = ffVar.b();
            listB.getClass();
            k75$b k75_b = (k75$b) listB.get(0);
            tn4 tn4Var = a;
            bi0 bi0VarE = ffVar.e();
            bi0VarE.getClass();
            k75_b.getClass();
            if (tn4Var.j(bi0VarE, k75_b)) {
                return true;
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            j75 j75Var = (j75) it2.next();
            tn4 tn4Var2 = a;
            k75$b k75_bS = j75Var.S();
            k75_bS.getClass();
            if (tn4Var2.j(j75Var, k75_bS)) {
                return true;
            }
        }
        return false;
    }

    public static final k20 e(j75 j75Var) {
        j75Var.getClass();
        g33 g33VarH0 = g33.h0();
        g33VarH0.getClass();
        bi0$a bi0_a = k20.Q;
        if (j75Var.e(bi0_a)) {
            g33VarH0.I(bi0_a, j75Var.d(bi0_a));
        }
        bi0$a bi0_a2 = j75.H;
        if (j75Var.e(bi0_a2)) {
            g33VarH0.I(bi0_a2, j75Var.d(bi0_a2));
        }
        bi0$a bi0_a3 = k62.P;
        if (j75Var.e(bi0_a3)) {
            g33VarH0.I(bi0_a3, j75Var.d(bi0_a3));
        }
        bi0$a bi0_a4 = w62.j;
        if (j75Var.e(bi0_a4)) {
            g33VarH0.I(bi0_a4, j75Var.d(bi0_a4));
        }
        return new k20(g33VarH0);
    }

    public static final boolean h(r30 r30Var) {
        long[] jArr;
        r30Var.getClass();
        return (Build$VERSION.SDK_INT < 33 || (jArr = (long[]) r30Var.a(sn4.a())) == null || jArr.length == 0) ? false : true;
    }

    public static final boolean k(r30 r30Var, List list, Map map, Map map2) {
        r30Var.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        int i = 0;
        if (Build$VERSION.SDK_INT < 33) {
            return false;
        }
        ArrayList arrayList = new ArrayList(map.keySet());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hw3.g(((ff) it.next()).e());
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            hw3.g(((nn4) hw3.g(map.get((j75) obj))).d());
        }
        long[] jArr = (long[]) r30Var.a(sn4.a());
        if (jArr != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j : jArr) {
                hashSet.add(Long.valueOf(j));
            }
            if (a.i(list, arrayList, hashSet)) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ff ffVar = (ff) it2.next();
                    bi0 bi0VarE = ffVar.e();
                    tn4 tn4Var = a;
                    bi0VarE.getClass();
                    bi0 bi0VarF = tn4Var.f(bi0VarE, (Long) bi0VarE.d(k20.Q));
                    if (bi0VarF != null) {
                        map2.put(ffVar, ffVar.k(bi0VarF));
                    }
                }
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    j75 j75Var = (j75) obj2;
                    nn4 nn4Var = (nn4) map.get(j75Var);
                    nn4Var.getClass();
                    bi0 bi0VarD = nn4Var.d();
                    tn4 tn4Var2 = a;
                    bi0VarD.getClass();
                    bi0 bi0VarF2 = tn4Var2.f(bi0VarD, (Long) bi0VarD.d(k20.Q));
                    if (bi0VarF2 != null) {
                        map.put(j75Var, nn4Var.i().d(bi0VarF2).a());
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final void l(Map map, Map map2, Map map3, Map map4, List list) {
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        list.getClass();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            long value = ((ps4) list.get(i)).i().getValue();
            if (map3.containsKey(Integer.valueOf(i))) {
                ff ffVar = (ff) map3.get(Integer.valueOf(i));
                ffVar.getClass();
                bi0 bi0VarE = ffVar.e();
                tn4 tn4Var = a;
                bi0VarE.getClass();
                bi0 bi0VarF = tn4Var.f(bi0VarE, Long.valueOf(value));
                if (bi0VarF != null) {
                    map2.put(ffVar, ffVar.k(bi0VarF));
                }
            } else {
                if (!map4.containsKey(Integer.valueOf(i))) {
                    nj5.a("SurfaceConfig does not map to any use case");
                    return;
                }
                Object obj = map4.get(Integer.valueOf(i));
                obj.getClass();
                j75 j75Var = (j75) obj;
                nn4 nn4Var = (nn4) map.get(j75Var);
                nn4Var.getClass();
                bi0 bi0VarD = nn4Var.d();
                tn4 tn4Var2 = a;
                bi0VarD.getClass();
                bi0 bi0VarF2 = tn4Var2.f(bi0VarD, Long.valueOf(value));
                if (bi0VarF2 != null) {
                    nn4 nn4VarA = nn4Var.i().d(bi0VarF2).a();
                    nn4VarA.getClass();
                    map.put(j75Var, nn4VarA);
                }
            }
        }
    }

    public static final void m(Collection collection, Collection collection2, Map map) {
        collection.getClass();
        collection2.getClass();
        map.getClass();
        ArrayList arrayList = new ArrayList(collection2);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            mf4 mf4Var = (mf4) it.next();
            bi0 bi0VarG = mf4Var.g();
            bi0$a bi0_a = b;
            if (bi0VarG.e(bi0_a) && mf4Var.o().size() != 1) {
                ao4 ao4Var = ao4.a;
                wn2.c("StreamUseCaseUtil", String.format("SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping().", Arrays.copyOf(new Object[]{Integer.valueOf(mf4Var.o().size())}, 1)));
                return;
            }
            if (mf4Var.g().e(bi0_a)) {
                Iterator it2 = collection.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    mf4 mf4Var2 = (mf4) it2.next();
                    if (((j75) arrayList.get(i)).S() == k75$b.METERING_REPEATING) {
                        List listO = mf4Var2.o();
                        listO.getClass();
                        hw3.j(!listO.isEmpty(), "MeteringRepeating should contain a surface");
                        map.put(mf4Var2.o().get(0), 1L);
                    } else {
                        bi0 bi0VarG2 = mf4Var2.g();
                        bi0$a bi0_a2 = b;
                        if (bi0VarG2.e(bi0_a2)) {
                            List listO2 = mf4Var2.o();
                            listO2.getClass();
                            if (!listO2.isEmpty()) {
                                Object obj = mf4Var2.o().get(0);
                                Object objD = mf4Var2.g().d(bi0_a2);
                                objD.getClass();
                                map.put(obj, objD);
                            }
                        }
                    }
                    i++;
                }
                break;
            }
        }
        wn2.a("StreamUseCaseUtil", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + map);
    }

    public static final boolean n(ns4$d ns4_d) {
        ns4_d.getClass();
        return ns4_d.a() == 0 && ns4_d.b() == 8 && !ns4_d.f();
    }

    public final boolean b(Set set, Set set2) {
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            if (!set.contains(Long.valueOf(((Number) it.next()).longValue()))) {
                return false;
            }
        }
        return true;
    }

    public final bi0 f(bi0 bi0Var, Long l) {
        bi0$a bi0_a = b;
        if (bi0Var.e(bi0_a) && nc2.a(bi0Var.d(bi0_a), l)) {
            return null;
        }
        g33 g33VarI0 = g33.i0(bi0Var);
        g33VarI0.getClass();
        g33VarI0.I(bi0_a, l);
        return new k20(g33VarI0);
    }

    public final boolean g(k75$b k75_b, long j, List list) {
        if (Build$VERSION.SDK_INT < 33) {
            return false;
        }
        if (k75_b != k75$b.STREAM_SHARING) {
            Map map = c;
            if (map.containsKey(Long.valueOf(j))) {
                Object obj = map.get(Long.valueOf(j));
                obj.getClass();
                if (((Set) obj).contains(k75_b)) {
                    return true;
                }
            }
            return false;
        }
        Map map2 = d;
        if (!map2.containsKey(Long.valueOf(j))) {
            return false;
        }
        Object obj2 = map2.get(Long.valueOf(j));
        obj2.getClass();
        Set set = (Set) obj2;
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains((k75$b) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0028  */
    public final boolean i(List list, List list2, Set set) {
        boolean z;
        boolean z2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ff ffVar = (ff) it.next();
            bi0 bi0VarE = ffVar.e();
            bi0VarE.getClass();
            bi0$a bi0_a = k20.Q;
            if (bi0VarE.e(bi0_a)) {
                bi0 bi0VarE2 = ffVar.e();
                bi0VarE2.getClass();
                Object objD = bi0VarE2.d(bi0_a);
                objD.getClass();
                if (((Number) objD).longValue() == 0) {
                    z2 = true;
                    z = false;
                } else {
                    z = true;
                    z2 = false;
                }
            } else {
                z2 = true;
                z = false;
            }
        } else {
            z = false;
            z2 = false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            j75 j75Var = (j75) it2.next();
            bi0$a bi0_a2 = k20.Q;
            if (j75Var.e(bi0_a2)) {
                Object objD2 = j75Var.d(bi0_a2);
                objD2.getClass();
                long jLongValue = ((Number) objD2).longValue();
                if (jLongValue != 0) {
                    if (z2) {
                        o();
                    }
                    linkedHashSet.add(Long.valueOf(jLongValue));
                    z = true;
                } else if (z) {
                    o();
                }
            } else if (z) {
                o();
            }
            z2 = true;
        }
        return !z2 && b(set, linkedHashSet);
    }

    public final boolean j(bi0 bi0Var, k75$b k75_b) {
        Object objB = bi0Var.b(j75.H, Boolean.FALSE);
        objB.getClass();
        if (((Boolean) objB).booleanValue()) {
            return false;
        }
        bi0$a bi0_a = k62.P;
        if (!bi0Var.e(bi0_a)) {
            return false;
        }
        Object objD = bi0Var.d(bi0_a);
        objD.getClass();
        return ax4.b(k75_b, ((Number) objD).intValue()) == 5;
    }

    public final void o() {
        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
    }
}
