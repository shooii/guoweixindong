package com.google.common.collect;

import defpackage.w0;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r0$e$a extends w0 {
    public final /* synthetic */ Iterator c;
    public final /* synthetic */ r0$e d;

    public r0$e$a(r0$e r0_e, Iterator it) {
        this.c = it;
        this.d = r0_e;
    }

    @Override // defpackage.w0
    public /* bridge */ /* synthetic */ Object a() {
        return d();
    }

    public Map$Entry d() {
        if (!this.c.hasNext()) {
            return (Map$Entry) b();
        }
        g0 g0Var = (g0) this.c.next();
        return r0$e.c(this.d).upperBound.isLessThan(g0Var.upperBound) ? (Map$Entry) b() : z.i(g0Var.upperBound, g0Var);
    }
}
