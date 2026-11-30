package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.dy;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.eg;
import com.umeng.analytics.pro.en;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e$a extends en<e> {
    private e$a() {
    }

    public void a(ed edVar, e eVar) throws dk {
        edVar.j();
        while (true) {
            dy dyVarL = edVar.l();
            byte b = dyVarL.b;
            if (b == 0) {
                edVar.k();
                eVar.k();
                return;
            }
            short s = dyVarL.c;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        eg.a(edVar, b);
                    } else if (b == 11) {
                        eVar.c = edVar.z();
                        eVar.c(true);
                    } else {
                        eg.a(edVar, b);
                    }
                } else if (b == 10) {
                    eVar.b = edVar.x();
                    eVar.b(true);
                } else {
                    eg.a(edVar, b);
                }
            } else if (b == 11) {
                eVar.a = edVar.z();
                eVar.a(true);
            } else {
                eg.a(edVar, b);
            }
            edVar.m();
        }
    }

    public void b(ed edVar, e eVar) throws dk {
        eVar.k();
        edVar.a(e.l());
        if (eVar.a != null && eVar.d()) {
            edVar.a(e.m());
            edVar.a(eVar.a);
            edVar.c();
        }
        if (eVar.g()) {
            edVar.a(e.n());
            edVar.a(eVar.b);
            edVar.c();
        }
        if (eVar.c != null && eVar.j()) {
            edVar.a(e.o());
            edVar.a(eVar.c);
            edVar.c();
        }
        edVar.d();
        edVar.b();
    }

    public /* synthetic */ e$a(e$1 e_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void a(ed edVar, de deVar) throws dk {
        b(edVar, (e) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void b(ed edVar, de deVar) throws dk {
        a(edVar, (e) deVar);
    }
}
