package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.dz;
import com.umeng.analytics.pro.ea;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.ej;
import com.umeng.analytics.pro.eo;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$c extends eo<c> {
    private c$c() {
    }

    public void a(ed edVar, c cVar) throws dk {
        ej ejVar = (ej) edVar;
        ejVar.a(cVar.a.size());
        for (Map$Entry<String, b> map$Entry : cVar.a.entrySet()) {
            ejVar.a(map$Entry.getKey());
            map$Entry.getValue().write(ejVar);
        }
        BitSet bitSet = new BitSet();
        if (cVar.j()) {
            bitSet.set(0);
        }
        if (cVar.m()) {
            bitSet.set(1);
        }
        ejVar.a(bitSet, 2);
        if (cVar.j()) {
            ejVar.a(cVar.b.size());
            Iterator<a> it = cVar.b.iterator();
            while (it.hasNext()) {
                it.next().write(ejVar);
            }
        }
        if (cVar.m()) {
            ejVar.a(cVar.c);
        }
    }

    public void b(ed edVar, c cVar) throws dk {
        ej ejVar = (ej) edVar;
        ea eaVar = new ea((byte) 11, (byte) 12, ejVar.w());
        cVar.a = new HashMap(eaVar.c * 2);
        for (int i = 0; i < eaVar.c; i++) {
            String strZ = ejVar.z();
            b bVar = new b();
            bVar.read(ejVar);
            cVar.a.put(strZ, bVar);
        }
        cVar.a(true);
        BitSet bitSetB = ejVar.b(2);
        if (bitSetB.get(0)) {
            dz dzVar = new dz((byte) 12, ejVar.w());
            cVar.b = new ArrayList(dzVar.b);
            for (int i2 = 0; i2 < dzVar.b; i2++) {
                a aVar = new a();
                aVar.read(ejVar);
                cVar.b.add(aVar);
            }
            cVar.b(true);
        }
        if (bitSetB.get(1)) {
            cVar.c = ejVar.z();
            cVar.c(true);
        }
    }

    public /* synthetic */ c$c(c$1 c_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void b(ed edVar, de deVar) throws dk {
        b(edVar, (c) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void a(ed edVar, de deVar) throws dk {
        a(edVar, (c) deVar);
    }
}
