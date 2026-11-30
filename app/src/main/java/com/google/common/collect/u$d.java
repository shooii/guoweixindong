package com.google.common.collect;

import defpackage.dm2;
import defpackage.fw3;
import defpackage.gq3;
import defpackage.hd2;
import defpackage.id2;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class u$d {
    public final List a = dm2.g();

    public u$d a(g0 g0Var) {
        fw3.j(!g0Var.isEmpty(), "range must not be empty, but was %s", g0Var);
        this.a.add(g0Var);
        return this;
    }

    public u$d b(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a((g0) it.next());
        }
        return this;
    }

    public u c() {
        p$a p_a = new p$a(this.a.size());
        Collections.sort(this.a, g0.rangeLexOrdering());
        gq3 gq3VarP = id2.p(this.a.iterator());
        while (gq3VarP.hasNext()) {
            g0 g0VarSpan = (g0) gq3VarP.next();
            while (gq3VarP.hasNext()) {
                g0 g0Var = (g0) gq3VarP.peek();
                if (!g0VarSpan.isConnected(g0Var)) {
                    break;
                }
                fw3.k(g0VarSpan.intersection(g0Var).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", g0VarSpan, g0Var);
                g0VarSpan = g0VarSpan.span((g0) gq3VarP.next());
            }
            p_a.j(g0VarSpan);
        }
        p pVarN = p_a.n();
        if (pVarN.isEmpty()) {
            return u.of();
        }
        return (pVarN.size() == 1 && ((g0) hd2.h(pVarN)).equals(g0.all())) ? u.all() : new u(pVarN);
    }

    public u$d d(u$d u_d) {
        b(u_d.a);
        return this;
    }
}
