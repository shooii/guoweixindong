package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class w23 extends qm3 {
    public static final s55[] b = new s55[0];
    public final s55[] a;

    public w23(Map map) {
        Collection collection = map == null ? null : (Collection) map.get(oo0.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(an.EAN_13)) {
                arrayList.add(new u51());
            } else if (collection.contains(an.UPC_A)) {
                arrayList.add(new o55());
            }
            if (collection.contains(an.EAN_8)) {
                arrayList.add(new v51());
            }
            if (collection.contains(an.UPC_E)) {
                arrayList.add(new t55());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new u51());
            arrayList.add(new v51());
            arrayList.add(new t55());
        }
        this.a = (s55[]) arrayList.toArray(b);
    }

    @Override // defpackage.qm3
    public w74 c(int i, kq kqVar, Map map) throws f53 {
        int[] iArrP = s55.p(kqVar);
        for (s55 s55Var : this.a) {
            try {
                w74 w74VarM = s55Var.m(i, kqVar, iArrP, map);
                boolean z = w74VarM.b() == an.EAN_13 && w74VarM.f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(oo0.POSSIBLE_FORMATS);
                boolean z2 = collection == null || collection.contains(an.UPC_A);
                if (!z || !z2) {
                    return w74VarM;
                }
                w74 w74Var = new w74(w74VarM.f().substring(1), w74VarM.c(), w74VarM.e(), an.UPC_A);
                w74Var.g(w74VarM.d());
                return w74Var;
            } catch (r34 unused) {
            }
        }
        throw f53.getNotFoundInstance();
    }

    @Override // defpackage.qm3, defpackage.q34
    public void reset() {
        for (s55 s55Var : this.a) {
            s55Var.reset();
        }
    }
}
