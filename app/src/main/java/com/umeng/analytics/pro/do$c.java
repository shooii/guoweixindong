package com.umeng.analytics.pro;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class do$c extends eo<Cdo> {
    private do$c() {
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [F extends com.umeng.analytics.pro.dl, com.umeng.analytics.pro.dl] */
    public void a(ed edVar, Cdo cdo) throws dk {
        cdo.b = null;
        cdo.a = null;
        short sV = edVar.v();
        Object objA = cdo.a(edVar, sV);
        cdo.a = objA;
        if (objA != null) {
            cdo.b = cdo.a(sV);
        }
    }

    public void b(ed edVar, Cdo cdo) throws dk {
        if (cdo.a() == null || cdo.b() == null) {
            throw new ee("Cannot write a TUnion with no set value!");
        }
        edVar.a(cdo.b.a());
        cdo.b(edVar);
    }

    public /* synthetic */ do$c(do$1 do_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void a(ed edVar, de deVar) throws dk {
        b(edVar, (Cdo) deVar);
    }

    @Override // com.umeng.analytics.pro.el
    public /* synthetic */ void b(ed edVar, de deVar) throws dk {
        a(edVar, (Cdo) deVar);
    }
}
