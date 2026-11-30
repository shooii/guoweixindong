package com.umeng.analytics.pro;

import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bw$c extends eo<bw> {
    private bw$c() {
    }

    public void a(ed edVar, bw bwVar) throws dk {
        ej ejVar = (ej) edVar;
        ejVar.a(bwVar.a);
        ejVar.a(bwVar.b);
        ejVar.a(bwVar.c);
        ejVar.a(bwVar.d);
        ejVar.a(bwVar.e);
        ejVar.a(bwVar.f);
        ejVar.a(bwVar.g);
        ejVar.a(bwVar.h);
        ejVar.a(bwVar.i);
        BitSet bitSet = new BitSet();
        if (bwVar.F()) {
            bitSet.set(0);
        }
        ejVar.a(bitSet, 1);
        if (bwVar.F()) {
            ejVar.a(bwVar.j);
        }
    }

    public void b(ed edVar, bw bwVar) throws dk {
        ej ejVar = (ej) edVar;
        bwVar.a = ejVar.z();
        bwVar.a(true);
        bwVar.b = ejVar.z();
        bwVar.b(true);
        bwVar.c = ejVar.z();
        bwVar.c(true);
        bwVar.d = ejVar.w();
        bwVar.d(true);
        bwVar.e = ejVar.w();
        bwVar.e(true);
        bwVar.f = ejVar.w();
        bwVar.f(true);
        bwVar.g = ejVar.A();
        bwVar.g(true);
        bwVar.h = ejVar.z();
        bwVar.h(true);
        bwVar.i = ejVar.z();
        bwVar.i(true);
        if (ejVar.b(1).get(0)) {
            bwVar.j = ejVar.w();
            bwVar.j(true);
        }
    }

    public /* synthetic */ bw$c(bw$1 bw_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void a(ed edVar, de deVar) throws dk {
        a(edVar, (bw) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void b(ed edVar, de deVar) throws dk {
        b(edVar, (bw) deVar);
    }
}
