package com.google.common.collect;

import defpackage.gq3;
import defpackage.tm0;
import defpackage.w0;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r0$d$a extends w0 {
    public tm0 c;
    public final /* synthetic */ tm0 d;
    public final /* synthetic */ gq3 e;
    public final /* synthetic */ r0$d f;

    public r0$d$a(r0$d r0_d, tm0 tm0Var, gq3 gq3Var) {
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
        g0 g0VarCreate;
        if (r0$d.c(this.f).upperBound.isLessThan(this.c) || this.c == tm0.aboveAll()) {
            return (Map$Entry) b();
        }
        if (this.e.hasNext()) {
            g0 g0Var = (g0) this.e.next();
            g0VarCreate = g0.create(this.c, g0Var.lowerBound);
            this.c = g0Var.upperBound;
        } else {
            g0VarCreate = g0.create(this.c, tm0.aboveAll());
            this.c = tm0.aboveAll();
        }
        return z.i(g0VarCreate.lowerBound, g0VarCreate);
    }
}
