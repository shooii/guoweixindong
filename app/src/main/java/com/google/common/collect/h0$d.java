package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class h0$d implements Serializable {
    final k domain;
    final g0 range;

    private h0$d(g0 g0Var, k kVar) {
        this.range = g0Var;
        this.domain = kVar;
    }

    private Object readResolve() {
        return new h0(this.range, this.domain);
    }

    public /* synthetic */ h0$d(g0 g0Var, k kVar, h0$a h0_a) {
        this(g0Var, kVar);
    }
}
