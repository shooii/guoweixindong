package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class pf4 {
    public static xq1 a(of4 of4Var, xq1 xq1Var) {
        boolean z;
        if (of4Var == null) {
            return xq1Var;
        }
        xq1$a xq1_a = new xq1$a(xq1Var);
        boolean z2 = true;
        if (xq1Var.c().isEmpty() || b(of4Var, 1, 2)) {
            z = false;
        } else {
            xq1_a.c(1);
            z = true;
        }
        if (!xq1Var.b().isEmpty() && !b(of4Var, 3)) {
            xq1_a.c(2);
            z = true;
        }
        if (xq1Var.d().isEmpty() || b(of4Var, 4)) {
            z2 = z;
        } else {
            xq1_a.c(4);
        }
        if (!z2) {
            return xq1Var;
        }
        xq1 xq1VarB = xq1_a.b();
        if (xq1VarB.c().isEmpty() && xq1VarB.b().isEmpty() && xq1VarB.d().isEmpty()) {
            return null;
        }
        return xq1_a.b();
    }

    public static boolean b(of4 of4Var, int... iArr) {
        if (of4Var == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return of4Var.a().containsAll(arrayList);
    }
}
