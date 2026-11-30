package com.google.common.collect;

import defpackage.co3;
import defpackage.jg0;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class g0$b extends co3 implements Serializable {
    static final co3 INSTANCE = new g0$b();
    private static final long serialVersionUID = 0;

    private g0$b() {
    }

    public int compare(g0 g0Var, g0 g0Var2) {
        return jg0.k().f(g0Var.lowerBound, g0Var2.lowerBound).f(g0Var.upperBound, g0Var2.upperBound).j();
    }

    @Override // defpackage.co3, java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return compare((g0) obj, (g0) obj2);
    }
}
