package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class vl implements q34 {
    @Override // defpackage.q34
    public w74 a(hq hqVar, Map map) throws f53, as1 {
        z74[] z74VarArrB;
        f53 f53Var;
        z74[] z74VarArrB2;
        as1 as1Var;
        a84 a84Var;
        wx0 wx0Var = new wx0(hqVar.a());
        kp0 kp0VarC = null;
        try {
            ul ulVarA = wx0Var.a(false);
            z74VarArrB = ulVarA.b();
            try {
                as1Var = null;
                kp0VarC = new zo0().c(ulVarA);
                z74VarArrB2 = z74VarArrB;
                f53Var = null;
            } catch (as1 e) {
                e = e;
                as1Var = e;
                z74VarArrB2 = z74VarArrB;
                f53Var = null;
            } catch (f53 e2) {
                e = e2;
                z74[] z74VarArr = z74VarArrB;
                f53Var = e;
                z74VarArrB2 = z74VarArr;
                as1Var = null;
            }
        } catch (as1 e3) {
            e = e3;
            z74VarArrB = null;
        } catch (f53 e4) {
            e = e4;
            z74VarArrB = null;
        }
        if (kp0VarC == null) {
            try {
                ul ulVarA2 = wx0Var.a(true);
                z74VarArrB2 = ulVarA2.b();
                kp0VarC = new zo0().c(ulVarA2);
            } catch (as1 | f53 e5) {
                if (f53Var != null) {
                    throw f53Var;
                }
                if (as1Var != null) {
                    throw as1Var;
                }
                throw e5;
            }
        }
        z74[] z74VarArr2 = z74VarArrB2;
        if (map != null && (a84Var = (a84) map.get(oo0.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (z74 z74Var : z74VarArr2) {
                a84Var.a(z74Var);
            }
        }
        w74 w74Var = new w74(kp0VarC.h(), kp0VarC.e(), kp0VarC.c(), z74VarArr2, an.AZTEC, System.currentTimeMillis());
        List listA = kp0VarC.a();
        if (listA != null) {
            w74Var.h(y74.BYTE_SEGMENTS, listA);
        }
        String strB = kp0VarC.b();
        if (strB != null) {
            w74Var.h(y74.ERROR_CORRECTION_LEVEL, strB);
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
