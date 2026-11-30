package com.google.common.collect;

import defpackage.w0;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r0$g$b extends w0 {
    public final /* synthetic */ Iterator c;
    public final /* synthetic */ r0$g d;

    public r0$g$b(r0$g r0_g, Iterator it) {
        this.c = it;
        this.d = r0_g;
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
        if (r0$g.c(this.d).lowerBound.compareTo(g0Var.upperBound) >= 0) {
            return (Map$Entry) b();
        }
        g0 g0VarIntersection = g0Var.intersection(r0$g.c(this.d));
        return r0$g.d(this.d).contains(g0VarIntersection.lowerBound) ? z.i(g0VarIntersection.lowerBound, g0VarIntersection) : (Map$Entry) b();
    }
}
