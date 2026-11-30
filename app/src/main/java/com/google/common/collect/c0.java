package com.google.common.collect;

import defpackage.b33;
import defpackage.fw3;
import defpackage.mr4;
import defpackage.sf4;
import defpackage.uv1;
import defpackage.vl2;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class c0 {
    public static boolean a(b33 b33Var, Object obj) {
        if (obj == b33Var) {
            return true;
        }
        if (obj instanceof b33) {
            return b33Var.asMap().equals(((b33) obj).asMap());
        }
        return false;
    }

    public static vl2 b(Map map, mr4 mr4Var) {
        return new c0$a(map, mr4Var);
    }

    public static sf4 c(Map map, mr4 mr4Var) {
        return new c0$b(map, mr4Var);
    }

    public static vl2 d(vl2 vl2Var, z$k z_k) {
        return new c0$e(vl2Var, z_k);
    }

    public static vl2 e(vl2 vl2Var, uv1 uv1Var) {
        fw3.n(uv1Var);
        return d(vl2Var, z.c(uv1Var));
    }
}
