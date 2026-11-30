package defpackage;

import android.graphics.Rect;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qn4 implements pn4 {
    public final k75 c;
    public m40 d;

    public qn4(k75 k75Var, m40 m40Var) {
        k75Var.getClass();
        this.c = k75Var;
        this.d = m40Var;
    }

    @Override // defpackage.pn4
    public void a(m40 m40Var) {
        m40Var.getClass();
        this.d = m40Var;
    }

    @Override // defpackage.pn4
    public on4 b(int i, w40 w40Var, List list, List list2, u30 u30Var, int i2, Range range, boolean z, boolean z2) {
        w40Var.getClass();
        list.getClass();
        list2.getClass();
        u30Var.getClass();
        range.getClass();
        Pair pairC = c(i, w40Var, list2);
        Object obj = pairC.second;
        obj.getClass();
        Map mapK = q60.K(list, u30Var.j(), this.c, i2, range);
        mapK.getClass();
        on4 on4VarD = d(i, w40Var, list, (Map) obj, mapK, z, z2);
        Object obj2 = pairC.first;
        obj2.getClass();
        return new on4(lr2.k((Map) obj2, on4VarD.b()), on4VarD.a());
    }

    public final Pair c(int i, w40 w40Var, List list) {
        ArrayList arrayList = new ArrayList();
        String strG = w40Var.g();
        strG.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            nn4 nn4VarG = c75Var.g();
            if (nn4VarG == null) {
                xm5.a("Attached stream spec cannot be null for already attached use cases.");
                return null;
            }
            m40 m40Var = this.d;
            if (m40Var == null) {
                uk5.a("Required value was null.");
                return null;
            }
            int iP = c75Var.p();
            Size sizeH = c75Var.h();
            if (sizeH == null) {
                xm5.a("Attached surface resolution cannot be null for already attached use cases.");
                return null;
            }
            ps4 ps4VarA = m40Var.a(i, strG, iP, sizeH, c75Var.l().R());
            ps4VarA.getClass();
            int iP2 = c75Var.p();
            Size sizeH2 = c75Var.h();
            sizeH2.getClass();
            l51 l51VarB = nn4VarG.b();
            List listM0 = jn4.m0(c75Var);
            bi0 bi0VarD = nn4VarG.d();
            int iN = c75Var.l().n(0);
            Range rangeW = c75Var.l().w(nn4.a);
            if (rangeW == null) {
                xm5.a("Required value was null.");
                return null;
            }
            ff ffVarA = ff.a(ps4VarA, iP2, sizeH2, l51VarB, listM0, bi0VarD, iN, rangeW, c75Var.l().C());
            ffVarA.getClass();
            arrayList.add(ffVarA);
            linkedHashMap2.put(ffVarA, c75Var);
            linkedHashMap.put(c75Var, nn4VarG);
        }
        return new Pair(linkedHashMap, linkedHashMap2);
    }

    public final on4 d(int i, w40 w40Var, List list, Map map, Map map2, boolean z, boolean z2) {
        int iC;
        Rect rectH;
        hs4 hs4Var;
        Iterator it;
        String strG = w40Var.g();
        strG.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list.isEmpty()) {
            iC = Integer.MAX_VALUE;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            try {
                rectH = w40Var.h();
                loop0: while (true) {
                    boolean z3 = false;
                    while (true) {
                        if (!it.hasNext()) {
                            m40 m40Var = this.d;
                            if (m40Var == null) {
                                uk5.a("Required value was null.");
                                return null;
                            }
                            au4 au4VarG = m40Var.g(i, strG, new ArrayList(map.keySet()), linkedHashMap3, z3, q60.T(list), z, z2);
                            au4VarG.getClass();
                            Map mapA = au4VarG.a();
                            Map mapB = au4VarG.b();
                            iC = au4VarG.c();
                            for (Map$Entry map$Entry : linkedHashMap2.entrySet()) {
                                Object value = map$Entry.getValue();
                                Object obj = mapA.get(map$Entry.getKey());
                                if (obj == null) {
                                    xm5.a("Required value was null.");
                                    return null;
                                }
                                linkedHashMap.put(value, obj);
                            }
                            for (Map$Entry map$Entry2 : mapB.entrySet()) {
                                if (map.containsKey(map$Entry2.getKey())) {
                                    Object obj2 = map.get(map$Entry2.getKey());
                                    if (obj2 == null) {
                                        xm5.a("Required value was null.");
                                        return null;
                                    }
                                    linkedHashMap.put(obj2, map$Entry2.getValue());
                                }
                            }
                            break loop0;
                        }
                        c75 c75Var = (c75) it.next();
                        Object obj3 = map2.get(c75Var);
                        if (obj3 == null) {
                            xm5.a("Required value was null.");
                            return null;
                        }
                        q60$b q60_b = (q60$b) obj3;
                        j75 j75VarI = c75Var.I(w40Var, q60_b.a, q60_b.b);
                        j75VarI.getClass();
                        linkedHashMap2.put(j75VarI, c75Var);
                        List listM = hs4Var.m(j75VarI);
                        listM.getClass();
                        linkedHashMap3.put(j75VarI, listM);
                        if ((c75Var instanceof ww3) || (c75Var instanceof jn4)) {
                            if (j75VarI.B() == 2) {
                                z3 = true;
                            }
                        }
                    }
                }
            } catch (NullPointerException unused) {
                rectH = null;
            }
            hs4Var = new hs4(w40Var, rectH != null ? t25.m(rectH) : null);
            it = list.iterator();
        }
        return new on4(linkedHashMap, iC);
    }
}
