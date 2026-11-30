package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class yy1 {
    public static tg5 a(vi0 vi0Var, int i, ArrayList arrayList, tg5 tg5Var) {
        int iO1;
        int i2 = i == 0 ? vi0Var.I0 : vi0Var.J0;
        if (i2 != -1 && (tg5Var == null || i2 != tg5Var.b)) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                tg5 tg5Var2 = (tg5) arrayList.get(i3);
                if (tg5Var2.c() == i2) {
                    if (tg5Var != null) {
                        tg5Var.g(i, tg5Var2);
                        arrayList.remove(tg5Var);
                    }
                    tg5Var = tg5Var2;
                    break;
                }
            }
        } else if (i2 != -1) {
            return tg5Var;
        }
        if (tg5Var == null) {
            if ((vi0Var instanceof s02) && (iO1 = ((s02) vi0Var).o1(i)) != -1) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    tg5 tg5Var3 = (tg5) arrayList.get(i4);
                    if (tg5Var3.c() == iO1) {
                        tg5Var = tg5Var3;
                        break;
                    }
                }
            }
            if (tg5Var == null) {
                tg5Var = new tg5(i);
            }
            arrayList.add(tg5Var);
        }
        if (tg5Var.a(vi0Var)) {
            if (vi0Var instanceof cz1) {
                cz1 cz1Var = (cz1) vi0Var;
                cz1Var.n1().b(cz1Var.o1() == 0 ? 1 : 0, arrayList, tg5Var);
            }
            if (i == 0) {
                vi0Var.I0 = tg5Var.c();
                vi0Var.O.b(i, arrayList, tg5Var);
                vi0Var.Q.b(i, arrayList, tg5Var);
            } else {
                vi0Var.J0 = tg5Var.c();
                vi0Var.P.b(i, arrayList, tg5Var);
                vi0Var.S.b(i, arrayList, tg5Var);
                vi0Var.R.b(i, arrayList, tg5Var);
            }
            vi0Var.V.b(i, arrayList, tg5Var);
        }
        return tg5Var;
    }

    public static tg5 b(ArrayList arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            tg5 tg5Var = (tg5) arrayList.get(i2);
            if (i == tg5Var.b) {
                return tg5Var;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x033f  */
    public static boolean c(wi0 wi0Var, ep$b ep_b) {
        tg5 tg5Var;
        boolean z;
        tg5 tg5Var2;
        ArrayList arrayListN1 = wi0Var.n1();
        int size = arrayListN1.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            vi0 vi0Var = (vi0) arrayListN1.get(i2);
            if (!d(wi0Var.y(), wi0Var.R(), vi0Var.y(), vi0Var.R())) {
                return false;
            }
        }
        int i3 = 0;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i3 < size) {
            vi0 vi0Var2 = (vi0) arrayListN1.get(i3);
            if (!d(wi0Var.y(), wi0Var.R(), vi0Var2.y(), vi0Var2.R())) {
                wi0.N1(i, vi0Var2, ep_b, wi0Var.p1, ep$a.k);
            }
            boolean z2 = vi0Var2 instanceof cz1;
            if (z2) {
                cz1 cz1Var = (cz1) vi0Var2;
                if (cz1Var.o1() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(cz1Var);
                }
                if (cz1Var.o1() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(cz1Var);
                }
            }
            if (vi0Var2 instanceof s02) {
                if (vi0Var2 instanceof kn) {
                    kn knVar = (kn) vi0Var2;
                    if (knVar.t1() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(knVar);
                    }
                    if (knVar.t1() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(knVar);
                    }
                } else {
                    s02 s02Var = (s02) vi0Var2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(s02Var);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(s02Var);
                }
            }
            if (vi0Var2.O.f == null && vi0Var2.Q.f == null && !z2 && !(vi0Var2 instanceof kn)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(vi0Var2);
            }
            if (vi0Var2.P.f == null && vi0Var2.R.f == null && vi0Var2.S.f == null && !z2 && !(vi0Var2 instanceof kn)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(vi0Var2);
            }
            i3++;
            i = 0;
        }
        ArrayList arrayList7 = new ArrayList();
        if (arrayList != null) {
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj = arrayList.get(i4);
                i4++;
                a((cz1) obj, 0, arrayList7, null);
            }
        }
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                s02 s02Var2 = (s02) obj2;
                tg5 tg5VarA = a(s02Var2, 0, arrayList7, null);
                s02Var2.n1(arrayList7, 0, tg5VarA);
                tg5VarA.b(arrayList7);
            }
        }
        ti0 ti0VarM = wi0Var.m(ti0$b.LEFT);
        if (ti0VarM.c() != null) {
            Iterator it = ti0VarM.c().iterator();
            while (it.hasNext()) {
                a(((ti0) it.next()).d, 0, arrayList7, null);
            }
        }
        ti0 ti0VarM2 = wi0Var.m(ti0$b.RIGHT);
        if (ti0VarM2.c() != null) {
            Iterator it2 = ti0VarM2.c().iterator();
            while (it2.hasNext()) {
                a(((ti0) it2.next()).d, 0, arrayList7, null);
            }
        }
        ti0 ti0VarM3 = wi0Var.m(ti0$b.CENTER);
        if (ti0VarM3.c() != null) {
            Iterator it3 = ti0VarM3.c().iterator();
            while (it3.hasNext()) {
                a(((ti0) it3.next()).d, 0, arrayList7, null);
            }
        }
        if (arrayList5 != null) {
            int size4 = arrayList5.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj3 = arrayList5.get(i6);
                i6++;
                a((vi0) obj3, 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            int size5 = arrayList3.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj4 = arrayList3.get(i7);
                i7++;
                a((cz1) obj4, 1, arrayList7, null);
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            int i8 = 0;
            while (i8 < size6) {
                Object obj5 = arrayList4.get(i8);
                i8++;
                s02 s02Var3 = (s02) obj5;
                tg5 tg5VarA2 = a(s02Var3, 1, arrayList7, null);
                s02Var3.n1(arrayList7, 1, tg5VarA2);
                tg5VarA2.b(arrayList7);
            }
        }
        ti0 ti0VarM4 = wi0Var.m(ti0$b.TOP);
        if (ti0VarM4.c() != null) {
            Iterator it4 = ti0VarM4.c().iterator();
            while (it4.hasNext()) {
                a(((ti0) it4.next()).d, 1, arrayList7, null);
            }
        }
        ti0 ti0VarM5 = wi0Var.m(ti0$b.BASELINE);
        if (ti0VarM5.c() != null) {
            Iterator it5 = ti0VarM5.c().iterator();
            while (it5.hasNext()) {
                a(((ti0) it5.next()).d, 1, arrayList7, null);
            }
        }
        ti0 ti0VarM6 = wi0Var.m(ti0$b.BOTTOM);
        if (ti0VarM6.c() != null) {
            Iterator it6 = ti0VarM6.c().iterator();
            while (it6.hasNext()) {
                a(((ti0) it6.next()).d, 1, arrayList7, null);
            }
        }
        ti0 ti0VarM7 = wi0Var.m(ti0$b.CENTER);
        if (ti0VarM7.c() != null) {
            Iterator it7 = ti0VarM7.c().iterator();
            while (it7.hasNext()) {
                a(((ti0) it7.next()).d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            int size7 = arrayList6.size();
            int i9 = 0;
            while (i9 < size7) {
                Object obj6 = arrayList6.get(i9);
                i9++;
                a((vi0) obj6, 1, arrayList7, null);
            }
        }
        for (int i10 = 0; i10 < size; i10++) {
            vi0 vi0Var3 = (vi0) arrayListN1.get(i10);
            if (vi0Var3.q0()) {
                tg5 tg5VarB = b(arrayList7, vi0Var3.I0);
                tg5 tg5VarB2 = b(arrayList7, vi0Var3.J0);
                if (tg5VarB != null && tg5VarB2 != null) {
                    tg5VarB.g(0, tg5VarB2);
                    tg5VarB2.i(2);
                    arrayList7.remove(tg5VarB);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (wi0Var.y() == vi0$b.WRAP_CONTENT) {
            int size8 = arrayList7.size();
            tg5Var = null;
            int i11 = 0;
            int i12 = 0;
            while (i12 < size8) {
                Object obj7 = arrayList7.get(i12);
                i12++;
                tg5 tg5Var3 = (tg5) obj7;
                if (tg5Var3.d() != 1) {
                    tg5Var3.h(false);
                    int iF = tg5Var3.f(wi0Var.G1(), 0);
                    if (iF > i11) {
                        tg5Var = tg5Var3;
                        i11 = iF;
                    }
                }
            }
            if (tg5Var != null) {
                wi0Var.M0(vi0$b.FIXED);
                wi0Var.g1(i11);
                tg5Var.h(true);
            } else {
                tg5Var = null;
            }
        } else {
            tg5Var = null;
        }
        if (wi0Var.R() == vi0$b.WRAP_CONTENT) {
            int size9 = arrayList7.size();
            tg5Var2 = null;
            int i13 = 0;
            int i14 = 0;
            while (i13 < size9) {
                Object obj8 = arrayList7.get(i13);
                i13++;
                tg5 tg5Var4 = (tg5) obj8;
                if (tg5Var4.d() != 0) {
                    tg5Var4.h(false);
                    int iF2 = tg5Var4.f(wi0Var.G1(), 1);
                    if (iF2 > i14) {
                        tg5Var2 = tg5Var4;
                        i14 = iF2;
                    }
                }
            }
            z = true;
            if (tg5Var2 != null) {
                wi0Var.c1(vi0$b.FIXED);
                wi0Var.I0(i14);
                tg5Var2.h(true);
            }
            if (tg5Var == null || tg5Var2 != null) {
                return z;
            }
            return false;
        }
        z = true;
        tg5Var2 = null;
        if (tg5Var == null) {
        }
        return z;
    }

    public static boolean d(vi0$b vi0_b, vi0$b vi0_b2, vi0$b vi0_b3, vi0$b vi0_b4) {
        vi0$b vi0_b5;
        vi0$b vi0_b6;
        vi0$b vi0_b7 = vi0$b.FIXED;
        return (vi0_b3 == vi0_b7 || vi0_b3 == (vi0_b6 = vi0$b.WRAP_CONTENT) || (vi0_b3 == vi0$b.MATCH_PARENT && vi0_b != vi0_b6)) || (vi0_b4 == vi0_b7 || vi0_b4 == (vi0_b5 = vi0$b.WRAP_CONTENT) || (vi0_b4 == vi0$b.MATCH_PARENT && vi0_b2 != vi0_b5));
    }
}
