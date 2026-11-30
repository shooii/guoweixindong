package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.dk;
import com.umeng.analytics.pro.ed;
import com.umeng.analytics.pro.ej;
import com.umeng.analytics.pro.eo;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Response$c extends eo<Response> {
    private Response$c() {
    }

    public void a(ed edVar, Response response) throws dk {
        ej ejVar = (ej) edVar;
        ejVar.a(response.resp_code);
        BitSet bitSet = new BitSet();
        if (response.isSetMsg()) {
            bitSet.set(0);
        }
        if (response.isSetImprint()) {
            bitSet.set(1);
        }
        ejVar.a(bitSet, 2);
        if (response.isSetMsg()) {
            ejVar.a(response.msg);
        }
        if (response.isSetImprint()) {
            response.imprint.write(ejVar);
        }
    }

    public void b(ed edVar, Response response) throws dk {
        ej ejVar = (ej) edVar;
        response.resp_code = ejVar.w();
        response.setResp_codeIsSet(true);
        BitSet bitSetB = ejVar.b(2);
        if (bitSetB.get(0)) {
            response.msg = ejVar.z();
            response.setMsgIsSet(true);
        }
        if (bitSetB.get(1)) {
            d dVar = new d();
            response.imprint = dVar;
            dVar.read(ejVar);
            response.setImprintIsSet(true);
        }
    }

    public /* synthetic */ Response$c(Response$1 response$1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void b(ed edVar, de deVar) throws dk {
        b(edVar, (Response) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* bridge */ /* synthetic */ void a(ed edVar, de deVar) throws dk {
        a(edVar, (Response) deVar);
    }
}
