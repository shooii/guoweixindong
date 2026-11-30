package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.ej;
import com.umeng.analytics.pro.eo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$c extends eo<b> {
    private b$c() {
    }

    public void a(ed edVar, b bVar) throws dk {
        ej ejVar = (ej) edVar;
        ejVar.a(bVar.a);
        ejVar.a(bVar.b);
        ejVar.a(bVar.c);
    }

    public void b(ed edVar, b bVar) throws dk {
        ej ejVar = (ej) edVar;
        bVar.a = ejVar.z();
        bVar.a(true);
        bVar.b = ejVar.x();
        bVar.b(true);
        bVar.c = ejVar.w();
        bVar.c(true);
    }

    public /* synthetic */ b$c(b$1 b_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void a(ed edVar, de deVar) throws dk {
        a(edVar, (b) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void b(ed edVar, de deVar) throws dk {
        b(edVar, (b) deVar);
    }
}
