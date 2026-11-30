package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class y02 {
    public static final y02$a e = new y02$a(null);
    public static final Range f = new Range(120, 120);
    public final r30 a;
    public final lj2 b;
    public final lj2 c;
    public final lj2 d;

    public y02(r30 r30Var) {
        r30Var.getClass();
        this.a = r30Var;
        this.b = rj2.a(new v02(this));
        this.c = rj2.a(new w02(this));
        this.d = rj2.a(new x02(this));
    }

    public static boolean a(y02 y02Var) {
        int[] iArr = (int[]) y02Var.a.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i : iArr) {
                if (i == 9) {
                    return true;
                }
            }
        }
        return false;
    }

    public static List b(y02 y02Var) {
        List listS;
        Size[] sizeArrC = y02Var.a.e().c();
        return (sizeArrC == null || (listS = be.s(sizeArrC)) == null) ? hf0.k() : listS;
    }

    public static Size c(y02 y02Var) {
        List listK = y02Var.k();
        if (listK.isEmpty()) {
            listK = null;
        }
        if (listK != null) {
            Iterator it = listK.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    int iB = bj4.b((Size) next);
                    do {
                        Object next2 = it.next();
                        int iB2 = bj4.b((Size) next2);
                        if (iB < iB2) {
                            next = next2;
                            iB = iB2;
                        }
                    } while (it.hasNext());
                }
                return (Size) next;
            }
            gv.a();
        }
        return null;
    }

    public static final boolean l(Collection collection, Collection collection2) {
        return e.a(collection, collection2);
    }

    public final Map d(Map map) {
        map.getClass();
        List listE = e(pf0.j0(map.values()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            if (k().contains((Size) obj)) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(kr2.d(map.size()));
        for (Map$Entry map$Entry : map.entrySet()) {
            Object key = map$Entry.getKey();
            List list = (List) map$Entry.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (arrayList.contains((Size) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            linkedHashMap.put(key, arrayList2);
        }
        return linkedHashMap;
    }

    public final List e(List list) {
        if (list.isEmpty()) {
            return hf0.k();
        }
        List listL0 = pf0.l0((Collection) pf0.T(list));
        Iterator it = pf0.Q(list, 1).iterator();
        while (it.hasNext()) {
            listL0.retainAll((List) it.next());
        }
        return listL0;
    }

    public final Range[] f(List list) {
        list.getClass();
        int size = list.size();
        if (1 > size || size >= 3 || pf0.P(list).size() != 1) {
            return null;
        }
        List listG = g((Size) list.get(0));
        if (listG.isEmpty()) {
            listG = null;
        }
        if (listG == null) {
            return null;
        }
        if (list.size() == 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                Range range = (Range) obj;
                if (nc2.a(range.getLower(), range.getUpper())) {
                    arrayList.add(obj);
                }
            }
            listG = arrayList;
        }
        return (Range[]) listG.toArray(new Range[0]);
    }

    public final List g(Size size) {
        Object obj;
        List listS;
        List listJ0;
        try {
            v74$a v74_a = v74.Companion;
            obj = v74.constructor-impl(this.a.e().b(size));
        } catch (Throwable th) {
            v74$a v74_a2 = v74.Companion;
            obj = v74.constructor-impl(x74.a(th));
        }
        if (v74.isFailure-impl(obj)) {
            obj = null;
        }
        Range[] rangeArr = (Range[]) obj;
        return (rangeArr == null || (listS = be.s(rangeArr)) == null || (listJ0 = pf0.j0(listS)) == null) ? hf0.k() : listJ0;
    }

    public final int h(Size size) {
        size.getClass();
        List listG = g(size);
        if (listG.isEmpty()) {
            listG = null;
        }
        if (listG == null) {
            wn2.l("HighSpeedResolver", "No supported high speed  fps for " + size);
            return 0;
        }
        Iterator it = listG.iterator();
        if (!it.hasNext()) {
            gv.a();
            return 0;
        }
        Integer num = (Integer) ((Range) it.next()).getUpper();
        while (it.hasNext()) {
            Integer num2 = (Integer) ((Range) it.next()).getUpper();
            if (num.compareTo(num2) < 0) {
                num = num2;
            }
        }
        num.getClass();
        return num.intValue();
    }

    public final Size i() {
        return (Size) this.c.getValue();
    }

    public final List j(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return hf0.k();
        }
        List<Size> listE = e(list);
        ArrayList arrayList = new ArrayList(if0.u(listE, 10));
        for (Size size : listE) {
            int size2 = list.size();
            ArrayList arrayList2 = new ArrayList(size2);
            for (int i = 0; i < size2; i++) {
                arrayList2.add(size);
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public final List k() {
        return (List) this.d.getValue();
    }

    public final boolean m() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }
}
