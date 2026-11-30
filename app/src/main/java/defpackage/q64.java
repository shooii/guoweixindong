package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q64 {
    public static final double h = Math.sqrt(2.3703703703703702d);
    public final Size a;
    public final Rational b;
    public final Rational c;
    public final Set d;
    public final hs4 e;
    public final w40 f;
    public final Map g;

    public q64(Size size, w40 w40Var, Set set, hs4 hs4Var) {
        this.g = new HashMap();
        this.a = size;
        Rational rationalU = u(size);
        this.b = rationalU;
        this.c = n(rationalU);
        this.f = w40Var;
        this.d = set;
        this.e = hs4Var;
    }

    public static boolean A(Collection collection, Size size) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!y((Size) it.next(), size)) {
                return true;
            }
        }
        return false;
    }

    public static List E(List list) {
        return list.isEmpty() ? list : new ArrayList(new LinkedHashSet(list));
    }

    public static Rect F(Rect rect) {
        return new Rect(rect.top, rect.left, rect.bottom, rect.right);
    }

    public static void L(List list) {
        Collections.sort(list, new ig0(true));
    }

    public static Rational M(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    public static Rational N(Size size) {
        Rational rational = ke.a;
        if (ke.a(size, rational)) {
            return rational;
        }
        Rational rational2 = ke.c;
        return ke.a(size, rational2) ? rational2 : M(size);
    }

    public static /* synthetic */ float a(Rational rational, Rational rational2) {
        return c(rational, rational2);
    }

    public static float c(Rational rational, Rational rational2) {
        float fFloatValue = rational.floatValue();
        float fFloatValue2 = rational2.floatValue();
        return fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
    }

    public static List e(List list) {
        Rational rationalM;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Iterator it2 = map.keySet().iterator();
            do {
                if (!it2.hasNext()) {
                    rationalM = null;
                    break;
                }
                rationalM = (Rational) it2.next();
            } while (!ke.a(size, rationalM));
            if (rationalM != null) {
                Size size2 = (Size) map.get(rationalM);
                Objects.requireNonNull(size2);
                if (size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth() || (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight())) {
                }
            } else {
                rationalM = M(size);
            }
            arrayList.add(size);
            map.put(rationalM, size);
        }
        return arrayList;
    }

    public static List f(Collection collection, List list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (A(collection, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public static List g(Rational rational, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (ke.a(size, rational)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public static Rational h(Size size) {
        return ((double) size.getWidth()) / ((double) size.getHeight()) > h ? ke.c : ke.a;
    }

    public static Rect k(Rational rational, Size size) {
        RectF rectF;
        RectF rectF2;
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rationalM = M(size);
        if (rational.floatValue() == rationalM.floatValue()) {
            rectF2 = new RectF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, width, height);
        } else {
            if (rational.floatValue() > rationalM.floatValue()) {
                float f = width;
                float fFloatValue = f / rational.floatValue();
                float f2 = (height - fFloatValue) / 2.0f;
                rectF = new RectF(BitmapDescriptorFactory.HUE_RED, f2, f, fFloatValue + f2);
            } else {
                float f3 = height;
                float fFloatValue2 = rational.floatValue() * f3;
                float f4 = (width - fFloatValue2) / 2.0f;
                rectF = new RectF(f4, BitmapDescriptorFactory.HUE_RED, fFloatValue2 + f4, f3);
            }
            rectF2 = rectF;
        }
        Rect rect = new Rect();
        rectF2.round(rect);
        return rect;
    }

    public static Rect m(Size size, Size size2) {
        return k(M(size2), size);
    }

    public static Rational n(Rational rational) {
        Rational rational2 = ke.a;
        if (rational.equals(rational2)) {
            return ke.c;
        }
        if (rational.equals(ke.c)) {
            return rational2;
        }
        b.a("Invalid sensor aspect-ratio: ", rational);
        return null;
    }

    public static List p(Collection collection, List list) {
        if (collection.isEmpty() || list.isEmpty()) {
            return new ArrayList();
        }
        List<Size> listE = E(list);
        ArrayList arrayList = new ArrayList();
        for (Size size : listE) {
            if (z(collection, size)) {
                arrayList.add(size);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }

    public static Rational u(Size size) {
        Rational rationalH = h(size);
        wn2.a("ResolutionsMerger", "The closer aspect ratio to the sensor size (" + size + ") is " + rationalH + ".");
        return rationalH;
    }

    public static List w(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (((Integer) pair.first).equals(34)) {
                return Arrays.asList((Size[]) pair.second);
            }
        }
        return new ArrayList();
    }

    public static boolean y(Size size, Size size2) {
        return size.getHeight() > size2.getHeight() || size.getWidth() > size2.getWidth();
    }

    public static boolean z(Collection collection, Size size) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (y((Size) it.next(), size)) {
                return false;
            }
        }
        return true;
    }

    public final boolean B(Rational rational, Size size) {
        if (this.b.equals(rational) || ke.a(size, rational)) {
            return false;
        }
        return b(this.b.floatValue(), rational.floatValue(), N(size).floatValue());
    }

    public final boolean C(Size size, Size size2) {
        return B(N(size), size2);
    }

    public final boolean D() {
        Iterator it = l().iterator();
        while (it.hasNext()) {
            if (!ke.a((Size) it.next(), this.c)) {
                return true;
            }
        }
        return false;
    }

    public final List G(List list, boolean z) {
        Map mapX = x(list);
        ArrayList arrayList = new ArrayList(mapX.keySet());
        K(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Rational rational = (Rational) obj;
            if (!rational.equals(ke.c) && !rational.equals(ke.a)) {
                List list2 = (List) mapX.get(rational);
                Objects.requireNonNull(list2);
                arrayList2.addAll(I(rational, list2, z));
            }
        }
        return arrayList2;
    }

    public final List H(List list) {
        ArrayList arrayList = new ArrayList();
        if (D()) {
            arrayList.addAll(I(this.b, list, false));
        }
        arrayList.addAll(I(this.c, list, false));
        arrayList.addAll(G(list, false));
        if (arrayList.isEmpty()) {
            wn2.l("ResolutionsMerger", "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV.");
            arrayList.addAll(G(list, true));
        }
        wn2.a("ResolutionsMerger", "Parent resolutions: " + arrayList);
        return arrayList;
    }

    public final List I(Rational rational, List list, boolean z) {
        List<Size> listG = g(rational, list);
        L(listG);
        HashSet hashSet = new HashSet(listG);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            List listV = v((j75) it.next());
            if (!z) {
                listV = d(rational, listV);
            }
            if (listV.isEmpty()) {
                return new ArrayList();
            }
            listG = f(listV, listG);
            hashSet.retainAll(p(listV, listG));
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : listG) {
            if (!hashSet.contains(size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public final boolean J() {
        boolean z;
        n64 n64VarT;
        Iterator it = this.d.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            j75 j75Var = (j75) it.next();
            if (!j75Var.a0(false) && (j75Var instanceof y62) && (n64VarT = ((y62) j75Var).T(null)) != null) {
                z = true;
                if (n64VarT.a() == 1) {
                    break;
                }
            }
        }
        return z;
    }

    public final void K(List list) {
        Collections.sort(list, new q64$a(M(this.a), true));
    }

    public final boolean b(float f, float f2, float f3) {
        if (f != f2 && f2 != f3) {
            if (f > f2) {
                return f2 < f3;
            }
            if (f2 > f3) {
                return true;
            }
        }
        return false;
    }

    public final List d(Rational rational, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (!B(rational, size)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }

    public final List i() {
        return this.f.k(34);
    }

    public final List j() {
        return this.f.p(34);
    }

    public final Set l() {
        HashSet hashSet = new HashSet();
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            hashSet.addAll(v((j75) it.next()));
        }
        return hashSet;
    }

    public List o(d33 d33Var) {
        List listJ = j();
        if (J()) {
            ArrayList arrayList = new ArrayList(listJ);
            arrayList.addAll(i());
            listJ = arrayList;
        }
        List list = (List) d33Var.b(y62.t, null);
        if (list != null) {
            listJ = w(list);
        }
        return H(listJ);
    }

    public qw3 q(j75 j75Var, Rect rect, int i, boolean z) {
        boolean z2;
        if (t25.i(i)) {
            rect = F(rect);
            z2 = true;
        } else {
            z2 = false;
        }
        qw3 qw3VarT = t(rect, j75Var, z);
        return z2 ? new qw3(F(qw3VarT.b()), t25.n(qw3VarT.a()), qw3VarT.c()) : qw3VarT;
    }

    public Size r(Size size, j75 j75Var) {
        List<Size> listV = v(j75Var);
        for (Size size2 : listV) {
            if (!C(size, size2) && !y(size2, size)) {
                return size2;
            }
        }
        for (Size size3 : listV) {
            if (!y(size3, size)) {
                return size3;
            }
        }
        return size;
    }

    public Pair s(Size size, j75 j75Var) {
        for (Size size2 : v(j75Var)) {
            Size sizeM = t25.m(m(size2, size));
            if (!y(sizeM, size)) {
                return Pair.create(size2, sizeM);
            }
        }
        return Pair.create(size, size);
    }

    public final qw3 t(Rect rect, j75 j75Var, boolean z) {
        Size sizeR;
        Size size;
        if (z) {
            Pair pairS = s(t25.m(rect), j75Var);
            sizeR = (Size) pairS.first;
            size = (Size) pairS.second;
        } else {
            Size sizeM = t25.m(rect);
            sizeR = r(sizeM, j75Var);
            rect = m(sizeM, sizeR);
            size = sizeR;
        }
        return new qw3(rect, size, sizeR);
    }

    public final List v(j75 j75Var) {
        if (!this.d.contains(j75Var)) {
            b.a("Invalid child config: ", j75Var);
            return null;
        }
        if (this.g.containsKey(j75Var)) {
            List list = (List) this.g.get(j75Var);
            Objects.requireNonNull(list);
            return list;
        }
        List listE = e(this.e.m(j75Var));
        this.g.put(j75Var, listE);
        return listE;
    }

    public final Map x(List list) {
        List arrayList;
        HashMap map = new HashMap();
        Rational rational = ke.a;
        map.put(rational, new ArrayList());
        Rational rational2 = ke.c;
        map.put(rational2, new ArrayList());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(rational);
        arrayList2.add(rational2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            if (size.getHeight() > 0) {
                int size2 = arrayList2.size();
                int i = 0;
                while (true) {
                    if (i >= size2) {
                        arrayList = null;
                        break;
                    }
                    Object obj = arrayList2.get(i);
                    i++;
                    Rational rational3 = (Rational) obj;
                    if (ke.a(size, rational3)) {
                        arrayList = (List) map.get(rational3);
                        break;
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    Rational rationalM = M(size);
                    arrayList2.add(rationalM);
                    map.put(rationalM, arrayList);
                }
                arrayList.add(size);
            }
        }
        return map;
    }

    public q64(Size size, w40 w40Var, Set set) {
        this(size, w40Var, set, new hs4(w40Var, size));
    }

    public q64(b50 b50Var, Set set) {
        this(t25.m(b50Var.l().h()), b50Var.l(), set);
    }
}
