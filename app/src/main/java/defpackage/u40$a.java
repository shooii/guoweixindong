package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u40$a {
    public /* synthetic */ u40$a(ts0 ts0Var) {
        this();
    }

    public static /* synthetic */ u40 d(u40$a u40_a, String str, String str2, w52 w52Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            w52Var = null;
        }
        return u40_a.b(str, str2, w52Var);
    }

    public final u40 a(String str) {
        str.getClass();
        return d(this, str, null, null, 6, null);
    }

    public final u40 b(String str, String str2, w52 w52Var) {
        str.getClass();
        List listP = hf0.p(new String[]{str});
        if (str2 != null) {
            listP.add(str2);
        }
        return c(listP, w52Var);
    }

    public final u40 c(List list, w52 w52Var) {
        list.getClass();
        return new u40(list, w52Var, null);
    }

    public final u40 e(k3 k3Var, k3 k3Var2) {
        k3Var.getClass();
        String strG = k3Var2 != null ? k3Var2.g() : null;
        w52 w52VarX = k3Var.a().X();
        w52VarX.getClass();
        String strG2 = k3Var.g();
        strG2.getClass();
        return b(strG2, strG, w52VarX);
    }

    public u40$a() {
    }
}
