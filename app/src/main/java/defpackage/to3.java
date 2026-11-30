package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class to3 implements q34 {
    public static final w74[] a = new w74[0];

    public static w74[] c(hq hqVar, Map map, boolean z) {
        ArrayList arrayList = new ArrayList();
        so3 so3VarB = yx0.b(hqVar, map, z);
        for (z74[] z74VarArr : so3VarB.b()) {
            kp0 kp0VarI = vo3.i(so3VarB.a(), z74VarArr[4], z74VarArr[5], z74VarArr[6], z74VarArr[7], f(z74VarArr), d(z74VarArr));
            w74 w74Var = new w74(kp0VarI.h(), kp0VarI.e(), z74VarArr, an.PDF_417);
            w74Var.h(y74.ERROR_CORRECTION_LEVEL, kp0VarI.b());
            uo3 uo3Var = (uo3) kp0VarI.d();
            if (uo3Var != null) {
                w74Var.h(y74.PDF417_EXTRA_METADATA, uo3Var);
            }
            arrayList.add(w74Var);
        }
        return (w74[]) arrayList.toArray(a);
    }

    public static int d(z74[] z74VarArr) {
        return Math.max(Math.max(e(z74VarArr[0], z74VarArr[4]), (e(z74VarArr[6], z74VarArr[2]) * 17) / 18), Math.max(e(z74VarArr[1], z74VarArr[5]), (e(z74VarArr[7], z74VarArr[3]) * 17) / 18));
    }

    public static int e(z74 z74Var, z74 z74Var2) {
        if (z74Var == null || z74Var2 == null) {
            return 0;
        }
        return (int) Math.abs(z74Var.c() - z74Var2.c());
    }

    public static int f(z74[] z74VarArr) {
        return Math.min(Math.min(g(z74VarArr[0], z74VarArr[4]), (g(z74VarArr[6], z74VarArr[2]) * 17) / 18), Math.min(g(z74VarArr[1], z74VarArr[5]), (g(z74VarArr[7], z74VarArr[3]) * 17) / 18));
    }

    public static int g(z74 z74Var, z74 z74Var2) {
        if (z74Var == null || z74Var2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(z74Var.c() - z74Var2.c());
    }

    @Override // defpackage.q34
    public w74 a(hq hqVar, Map map) throws f53 {
        w74 w74Var;
        w74[] w74VarArrC = c(hqVar, map, false);
        if (w74VarArrC.length == 0 || (w74Var = w74VarArrC[0]) == null) {
            throw f53.getNotFoundInstance();
        }
        return w74Var;
    }

    @Override // defpackage.q34
    public w74 b(hq hqVar) {
        return a(hqVar, null);
    }

    @Override // defpackage.q34
    public void reset() {
    }
}
