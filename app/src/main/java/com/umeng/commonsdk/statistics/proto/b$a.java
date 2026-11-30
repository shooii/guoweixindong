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
public class b$a extends en<b> {
    private b$a() {
    }

    public void a(ed edVar, b bVar) throws dk {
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
                        eg.a(edVar, b);
                    } else if (b == 8) {
                        bVar.c = edVar.w();
                        bVar.c(true);
                    } else {
                        eg.a(edVar, b);
                    }
                } else if (b == 10) {
                    bVar.b = edVar.x();
                    bVar.b(true);
                } else {
                    eg.a(edVar, b);
                }
            } else if (b == 11) {
                bVar.a = edVar.z();
                bVar.a(true);
            } else {
                eg.a(edVar, b);
            }
            edVar.m();
        }
        edVar.k();
        if (!bVar.g()) {
            ol5.a("Required field 'ts' was not found in serialized data! Struct: ", this);
        } else if (bVar.j()) {
            bVar.k();
        } else {
            ol5.a("Required field 'version' was not found in serialized data! Struct: ", this);
        }
    }

    public void b(ed edVar, b bVar) throws dk {
        bVar.k();
        edVar.a(b.l());
        if (bVar.a != null) {
            edVar.a(b.m());
            edVar.a(bVar.a);
            edVar.c();
        }
        edVar.a(b.n());
        edVar.a(bVar.b);
        edVar.c();
        edVar.a(b.o());
        edVar.a(bVar.c);
        edVar.c();
        edVar.d();
        edVar.b();
    }

    public /* synthetic */ b$a(b$1 b_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void b(ed edVar, de deVar) throws dk {
        a(edVar, (b) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void a(ed edVar, de deVar) throws dk {
        b(edVar, (b) deVar);
    }
}
