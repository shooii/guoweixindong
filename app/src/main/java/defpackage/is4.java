package defpackage;

import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class is4 {
    public final int a;
    public final int b;
    public final Rational c;
    public final boolean d;

    public is4(w40 w40Var, Rational rational) {
        this.a = w40Var.f();
        this.b = w40Var.i();
        this.c = rational;
        boolean z = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z = false;
        }
        this.d = z;
    }

    public static Size a(Size size, int i, int i2, int i3) {
        return (size == null || !e(i, i2, i3)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    public static Rational b(Size size, List list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : hs4.k(list)) {
            if (ke.a(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    public static boolean e(int i, int i2, int i3) {
        int iA = l50.a(l50.b(i), i3, 1 == i2);
        return iA == 90 || iA == 270;
    }

    public final Rational c(y62 y62Var, List list) {
        if (y62Var.x()) {
            return hs4.n(y62Var.z(), this.d);
        }
        Size sizeD = d(y62Var);
        if (sizeD != null) {
            return b(sizeD, list);
        }
        return null;
    }

    public final Size d(y62 y62Var) {
        return a(y62Var.P(null), y62Var.E(0), this.b, this.a);
    }

    public List f(List list, j75 j75Var) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new ig0(true));
        ArrayList arrayList2 = new ArrayList();
        y62 y62Var = (y62) j75Var;
        Size sizeI = y62Var.i(null);
        int i = 0;
        Size size = (Size) arrayList.get(0);
        Size size2 = (sizeI == null || bj4.b(size) < bj4.b(sizeI)) ? size : sizeI;
        Size sizeD = d(y62Var);
        Size size3 = bj4.c;
        int iB = bj4.b(size3);
        if (bj4.b(size2) < iB) {
            size3 = bj4.a;
        } else if (sizeD != null && bj4.b(sizeD) < iB) {
            size3 = sizeD;
        }
        int size4 = arrayList.size();
        int i2 = 0;
        while (i2 < size4) {
            Object obj = arrayList.get(i2);
            i2++;
            Size size5 = (Size) obj;
            if (bj4.b(size5) <= bj4.b(size2) && bj4.b(size5) >= bj4.b(size3) && !arrayList2.contains(size5)) {
                arrayList2.add(size5);
            }
        }
        if (arrayList2.isEmpty()) {
            a55.a("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = ", size3, "\nmaxSize = ", size2, "\ninitial size list: ", arrayList);
            return null;
        }
        Rational rationalC = c(y62Var, arrayList2);
        if (sizeD == null) {
            sizeD = y62Var.L(null);
        }
        ArrayList arrayList3 = new ArrayList();
        new HashMap();
        if (rationalC == null) {
            arrayList3.addAll(arrayList2);
            if (sizeD != null) {
                hs4.q(arrayList3, sizeD, true);
                return arrayList3;
            }
        } else {
            Map mapO = hs4.o(arrayList2);
            if (sizeD != null) {
                Iterator it = mapO.keySet().iterator();
                while (it.hasNext()) {
                    hs4.q((List) mapO.get((Rational) it.next()), sizeD, true);
                }
            }
            ArrayList arrayList4 = new ArrayList(mapO.keySet());
            Collections.sort(arrayList4, new ke$a(rationalC, this.c));
            int size6 = arrayList4.size();
            while (i < size6) {
                Object obj2 = arrayList4.get(i);
                i++;
                for (Size size7 : (List) mapO.get((Rational) obj2)) {
                    if (!arrayList3.contains(size7)) {
                        arrayList3.add(size7);
                    }
                }
            }
        }
        return arrayList3;
    }
}
