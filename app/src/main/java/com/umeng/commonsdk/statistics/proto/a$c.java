package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.ej;
import com.umeng.analytics.pro.eo;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$c extends eo<a> {
    private a$c() {
    }

    public void a(ed edVar, a aVar) throws dk {
        ej ejVar = (ej) edVar;
        ejVar.a(aVar.a);
        ejVar.a(aVar.c);
        ejVar.a(aVar.d);
        BitSet bitSet = new BitSet();
        if (aVar.g()) {
            bitSet.set(0);
        }
        ejVar.a(bitSet, 1);
        if (aVar.g()) {
            ejVar.a(aVar.b);
        }
    }

    public void b(ed edVar, a aVar) throws dk {
        ej ejVar = (ej) edVar;
        aVar.a = ejVar.z();
        aVar.a(true);
        aVar.c = ejVar.z();
        aVar.c(true);
        aVar.d = ejVar.x();
        aVar.d(true);
        if (ejVar.b(1).get(0)) {
            aVar.b = ejVar.z();
            aVar.b(true);
        }
    }

    public /* synthetic */ a$c(a$1 a_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void a(ed edVar, de deVar) throws dk {
        a(edVar, (a) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void b(ed edVar, de deVar) throws dk {
        b(edVar, (a) deVar);
    }
}
