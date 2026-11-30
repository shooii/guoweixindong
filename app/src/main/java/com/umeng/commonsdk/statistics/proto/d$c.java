package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.ea;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.ej;
import com.umeng.analytics.pro.eo;
import java.util.HashMap;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d$c extends eo<d> {
    private d$c() {
    }

    public void a(ed edVar, d dVar) throws dk {
        ej ejVar = (ej) edVar;
        ejVar.a(dVar.a.size());
        for (Map$Entry<String, e> map$Entry : dVar.a.entrySet()) {
            ejVar.a(map$Entry.getKey());
            map$Entry.getValue().write(ejVar);
        }
        ejVar.a(dVar.b);
        ejVar.a(dVar.c);
    }

    public void b(ed edVar, d dVar) throws dk {
        ej ejVar = (ej) edVar;
        ea eaVar = new ea((byte) 11, (byte) 12, ejVar.w());
        dVar.a = new HashMap(eaVar.c * 2);
        for (int i = 0; i < eaVar.c; i++) {
            String strZ = ejVar.z();
            e eVar = new e();
            eVar.read(ejVar);
            dVar.a.put(strZ, eVar);
        }
        dVar.a(true);
        dVar.b = ejVar.w();
        dVar.b(true);
        dVar.c = ejVar.z();
        dVar.c(true);
    }

    public /* synthetic */ d$c(d$1 d_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void a(ed edVar, de deVar) throws dk {
        a(edVar, (d) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void b(ed edVar, de deVar) throws dk {
        b(edVar, (d) deVar);
    }
}
