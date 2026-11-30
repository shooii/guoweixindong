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
public class Response$a extends en<Response> {
    private Response$a() {
    }

    public void a(ed edVar, Response response) throws dk {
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
                    } else if (b == 12) {
                        d dVar = new d();
                        response.imprint = dVar;
                        dVar.read(edVar);
                        response.setImprintIsSet(true);
                    } else {
                        eg.a(edVar, b);
                    }
                } else if (b == 11) {
                    response.msg = edVar.z();
                    response.setMsgIsSet(true);
                } else {
                    eg.a(edVar, b);
                }
            } else if (b == 8) {
                response.resp_code = edVar.w();
                response.setResp_codeIsSet(true);
            } else {
                eg.a(edVar, b);
            }
            edVar.m();
        }
        edVar.k();
        if (response.isSetResp_code()) {
            response.validate();
        } else {
            ol5.a("Required field 'resp_code' was not found in serialized data! Struct: ", this);
        }
    }

    public void b(ed edVar, Response response) throws dk {
        response.validate();
        edVar.a(Response.access$300());
        edVar.a(Response.access$400());
        edVar.a(response.resp_code);
        edVar.c();
        if (response.msg != null && response.isSetMsg()) {
            edVar.a(Response.access$500());
            edVar.a(response.msg);
            edVar.c();
        }
        if (response.imprint != null && response.isSetImprint()) {
            edVar.a(Response.access$600());
            response.imprint.write(edVar);
            edVar.c();
        }
        edVar.d();
        edVar.b();
    }

    public /* synthetic */ Response$a(Response$1 response$1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void b(ed edVar, de deVar) throws dk {
        a(edVar, (Response) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void a(ed edVar, de deVar) throws dk {
        b(edVar, (Response) deVar);
    }
}
