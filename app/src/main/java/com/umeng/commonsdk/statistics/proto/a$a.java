package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.dy;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.eg;
import com.umeng.analytics.pro.en;
import defpackage.ol5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$a extends en<a> {
    private a$a() {
    }

    public void a(ed edVar, a aVar) throws dk {
        edVar.j();
        while (true) {
            dy dyVarL = edVar.l();
            byte b = dyVarL.b;
            if (b == 0) {
                break;
            }
            short s = dyVarL.c;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            eg.a(edVar, b);
                        } else if (b == 10) {
                            aVar.d = edVar.x();
                            aVar.d(true);
                        } else {
                            eg.a(edVar, b);
                        }
                    } else if (b == 11) {
                        aVar.c = edVar.z();
                        aVar.c(true);
                    } else {
                        eg.a(edVar, b);
                    }
                } else if (b == 11) {
                    aVar.b = edVar.z();
                    aVar.b(true);
                } else {
                    eg.a(edVar, b);
                }
            } else if (b == 11) {
                aVar.a = edVar.z();
                aVar.a(true);
            } else {
                eg.a(edVar, b);
            }
            edVar.m();
        }
        edVar.k();
        if (aVar.m()) {
            aVar.n();
        } else {
            ol5.a("Required field 'ts' was not found in serialized data! Struct: ", this);
        }
    }

    public void b(ed edVar, a aVar) throws dk {
        aVar.n();
        edVar.a(a.o());
        if (aVar.a != null) {
            edVar.a(a.p());
            edVar.a(aVar.a);
            edVar.c();
        }
        if (aVar.b != null && aVar.g()) {
            edVar.a(a.q());
            edVar.a(aVar.b);
            edVar.c();
        }
        if (aVar.c != null) {
            edVar.a(a.r());
            edVar.a(aVar.c);
            edVar.c();
        }
        edVar.a(a.s());
        edVar.a(aVar.d);
        edVar.c();
        edVar.d();
        edVar.b();
    }

    public /* synthetic */ a$a(a$1 a_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void b(ed edVar, de deVar) throws dk {
        a(edVar, (a) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void a(ed edVar, de deVar) throws dk {
        b(edVar, (a) deVar);
    }
}
