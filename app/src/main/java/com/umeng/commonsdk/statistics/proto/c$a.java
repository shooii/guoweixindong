package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.dy;
import com.umeng.analytics.pro.dz;
import com.umeng.analytics.pro.ea;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.eg;
import com.umeng.analytics.pro.en;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$a extends en<c> {
    private c$a() {
    }

    public void a(ed edVar, c cVar) throws dk {
        edVar.j();
        while (true) {
            dy dyVarL = edVar.l();
            byte b = dyVarL.b;
            if (b == 0) {
                edVar.k();
                cVar.n();
                return;
            }
            short s = dyVarL.c;
            int i = 0;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        eg.a(edVar, b);
                    } else if (b == 11) {
                        cVar.c = edVar.z();
                        cVar.c(true);
                    } else {
                        eg.a(edVar, b);
                    }
                } else if (b == 15) {
                    dz dzVarP = edVar.p();
                    cVar.b = new ArrayList(dzVarP.b);
                    while (i < dzVarP.b) {
                        a aVar = new a();
                        aVar.read(edVar);
                        cVar.b.add(aVar);
                        i++;
                    }
                    edVar.q();
                    cVar.b(true);
                } else {
                    eg.a(edVar, b);
                }
            } else if (b == 13) {
                ea eaVarN = edVar.n();
                cVar.a = new HashMap(eaVarN.c * 2);
                while (i < eaVarN.c) {
                    String strZ = edVar.z();
                    b bVar = new b();
                    bVar.read(edVar);
                    cVar.a.put(strZ, bVar);
                    i++;
                }
                edVar.o();
                cVar.a(true);
            } else {
                eg.a(edVar, b);
            }
            edVar.m();
        }
    }

    public void b(ed edVar, c cVar) throws dk {
        cVar.n();
        edVar.a(c.o());
        if (cVar.a != null) {
            edVar.a(c.p());
            edVar.a(new ea((byte) 11, (byte) 12, cVar.a.size()));
            for (Map$Entry<String, b> map$Entry : cVar.a.entrySet()) {
                edVar.a(map$Entry.getKey());
                map$Entry.getValue().write(edVar);
            }
            edVar.e();
            edVar.c();
        }
        if (cVar.b != null && cVar.j()) {
            edVar.a(c.q());
            edVar.a(new dz((byte) 12, cVar.b.size()));
            Iterator<a> it = cVar.b.iterator();
            while (it.hasNext()) {
                it.next().write(edVar);
            }
            edVar.f();
            edVar.c();
        }
        if (cVar.c != null && cVar.m()) {
            edVar.a(c.r());
            edVar.a(cVar.c);
            edVar.c();
        }
        edVar.d();
        edVar.b();
    }

    public /* synthetic */ c$a(c$1 c_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void a(ed edVar, de deVar) throws dk {
        b(edVar, (c) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void b(ed edVar, de deVar) throws dk {
        a(edVar, (c) deVar);
    }
}
