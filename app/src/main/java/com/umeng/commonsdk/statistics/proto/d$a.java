package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.dy;
import com.umeng.analytics.pro.ea;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.eg;
import com.umeng.analytics.pro.en;
import defpackage.ol5;
import java.util.HashMap;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d$a extends en<d> {
    private d$a() {
    }

    public void a(ed edVar, d dVar) throws dk {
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
                    } else if (b == 11) {
                        dVar.c = edVar.z();
                        dVar.c(true);
                    } else {
                        eg.a(edVar, b);
                    }
                } else if (b == 8) {
                    dVar.b = edVar.w();
                    dVar.b(true);
                } else {
                    eg.a(edVar, b);
                }
            } else if (b == 13) {
                ea eaVarN = edVar.n();
                dVar.a = new HashMap(eaVarN.c * 2);
                for (int i = 0; i < eaVarN.c; i++) {
                    String strZ = edVar.z();
                    e eVar = new e();
                    eVar.read(edVar);
                    dVar.a.put(strZ, eVar);
                }
                edVar.o();
                dVar.a(true);
            } else {
                eg.a(edVar, b);
            }
            edVar.m();
        }
        edVar.k();
        if (dVar.h()) {
            dVar.l();
        } else {
            ol5.a("Required field 'version' was not found in serialized data! Struct: ", this);
        }
    }

    public void b(ed edVar, d dVar) throws dk {
        dVar.l();
        edVar.a(d.m());
        if (dVar.a != null) {
            edVar.a(d.n());
            edVar.a(new ea((byte) 11, (byte) 12, dVar.a.size()));
            for (Map$Entry<String, e> map$Entry : dVar.a.entrySet()) {
                edVar.a(map$Entry.getKey());
                map$Entry.getValue().write(edVar);
            }
            edVar.e();
            edVar.c();
        }
        edVar.a(d.o());
        edVar.a(dVar.b);
        edVar.c();
        if (dVar.c != null) {
            edVar.a(d.p());
            edVar.a(dVar.c);
            edVar.c();
        }
        edVar.d();
        edVar.b();
    }

    public /* synthetic */ d$a(d$1 d_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void b(ed edVar, de deVar) throws dk {
        a(edVar, (d) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void a(ed edVar, de deVar) throws dk {
        b(edVar, (d) deVar);
    }
}
