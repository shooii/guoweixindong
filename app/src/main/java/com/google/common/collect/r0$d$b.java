package com.google.common.collect;

import defpackage.gq3;
import defpackage.tm0;
import defpackage.w0;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r0$d$b extends w0 {
    public tm0 c;
    public final /* synthetic */ tm0 d;
    public final /* synthetic */ gq3 e;
    public final /* synthetic */ r0$d f;

    public r0$d$b(r0$d r0_d, tm0 tm0Var, gq3 gq3Var) {
        this.d = tm0Var;
        this.e = gq3Var;
        this.f = r0_d;
        this.c = tm0Var;
    }

    @Override // defpackage.w0
    public /* bridge */ /* synthetic */ Object a() {
        return d();
    }

    public Map$Entry d() {
        if (this.c == tm0.belowAll()) {
            return (Map$Entry) b();
        }
        if (this.e.hasNext()) {
            g0 g0Var = (g0) this.e.next();
            g0 g0VarCreate = g0.create(g0Var.upperBound, this.c);
            this.c = g0Var.lowerBound;
            if (r0$d.c(this.f).lowerBound.isLessThan(g0VarCreate.lowerBound)) {
                return z.i(g0VarCreate.lowerBound, g0VarCreate);
            }
        } else if (r0$d.c(this.f).lowerBound.isLessThan(tm0.belowAll())) {
            g0 g0VarCreate2 = g0.create(tm0.belowAll(), this.c);
            this.c = tm0.belowAll();
            return z.i(tm0.belowAll(), g0VarCreate2);
        }
        return (Map$Entry) b();
    }
}
