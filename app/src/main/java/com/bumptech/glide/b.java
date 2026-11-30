package com.bumptech.glide;

import android.content.Context;
import defpackage.dr;
import defpackage.e21$a;
import defpackage.er;
import defpackage.ga2;
import defpackage.l81;
import defpackage.mi0;
import defpackage.nd;
import defpackage.od;
import defpackage.pp2;
import defpackage.qp2;
import defpackage.rw2;
import defpackage.ss0;
import defpackage.tw2;
import defpackage.tw2$a;
import defpackage.uc;
import defpackage.vp2;
import defpackage.z54;
import defpackage.z54$b;
import defpackage.zx1;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b {
    public l81 c;
    public dr d;
    public od e;
    public rw2 f;
    public zx1 g;
    public zx1 h;
    public e21$a i;
    public tw2 j;
    public mi0 k;
    public z54$b n;
    public zx1 o;
    public boolean p;
    public List q;
    public final Map a = new nd();
    public final d$a b = new d$a();
    public int l = 4;
    public a$a m = new b$a(this);

    public a a(Context context, List list, uc ucVar) {
        if (this.g == null) {
            this.g = zx1.U();
        }
        if (this.h == null) {
            this.h = zx1.S();
        }
        if (this.o == null) {
            this.o = zx1.l();
        }
        if (this.j == null) {
            this.j = new tw2$a(context).a();
        }
        if (this.k == null) {
            this.k = new ss0();
        }
        if (this.d == null) {
            int iB = this.j.b();
            if (iB > 0) {
                this.d = new qp2(iB);
            } else {
                this.d = new er();
            }
        }
        if (this.e == null) {
            this.e = new pp2(this.j.a());
        }
        if (this.f == null) {
            this.f = new vp2(this.j.d());
        }
        if (this.i == null) {
            this.i = new ga2(context);
        }
        if (this.c == null) {
            this.c = new l81(this.f, this.i, this.h, this.g, zx1.V(), this.o, this.p);
        }
        List list2 = this.q;
        if (list2 == null) {
            this.q = Collections.EMPTY_LIST;
        } else {
            this.q = Collections.unmodifiableList(list2);
        }
        d dVarB = this.b.b();
        return new a(context, this.c, this.f, this.d, this.e, new z54(this.n, dVarB), this.k, this.l, this.m, this.a, this.q, list, ucVar, dVarB);
    }

    public void b(z54$b z54_b) {
        this.n = z54_b;
    }
}
