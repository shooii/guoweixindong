package defpackage;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hs4 {
    public final w40 a;
    public final int b;
    public final int c;
    public final Rational d;
    public final is4 e;

    public hs4(w40 w40Var, Size size) {
        this.a = w40Var;
        this.b = w40Var.f();
        this.c = w40Var.i();
        Rational rationalH = size != null ? h(size) : i(w40Var);
        this.d = rationalH;
        this.e = new is4(w40Var, rationalH);
    }

    public static LinkedHashMap a(List list, je jeVar, Rational rational) {
        return b(o(list), jeVar, rational);
    }

    public static LinkedHashMap b(Map map, je jeVar, Rational rational) {
        int i = 0;
        boolean z = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z = false;
        }
        Rational rationalN = n(jeVar.b(), z);
        if (jeVar.a() == 0) {
            Rational rationalN2 = n(jeVar.b(), z);
            ArrayList arrayList = new ArrayList(map.keySet());
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Rational rational2 = (Rational) obj;
                if (!rational2.equals(rationalN2)) {
                    map.remove(rational2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(map.keySet());
        Collections.sort(arrayList2, new ke$a(rationalN, rational));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            Rational rational3 = (Rational) obj2;
            linkedHashMap.put(rational3, (List) map.get(rational3));
        }
        return linkedHashMap;
    }

    public static void d(LinkedHashMap linkedHashMap, Size size) {
        int iB = bj4.b(size);
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            List<Size> list = (List) linkedHashMap.get((Rational) it.next());
            ArrayList arrayList = new ArrayList();
            for (Size size2 : list) {
                if (bj4.b(size2) <= iB) {
                    arrayList.add(size2);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
    }

    public static List e(List list, m64 m64Var, int i, int i2, int i3) {
        if (m64Var == null) {
            return list;
        }
        List listA = m64Var.a(new ArrayList(list), l50.a(l50.b(i), i2, i3 == 1));
        if (list.containsAll(listA)) {
            return listA;
        }
        xm5.a("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
        return null;
    }

    public static void f(LinkedHashMap linkedHashMap, p64 p64Var) {
        if (p64Var == null) {
            return;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            g((List) linkedHashMap.get((Rational) it.next()), p64Var);
        }
    }

    public static void g(List list, p64 p64Var) {
        if (list.isEmpty()) {
            return;
        }
        int iB = p64Var.b();
        if (p64Var != p64.c) {
            Size sizeA = p64Var.a();
            if (iB == 0) {
                s(list, sizeA);
                return;
            }
            if (iB == 1) {
                q(list, sizeA, true);
                return;
            }
            if (iB == 2) {
                q(list, sizeA, false);
            } else if (iB == 3) {
                r(list, sizeA, true);
            } else {
                if (iB != 4) {
                    return;
                }
                r(list, sizeA, false);
            }
        }
    }

    public static List k(List list) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ke.a);
        arrayList.add(ke.c);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                int size2 = arrayList.size();
                int i = 0;
                do {
                    if (i >= size2) {
                        arrayList.add(rational);
                        break;
                    }
                    obj = arrayList.get(i);
                    i++;
                } while (!ke.a(size, (Rational) obj));
            }
        }
        return arrayList;
    }

    public static Rational n(int i, boolean z) {
        if (i == -1) {
            return null;
        }
        if (i == 0) {
            return z ? ke.a : ke.b;
        }
        if (i == 1) {
            return z ? ke.c : ke.d;
        }
        wn2.c("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i);
        return null;
    }

    public static Map o(List list) {
        HashMap map = new HashMap();
        Iterator it = k(list).iterator();
        while (it.hasNext()) {
            map.put((Rational) it.next(), new ArrayList());
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            for (Rational rational : map.keySet()) {
                if (ke.a(size, rational)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    public static List p(n64 n64Var, List list, Size size, int i, Rational rational, int i2, int i3) {
        LinkedHashMap linkedHashMapA = a(list, n64Var.b(), rational);
        if (size != null) {
            d(linkedHashMapA, size);
        }
        f(linkedHashMapA, n64Var.d());
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMapA.values().iterator();
        while (it.hasNext()) {
            for (Size size2 : (List) it.next()) {
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
        }
        n64Var.c();
        return e(arrayList, null, i, i2, i3);
    }

    public static void q(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static void r(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Size size2 = (Size) list.get(i);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static void s(List list, Size size) {
        boolean zContains = list.contains(size);
        list.clear();
        if (zContains) {
            list.add(size);
        }
    }

    public final List c(List list, n64 n64Var, int i) {
        if (n64Var.a() != 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(this.a.k(i));
        Collections.sort(arrayList, new ig0(true));
        return arrayList;
    }

    public final Rational h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    public final Rational i(w40 w40Var) {
        List listP = w40Var.p(256);
        if (listP.isEmpty()) {
            return null;
        }
        Size size = (Size) Collections.max(listP, new ig0());
        return new Rational(size.getWidth(), size.getHeight());
    }

    public final List j(List list, int i) {
        List listL = l(list, i);
        if (listL == null) {
            listL = this.a.p(i);
        }
        ArrayList arrayList = new ArrayList(listL);
        Collections.sort(arrayList, new ig0(true));
        if (arrayList.isEmpty()) {
            wn2.l("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + i + ".");
        }
        return arrayList;
    }

    public final List l(List list, int i) {
        Size[] sizeArr;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (((Integer) pair.first).intValue() == i) {
                    sizeArr = (Size[]) pair.second;
                }
            }
            sizeArr = null;
        } else {
            sizeArr = null;
        }
        if (sizeArr == null) {
            return null;
        }
        return Arrays.asList(sizeArr);
    }

    public List m(j75 j75Var) {
        y62 y62Var = (y62) j75Var;
        List listJ = y62Var.J(null);
        if (listJ != null) {
            return listJ;
        }
        n64 n64VarT = y62Var.T(null);
        List listJ2 = j(y62Var.k(null), j75Var.o());
        if (n64VarT == null) {
            return this.e.f(listJ2, j75Var);
        }
        Size sizeI = ((y62) j75Var).i(null);
        int iE = y62Var.E(0);
        if (!j75Var.a0(false)) {
            listJ2 = c(listJ2, n64VarT, j75Var.o());
        }
        List list = listJ2;
        wn2.a("SupportedOutputSizesCollector", "useCaseConfig = " + j75Var + ", candidateSizes = " + list);
        return p(y62Var.l(), list, sizeI, iE, this.d, this.b, this.c);
    }
}
