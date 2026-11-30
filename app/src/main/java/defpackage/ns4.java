package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build$VERSION;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ns4 {
    public final o51 B;
    public final y02 C;
    public final vh1 D;
    public final String k;
    public final ny l;
    public final r30 m;
    public final md1 n;
    public final int o;
    public boolean p;
    public boolean q;
    public final boolean r;
    public final boolean s;
    public boolean t;
    public boolean u;
    public final boolean v;
    public xt4 w;
    public final o21 y;
    public final List a = new ArrayList();
    public final List b = new ArrayList();
    public final List c = new ArrayList();
    public final List d = new ArrayList();
    public final List e = new ArrayList();
    public final List f = new ArrayList();
    public final Map g = new HashMap();
    public final List h = new ArrayList();
    public final List i = new ArrayList();
    public final List j = new ArrayList();
    public List x = new ArrayList();
    public final fw4 z = new fw4();
    public final l64 A = new l64();

    public ns4(Context context, String str, d50 d50Var, ny nyVar, vh1 vh1Var) throws l60 {
        this.p = false;
        this.q = false;
        this.t = false;
        this.u = false;
        String str2 = (String) hw3.g(str);
        this.k = str2;
        this.l = (ny) hw3.g(nyVar);
        this.n = new md1();
        this.y = o21.c(context);
        try {
            r30 r30VarC = d50Var.c(str2);
            this.m = r30VarC;
            Integer num = (Integer) r30VarC.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.o = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) r30VarC.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i : iArr) {
                    if (i == 3) {
                        this.p = true;
                    } else if (i == 6) {
                        this.q = true;
                    } else if (Build$VERSION.SDK_INT >= 31 && i == 16) {
                        this.t = true;
                    } else if (i == 1) {
                        this.u = true;
                    }
                }
            }
            o51 o51Var = new o51(this.m);
            this.B = o51Var;
            this.C = new y02(this.m);
            q();
            if (this.t) {
                t();
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.r = zHasSystemFeature;
            if (zHasSystemFeature) {
                l();
            }
            if (o51Var.d()) {
                k();
            }
            boolean zH = tn4.h(this.m);
            this.s = zH;
            if (zH) {
                p();
            }
            boolean zA = ja5.a(this.m);
            this.v = zA;
            if (zA) {
                o();
            }
            r();
            d();
            this.D = vh1Var;
        } catch (s20 e) {
            throw m60.a(e);
        }
    }

    public static Size[] D(StreamConfigurationMap streamConfigurationMap, int i, Rational rational) {
        Size[] outputSizes;
        try {
            outputSizes = i == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        if (rational == null) {
            return outputSizes;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : outputSizes) {
            if (ke.a(size, rational)) {
                arrayList.add(size);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    public static int E(Range range, Range range2) {
        hw3.j((range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int F(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public static int J(Map map) {
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            if (((l51) it.next()).a() == 10) {
                return 10;
            }
        }
        return 8;
    }

    public static List R(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iY = ((j75) it.next()).y(0);
            if (!arrayList2.contains(Integer.valueOf(iY))) {
                arrayList2.add(Integer.valueOf(iY));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int iIntValue = ((Integer) obj).intValue();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                j75 j75Var = (j75) it2.next();
                if (iIntValue == j75Var.y(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(j75Var)));
                }
            }
        }
        return arrayList;
    }

    public static boolean S(int i, Range range, int i2) {
        return nn4.a.equals(range) || i2 >= i || i2 >= ((Integer) range.getUpper()).intValue();
    }

    public static boolean U(List list, Map map) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((ff) it.next()).d() == 4101) {
                return true;
            }
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (((j75) it2.next()).o() == 4101) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ Boolean a(ns4 ns4Var, List list) {
        return Boolean.valueOf(tn4.c(ns4Var.m, list));
    }

    public static /* synthetic */ Boolean b(ns4 ns4Var, ns4$d ns4_d, List list, Map map, List list2, List list3) {
        return Boolean.valueOf(ns4Var.e(ns4_d, list, map, list2, list3));
    }

    public static Range f(Range range, Range range2, Range range3) {
        double dF = F(range2.intersect(range));
        double dF2 = F(range3.intersect(range));
        double dF3 = dF2 / ((double) F(range3));
        double dF4 = dF / ((double) F(range2));
        return (dF2 <= dF ? dF2 != dF ? dF4 >= 0.5d || dF3 <= dF4 : dF3 <= dF4 && (dF3 != dF4 || ((Integer) range3.getLower()).intValue() <= ((Integer) range2.getLower()).intValue()) : dF3 < 0.5d && dF3 < dF4) ? range2 : range3;
    }

    public final Size A(StreamConfigurationMap streamConfigurationMap, int i, boolean z, Rational rational) {
        Size[] sizeArrA;
        Size[] sizeArrD = D(streamConfigurationMap, i, rational);
        if (sizeArrD == null || sizeArrD.length == 0) {
            return null;
        }
        ig0 ig0Var = new ig0();
        Size size = (Size) Collections.max(Arrays.asList(sizeArrD), ig0Var);
        Size size2 = bj4.a;
        if (z && (sizeArrA = ns4$a.a(streamConfigurationMap, i)) != null && sizeArrA.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(sizeArrA), ig0Var);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), ig0Var);
    }

    public final int B(List list, boolean z) {
        Iterator it = list.iterator();
        int iO = Integer.MAX_VALUE;
        while (it.hasNext()) {
            ff ffVar = (ff) it.next();
            iO = O(iO, ffVar.d(), ffVar.g(), z);
        }
        return iO;
    }

    public List C(ns4$d ns4_d, List list, Map map, Map map2) {
        if (!tn4.n(ns4_d)) {
            return null;
        }
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            List listD = ((os4) it.next()).d(list);
            if (listD != null) {
                boolean zA = tn4.a(map, map2, listD);
                j65 j65Var = new j65(new ls4(this, listD));
                if (zA && ((Boolean) j65Var.getValue()).booleanValue()) {
                    return listD;
                }
            }
        }
        return null;
    }

    public final Size G() {
        try {
            Size sizeH = H(Integer.parseInt(this.k));
            if (sizeH != null) {
                return sizeH;
            }
        } catch (NumberFormatException unused) {
        }
        Size sizeI = I();
        return sizeI != null ? sizeI : bj4.d;
    }

    public final Size H(int i) {
        CamcorderProfile camcorderProfileA;
        int[] iArr = {1, 13, 10, 8, 12, 6, 5, 4};
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = iArr[i2];
            if (this.l.b(i, i3) && (camcorderProfileA = this.l.a(i, i3)) != null) {
                return new Size(camcorderProfileA.videoFrameWidth, camcorderProfileA.videoFrameHeight);
            }
        }
        return null;
    }

    public final Size I() {
        Size[] outputSizes;
        try {
            outputSizes = this.m.e().g().getOutputSizes(MediaRecorder.class);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null) {
            return null;
        }
        Arrays.sort(outputSizes, new ig0(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = bj4.f;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return null;
    }

    public au4 K(int i, List list, Map map, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean zT;
        Range rangeN;
        X();
        boolean zL = y02.l(list, map.keySet());
        Map mapD = zL ? this.C.d(map) : map;
        ArrayList arrayList = new ArrayList(mapD.keySet());
        List listR = R(arrayList);
        Map mapG = this.B.g(list, arrayList, listR);
        wn2.a("SupportedSurfaceCombination", "resolvedDynamicRanges = " + mapG);
        boolean zU = U(list, mapD);
        if (z4) {
            rangeN = nn4.a;
            zT = false;
        } else {
            zT = T(list, arrayList);
            rangeN = N(list, arrayList, listR, zT);
        }
        Range range = rangeN;
        boolean z5 = zT;
        if (!z || this.v || !z3) {
            return Y(w(mapG.values(), range, z, zU, z3), h(i, z2, mapG, z, zU, zL, z3, false, range, z5), list, mapD, arrayList, listR, mapG, z4);
        }
        xm5.a("Preview stabilization is not supported by the camera.");
        return null;
    }

    public final List L(ns4$d ns4_d) {
        if (this.g.containsKey(ns4_d)) {
            return (List) this.g.get(ns4_d);
        }
        List arrayList = new ArrayList();
        if (ns4_d.k()) {
            if (this.f.isEmpty()) {
                m();
            }
            arrayList.addAll(this.f);
        } else if (ns4_d.i()) {
            if (this.i.isEmpty()) {
                s();
            }
            if (ns4_d.a() == 0) {
                arrayList.addAll(this.i);
            }
        } else if (ns4_d.f()) {
            if (this.e.isEmpty()) {
                n();
            }
            arrayList.addAll(this.e);
        } else if (ns4_d.b() == 8) {
            int iA = ns4_d.a();
            if (iA == 1) {
                arrayList = this.c;
            } else if (iA != 2) {
                arrayList.addAll(ns4_d.g() ? this.d : this.a);
            } else {
                arrayList.addAll(this.b);
                arrayList.addAll(this.a);
            }
        } else if (ns4_d.b() == 10 && ns4_d.a() == 0) {
            arrayList.addAll(this.h);
        }
        this.g.put(ns4_d, arrayList);
        return arrayList;
    }

    public final Pair M(ns4$d ns4_d, List list, List list2, List list3, List list4, int i, Map map, Map map2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ff ffVar = (ff) it.next();
            arrayList.add(ffVar.h());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), ffVar);
            }
        }
        for (int i2 = 0; i2 < list2.size(); i2++) {
            Size size = (Size) list2.get(i2);
            j75 j75Var = (j75) list3.get(((Integer) list4.get(i2)).intValue());
            int iO = j75Var.o();
            arrayList.add(ps4.l(iO, size, P(iO), ns4_d.a(), ns4_d.k() ? ps4$c.FEATURE_COMBINATION_TABLE : ps4$c.CAPTURE_SESSION_TABLES, j75Var.R()));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), j75Var);
            }
            i = O(i, j75Var.o(), size, ns4_d.f());
        }
        return new Pair(arrayList, Integer.valueOf(i));
    }

    public final Range N(List list, List list2, List list3, boolean z) {
        Range rangeQ = nn4.a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rangeQ = Q(((ff) it.next()).i(), rangeQ, z);
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            Range rangeW = ((j75) list2.get(((Integer) it2.next()).intValue())).w(nn4.a);
            Objects.requireNonNull(rangeW);
            rangeQ = Q(rangeW, rangeQ, z);
        }
        return rangeQ;
    }

    public final int O(int i, int i2, Size size, boolean z) {
        return Math.min(i, y(i2, size, z));
    }

    public xt4 P(int i) {
        if (!this.x.contains(Integer.valueOf(i))) {
            c0(this.w.n(), bj4.e, i);
            c0(this.w.l(), bj4.g, i);
            b0(this.w.h(), i, null);
            b0(this.w.f(), i, ke.a);
            b0(this.w.d(), i, ke.c);
            d0(this.w.p(), i);
            this.x.add(Integer.valueOf(i));
        }
        return this.w;
    }

    public final Range Q(Range range, Range range2, boolean z) {
        Range range3 = nn4.a;
        if (range3.equals(range2) && range3.equals(range)) {
            return range3;
        }
        if (range3.equals(range2)) {
            return range;
        }
        if (range3.equals(range)) {
            return range2;
        }
        if (z) {
            hw3.j(range == range2, "All targetFrameRate should be the same if strict fps is required");
            return range;
        }
        try {
            return range2.intersect(range);
        } catch (IllegalArgumentException unused) {
            return range2;
        }
    }

    public final boolean T(List list, List list2) {
        Iterator it = list.iterator();
        Boolean boolValueOf = null;
        while (it.hasNext()) {
            boolValueOf = Boolean.valueOf(v(((ff) it.next()).j(), boolValueOf));
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            boolValueOf = Boolean.valueOf(v(((j75) it2.next()).C(), boolValueOf));
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final boolean V(ns4$d ns4_d, List list, Map map) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ff) it.next()).h());
        }
        ig0 ig0Var = new ig0();
        for (j75 j75Var : map.keySet()) {
            List list2 = (List) map.get(j75Var);
            hw3.b((list2 == null || list2.isEmpty()) ? false : true, "No available output size is found for " + j75Var + ".");
            Size size = (Size) Collections.min(list2, ig0Var);
            int iO = j75Var.o();
            arrayList.add(ps4.l(iO, size, P(iO), ns4_d.a(), ps4$c.CAPTURE_SESSION_TABLES, j75Var.R()));
        }
        Map map2 = Collections.EMPTY_MAP;
        List list3 = Collections.EMPTY_LIST;
        return e(ns4_d, arrayList, map2, list3, list3);
    }

    public final void W(ns4$d ns4_d, Range range, Size size, int i, rn4 rn4Var, boolean z, Map map, List list) {
        ps4$b ps4_bE = ps4.l(i, size, P(i), ns4_d.a(), ns4_d.k() ? ps4$c.FEATURE_COMBINATION_TABLE : ps4$c.CAPTURE_SESSION_TABLES, rn4Var).e();
        Range range2 = nn4.a;
        int iY = (!range2.equals(range) || z) ? y(i, size, ns4_d.f()) : Integer.MAX_VALUE;
        if (ns4_d.e()) {
            if (ps4_bE == ps4$b.NOT_SUPPORT) {
                return;
            }
            if (!range2.equals(range) && iY < ((Integer) range.getUpper()).intValue()) {
                return;
            }
        }
        Set hashSet = (Set) map.get(ps4_bE);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(ps4_bE, hashSet);
        }
        if (hashSet.contains(Integer.valueOf(iY))) {
            return;
        }
        list.add(size);
        hashSet.add(Integer.valueOf(iY));
    }

    public final void X() {
        this.y.g();
        if (this.w == null) {
            r();
        } else {
            this.w = xt4.a(this.w.b(), this.w.n(), this.y.f(), this.w.l(), this.w.j(), this.w.h(), this.w.f(), this.w.d(), this.w.p());
        }
    }

    public final au4 Y(ns4$c ns4_c, ns4$d ns4_d, List list, Map map, List list2, List list3, Map map2, boolean z) {
        wn2.a("SupportedSurfaceCombination", "resolveSpecsByCheckingMethod: checkingMethod = " + ns4_c);
        int iOrdinal = ns4_c.ordinal();
        if (iOrdinal == 1) {
            return Z(h(ns4_d.a(), ns4_d.d(), map2, ns4_d.g(), ns4_d.i(), ns4_d.f(), ns4_d.e(), true, ns4_d.c(), ns4_d.h()), list, map, list2, list3, map2, z);
        }
        if (iOrdinal != 2) {
            return Z(ns4_d, list, map, list2, list3, map2, z);
        }
        try {
            return Z(ns4_d, list, map, list2, list3, map2, z);
        } catch (IllegalArgumentException e) {
            wn2.b("SupportedSurfaceCombination", "Failed to find a supported combination without feature combo, trying again with feature combo", e);
            return Z(h(ns4_d.a(), ns4_d.d(), map2, ns4_d.g(), ns4_d.i(), ns4_d.f(), ns4_d.e(), true, ns4_d.c(), ns4_d.h()), list, map, list2, list3, map2, z);
        }
    }

    public final au4 Z(ns4$d ns4_d, List list, Map map, List list2, List list3, Map map2, boolean z) {
        HashMap map3;
        HashMap map4;
        int i;
        List list4 = list;
        List list5 = list2;
        wn2.a("SupportedSurfaceCombination", "resolveSpecsBySettings: featureSettings = " + ns4_d);
        if (!ns4_d.k() && !V(ns4_d, list, map)) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.k + ".  May be attempting to bind too many use cases. Existing surfaces: " + list4 + ". New configs: " + list5 + ". GroupableFeature settings: " + ns4_d);
        }
        Map mapI = i(map, ns4_d, z);
        ArrayList arrayList = new ArrayList();
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            j75 j75Var = (j75) list5.get(((Integer) it.next()).intValue());
            List list6 = (List) mapI.get(j75Var);
            if (list6 == null) {
                list6 = Collections.EMPTY_LIST;
            }
            arrayList.add(c(list6, j75Var.o()));
        }
        List listJ = ns4_d.f() ? this.C.j(arrayList) : u(arrayList);
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        HashMap map8 = new HashMap();
        boolean zD = tn4.d(list4, list5);
        int iB = B(list4, ns4_d.f());
        List listC = null;
        if (!this.s || zD) {
            map3 = map7;
            map4 = map8;
            i = iB;
        } else {
            Iterator it2 = listJ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    map3 = map7;
                    map4 = map8;
                    i = iB;
                    break;
                }
                Pair pairM = M(ns4_d, list4, (List) it2.next(), list5, list3, iB, map7, map8);
                map3 = map7;
                map4 = map8;
                i = iB;
                listC = C(ns4_d, (List) pairM.first, map3, map4);
                if (listC != null) {
                    break;
                }
                map3.clear();
                map4.clear();
                list5 = list2;
                map7 = map3;
                iB = i;
                list4 = list;
                map8 = map4;
            }
            wn2.a("SupportedSurfaceCombination", "orderedSurfaceConfigListForStreamUseCase = " + listC);
        }
        List list7 = listC;
        HashMap map9 = map3;
        HashMap map10 = map4;
        ns4$b ns4_bJ = j(ns4_d, list, list2, list3, listJ, list7, map2, i, z);
        wn2.a("SupportedSurfaceCombination", "resolveSpecsBySettings: bestSizesAndFps = " + ns4_bJ);
        List listA = ns4_bJ.a();
        int iD = ns4_bJ.d();
        List listB = ns4_bJ.b();
        int iE = ns4_bJ.e();
        int iC = ns4_bJ.c();
        if (listA == null) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.k + " and Hardware level: " + this.o + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + " New configs: " + list2);
        }
        Range rangeX = nn4.a;
        if (rangeX.equals(ns4_d.c())) {
            iC = iC;
            if (ns4_d.f()) {
                rangeX = x(y02.f, iD, this.C.f(listA));
            }
        } else {
            Range[] rangeArrF = ns4_d.f() ? this.C.f(listA) : (Range[]) this.m.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            Range rangeX2 = x(ns4_d.c(), iD, rangeArrF);
            if (ns4_d.e() || ns4_d.h()) {
                hw3.b(rangeX2.equals(ns4_d.c()), "Target FPS range " + ns4_d.c() + " is not supported. Max FPS supported by the calculated best combination: " + iD + ". Calculated best FPS range for device: " + rangeX2 + ". Device supported FPS ranges: " + Arrays.toString(rangeArrF));
            }
            rangeX = rangeX2;
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            j75 j75Var2 = (j75) it3.next();
            Iterator it4 = it3;
            nn4$a nn4_aH = nn4.a((Size) listA.get(list3.indexOf(Integer.valueOf(list2.indexOf(j75Var2))))).g(ns4_d.f() ? 1 : 0).b((l51) hw3.g((l51) map2.get(j75Var2))).d(tn4.e(j75Var2)).h(ns4_d.d());
            if (!nn4.a.equals(rangeX)) {
                nn4_aH.c(rangeX);
            }
            map6.put(j75Var2, nn4_aH.a());
            it3 = it4;
        }
        if (list7 != null && iD == iE && listA.size() == listB.size()) {
            for (int i2 = 0; i2 < listA.size(); i2++) {
                if (((Size) listA.get(i2)).equals(listB.get(i2))) {
                }
            }
            if (!tn4.k(this.m, list, map6, map5)) {
                tn4.l(map6, map5, map9, map10, list7);
            }
        }
        return new au4(map6, map5, iC);
    }

    public ps4 a0(int i, int i2, Size size, rn4 rn4Var) {
        return ps4.l(i2, size, P(i2), i, ps4$c.CAPTURE_SESSION_TABLES, rn4Var);
    }

    public final void b0(Map map, int i, Rational rational) {
        Size sizeA = A(this.m.e().g(), i, true, rational);
        if (sizeA != null) {
            map.put(Integer.valueOf(i), sizeA);
        }
    }

    public List c(List list, int i) {
        Rational rational;
        int iA = this.z.a(this.k, this.m);
        if (iA == 0) {
            rational = ke.a;
        } else if (iA != 1) {
            rational = null;
            if (iA == 2) {
                Size sizeG = P(256).g(256);
                if (sizeG != null) {
                    rational = new Rational(sizeG.getWidth(), sizeG.getHeight());
                }
            } else if (iA != 3) {
                b75.a("Undefined targetAspectRatio: ", iA);
                return null;
            }
        } else {
            rational = ke.c;
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Size size = (Size) it.next();
                if (ke.a(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.A.a(ps4.f(i), list);
    }

    public final void c0(Map map, Size size, int i) {
        if (this.r) {
            Size sizeA = A(this.m.e().g(), i, false, null);
            Integer numValueOf = Integer.valueOf(i);
            if (sizeA != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeA), new ig0());
            }
            map.put(numValueOf, size);
        }
    }

    public final void d0(Map map, int i) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build$VERSION.SDK_INT < 31 || !this.t || (streamConfigurationMap = (StreamConfigurationMap) this.m.a(ks4.a())) == null) {
            return;
        }
        map.put(Integer.valueOf(i), A(streamConfigurationMap, i, true, null));
    }

    public boolean e(ns4$d ns4_d, List list, Map map, List list2, List list3) {
        Iterator it = L(ns4_d).iterator();
        boolean z = false;
        while (it.hasNext()) {
            z = ((os4) it.next()).d(list) != null;
            if (z) {
                break;
            }
        }
        if (!z || !ns4_d.k()) {
            return z;
        }
        mf4 mf4VarG = g(ns4_d, list, map, list2, list3);
        boolean zB = this.D.b(mf4VarG);
        Iterator it2 = mf4VarG.o().iterator();
        while (it2.hasNext()) {
            ((zw0) it2.next()).d();
        }
        return zB;
    }

    public final mf4 g(ns4$d ns4_d, List list, Map map, List list2, List list3) {
        Range rangeC = ns4_d.c();
        mf4$h mf4_h = new mf4$h();
        for (int i = 0; i < list.size(); i++) {
            ps4 ps4Var = (ps4) list.get(i);
            Size sizeH = ps4Var.h(P(ps4Var.g()));
            j75 j75Var = (j75) list2.get(((Integer) list3.get(i)).intValue());
            l51 l51Var = (l51) map.get(ps4Var);
            Objects.requireNonNull(l51Var);
            mf4$b mf4_bA = vh1.a(j75Var, sizeH, l51Var);
            mf4_bA.t(nn4.a.equals(rangeC) ? ss1.k : rangeC);
            if (ns4_d.g()) {
                mf4_bA.x(2);
            }
            mf4_h.b(mf4_bA.p());
            hw3.j(mf4_h.f(), "Cannot create a combined SessionConfig for feature combo after adding " + j75Var + " with " + ps4Var + " due to [" + mf4_h.d() + "]; surfaceConfigList = " + list + ", featureSettings = " + ns4_d + ", newUseCaseConfigs = " + list2);
        }
        return mf4_h.c();
    }

    public final ns4$d h(int i, boolean z, Map map, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Range range, boolean z7) {
        int iJ = J(map);
        if (i != 0 && z3) {
            kj5.a("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", new Object[]{this.k, i50.a(i)});
            return null;
        }
        if (i != 0 && iJ == 10) {
            kj5.a("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", new Object[]{this.k, i50.a(i)});
            return null;
        }
        if (i != 0 && z5) {
            kj5.a("Camera device id is %s. Feature combination query is not currently supported in %s camera mode.", new Object[]{this.k, i50.a(i)});
            return null;
        }
        if (z4 && z5) {
            xm5.a("High-speed session is not supported with feature combination");
            return null;
        }
        if (z4 && !this.C.m()) {
            xm5.a("High-speed session is not supported on this device.");
            return null;
        }
        if (z5 && range == nn4.a && z6) {
            range = ss1.k;
        }
        return ns4$d.j(i, z, iJ, z2, z3, z4, z5, z6, range, z7);
    }

    public Map i(Map map, ns4$d ns4_d, boolean z) {
        HashMap map2 = new HashMap();
        for (j75 j75Var : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap map3 = new HashMap();
            List list = (List) map.get(j75Var);
            Objects.requireNonNull(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                W(ns4_d, ns4_d.c(), (Size) it.next(), j75Var.o(), j75Var.R(), z, map3, arrayList);
            }
            map2.put(j75Var, arrayList);
        }
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0110 A[PHI: r6 r7 r10
  0x0110: PHI (r6v2 boolean) = (r6v1 boolean), (r6v1 boolean), (r6v1 boolean), (r6v3 boolean) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010c] A[DONT_GENERATE, DONT_INLINE]
  0x0110: PHI (r7v3 int) = (r7v1 int), (r7v1 int), (r7v5 int), (r7v6 int) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010c] A[DONT_GENERATE, DONT_INLINE]
  0x0110: PHI (r10v3 java.util.List) = (r10v1 java.util.List), (r10v1 java.util.List), (r10v5 java.util.List), (r10v6 java.util.List) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0138  */
    public final ns4$b j(ns4$d ns4_d, List list, List list2, List list3, List list4, List list5, Map map, int i, boolean z) {
        ns4$d ns4_d2;
        Range rangeC = ns4_d.c();
        Iterator it = list4.iterator();
        int i2 = Integer.MAX_VALUE;
        boolean z2 = false;
        int i3 = Integer.MAX_VALUE;
        boolean z3 = false;
        int i4 = Integer.MAX_VALUE;
        List list6 = null;
        List list7 = null;
        while (true) {
            if (!it.hasNext()) {
                ns4_d2 = ns4_d;
                break;
            }
            List list8 = (List) it.next();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            Pair pairM = M(ns4_d, list, list8, list2, list3, i, map2, map3);
            List list9 = (List) pairM.first;
            int iIntValue = ((Integer) pairM.second).intValue();
            boolean zS = S(i, rangeC, iIntValue);
            HashMap map4 = new HashMap();
            Iterator it2 = it;
            int i5 = 0;
            while (i5 < list9.size()) {
                ps4 ps4Var = (ps4) list9.get(i5);
                l51 l51VarC = l51.c;
                int i6 = i5;
                if (map2.containsKey(Integer.valueOf(i6))) {
                    ff ffVar = (ff) map2.get(Integer.valueOf(i6));
                    Objects.requireNonNull(ffVar);
                    l51VarC = ffVar.c();
                } else {
                    if (map3.containsKey(Integer.valueOf(i6))) {
                        j75 j75Var = (j75) map3.get(Integer.valueOf(i6));
                        Objects.requireNonNull(j75Var);
                        l51VarC = (l51) map.get(j75Var);
                    }
                    map4.put(ps4Var, l51VarC);
                    i5 = i6 + 1;
                }
                map4.put(ps4Var, l51VarC);
                i5 = i6 + 1;
            }
            j65 j65Var = new j65(new ms4(this, ns4_d, list9, map4, list2, list3));
            if (z && ((Boolean) j65Var.getValue()).booleanValue() && (i2 == Integer.MAX_VALUE || i2 < iIntValue)) {
                i2 = iIntValue;
            }
            if (!z2 && ((Boolean) j65Var.getValue()).booleanValue()) {
                if (i3 == Integer.MAX_VALUE || i3 < iIntValue) {
                    i3 = iIntValue;
                    list6 = list8;
                }
                if (!zS) {
                    if (list5 == null) {
                    }
                    it = it2;
                } else {
                    if (z3 && !z) {
                        ns4_d2 = ns4_d;
                        i3 = iIntValue;
                        list6 = list8;
                        break;
                    }
                    z2 = true;
                    i3 = iIntValue;
                    list6 = list8;
                    if (list5 == null) {
                    }
                    it = it2;
                }
            } else {
                if (list5 == null && !z3) {
                    ns4_d2 = ns4_d;
                    if (C(ns4_d2, list9, map2, map3) != null) {
                        if (i4 == Integer.MAX_VALUE || i4 < iIntValue) {
                            i4 = iIntValue;
                            list7 = list8;
                        }
                        if (!zS) {
                            continue;
                        } else {
                            if (z2 && !z) {
                                i4 = iIntValue;
                                list7 = list8;
                                break;
                            }
                            z3 = true;
                            i4 = iIntValue;
                            list7 = list8;
                        }
                    } else {
                        continue;
                    }
                }
                it = it2;
            }
        }
        return (!ns4_d2.e() || nn4.a.equals(rangeC) || (i3 != Integer.MAX_VALUE && i3 >= ((Integer) rangeC.getUpper()).intValue())) ? ns4$b.f(list6, list7, i3, i4, i2) : ns4$b.f(null, null, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    public final void k() {
        this.h.addAll(az1.e());
    }

    public final void l() {
        this.c.addAll(az1.g());
    }

    public final void m() {
        this.f.addAll(az1.c());
    }

    public final void n() {
        if (this.C.m()) {
            this.e.clear();
            Size sizeI = this.C.i();
            if (sizeI != null) {
                this.e.addAll(az1.b(sizeI, P(34)));
            }
        }
    }

    public final void o() {
        if (Build$VERSION.SDK_INT >= 33) {
            this.d.addAll(az1.l());
        }
    }

    public final void p() {
        if (Build$VERSION.SDK_INT >= 33) {
            this.j.addAll(az1.n());
        }
    }

    public final void q() {
        this.a.addAll(az1.d(this.o, this.p, this.q));
        this.a.addAll(this.n.a(this.k));
    }

    public final void r() {
        this.w = xt4.a(bj4.c, new HashMap(), this.y.f(), new HashMap(), G(), new HashMap(), new HashMap(), new HashMap(), new HashMap());
    }

    public final void s() {
        this.i.addAll(az1.o());
    }

    public final void t() {
        this.b.addAll(az1.p());
    }

    public final List u(List list) {
        Iterator it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= ((List) it.next()).size();
        }
        if (size == 0) {
            xm5.a("Failed to find supported resolutions.");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / ((List) list.get(0)).size();
        int i2 = size;
        for (int i3 = 0; i3 < list.size(); i3++) {
            List list2 = (List) list.get(i3);
            for (int i4 = 0; i4 < size; i4++) {
                ((List) arrayList.get(i4)).add((Size) list2.get((i4 % i2) / size2));
            }
            if (i3 < list.size() - 1) {
                i2 = size2;
                size2 /= ((List) list.get(i3 + 1)).size();
            }
        }
        return arrayList;
    }

    public final boolean v(boolean z, Boolean bool) {
        if (bool == null || bool.booleanValue() == z) {
            return z;
        }
        uk5.a("All isStrictFpsRequired should be the same");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    public final ns4$c w(Collection collection, Range range, boolean z, boolean z2, boolean z3) {
        if (!z3) {
            return ns4$c.WITHOUT_FEATURE_COMBO;
        }
        ?? Contains = collection.contains(l51.f);
        int i = Contains;
        if (range != null) {
            i = Contains;
            if (((Integer) range.getUpper()).intValue() == 60) {
                i = Contains + 1;
            }
        }
        if (z) {
            i++;
        }
        if (z2) {
            i++;
        }
        if (i > 1) {
            return ns4$c.WITH_FEATURE_COMBO;
        }
        return i == 1 ? ns4$c.WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT : ns4$c.WITHOUT_FEATURE_COMBO;
    }

    public final Range x(Range range, int i, Range[] rangeArr) {
        Range rangeF = nn4.a;
        if (rangeF.equals(range) || rangeArr == null) {
            return rangeF;
        }
        Range range2 = new Range(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i)));
        int iF = 0;
        for (Range range3 : rangeArr) {
            Objects.requireNonNull(range3);
            if (i >= ((Integer) range3.getLower()).intValue()) {
                if (rangeF.equals(nn4.a)) {
                    rangeF = range3;
                }
                if (range3.equals(range2)) {
                    return range3;
                }
                try {
                    int iF2 = F(range3.intersect(range2));
                    if (iF == 0) {
                        iF = iF2;
                    } else {
                        if (iF2 >= iF) {
                            rangeF = f(range2, rangeF, range3);
                            iF = F(range2.intersect(rangeF));
                        }
                        range3 = rangeF;
                    }
                } catch (IllegalArgumentException unused) {
                    if (iF != 0 || (E(range3, range2) >= E(rangeF, range2) && (E(range3, range2) != E(rangeF, range2) || (((Integer) range3.getLower()).intValue() <= ((Integer) rangeF.getUpper()).intValue() && F(range3) >= F(rangeF))))) {
                    }
                }
                rangeF = range3;
            }
        }
        return rangeF;
    }

    public final int y(int i, Size size, boolean z) {
        hw3.i(!z || i == 34);
        return z ? this.C.h(size) : z(this.m, i, size);
    }

    public final int z(r30 r30Var, int i, Size size) {
        xm4 xm4VarE = r30Var.e();
        Objects.requireNonNull(xm4VarE);
        long jE = xm4VarE.e(i, size);
        if (jE > 0) {
            return (int) (1.0E9d / jE);
        }
        if (!this.u) {
            return Integer.MAX_VALUE;
        }
        wn2.l("SupportedSurfaceCombination", "minFrameDuration: " + jE + " is invalid for imageFormat = " + i + ", size = " + size);
        return 0;
    }

    public final void d() {
    }
}
