package com.huawei.hms.framework.network.grs;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$a$a implements Runnable {
    final /* synthetic */ com.huawei.hms.framework.network.grs.f.b a;
    final /* synthetic */ com.huawei.hms.framework.network.grs.e.c b;
    final /* synthetic */ c$a c;

    public c$a$a(c$a c_a, com.huawei.hms.framework.network.grs.f.b bVar, com.huawei.hms.framework.network.grs.e.c cVar) {
        this.c = c_a;
        this.a = bVar;
        this.b = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.a(this.c.a.getPackageName(), this.b);
    }
}
