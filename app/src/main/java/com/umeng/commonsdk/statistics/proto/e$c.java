package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.ej;
import com.umeng.analytics.pro.eo;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e$c extends eo<e> {
    private e$c() {
    }

    public void a(ed edVar, e eVar) throws dk {
        ej ejVar = (ej) edVar;
        BitSet bitSet = new BitSet();
        if (eVar.d()) {
            bitSet.set(0);
        }
        if (eVar.g()) {
            bitSet.set(1);
        }
        if (eVar.j()) {
            bitSet.set(2);
        }
        ejVar.a(bitSet, 3);
        if (eVar.d()) {
            ejVar.a(eVar.a);
        }
        if (eVar.g()) {
            ejVar.a(eVar.b);
        }
        if (eVar.j()) {
            ejVar.a(eVar.c);
        }
    }

    public void b(ed edVar, e eVar) throws dk {
        ej ejVar = (ej) edVar;
        BitSet bitSetB = ejVar.b(3);
        if (bitSetB.get(0)) {
            eVar.a = ejVar.z();
            eVar.a(true);
        }
        if (bitSetB.get(1)) {
            eVar.b = ejVar.x();
            eVar.b(true);
        }
        if (bitSetB.get(2)) {
            eVar.c = ejVar.z();
            eVar.c(true);
        }
    }

    public /* synthetic */ e$c(e$1 e_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void b(ed edVar, de deVar) throws dk {
        b(edVar, (e) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void a(ed edVar, de deVar) throws dk {
        a(edVar, (e) deVar);
    }
}
