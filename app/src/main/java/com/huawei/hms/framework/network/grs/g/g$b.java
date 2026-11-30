package com.huawei.hms.framework.network.grs.g;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class g$b implements Runnable {
    final /* synthetic */ com.huawei.hms.framework.network.grs.g.j.c a;
    final /* synthetic */ String b;
    final /* synthetic */ com.huawei.hms.framework.network.grs.e.c c;
    final /* synthetic */ int d;
    final /* synthetic */ com.huawei.hms.framework.network.grs.b e;
    final /* synthetic */ g f;

    public g$b(g gVar, com.huawei.hms.framework.network.grs.g.j.c cVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2, int i, com.huawei.hms.framework.network.grs.b bVar) {
        this.f = gVar;
        this.a = cVar;
        this.b = str;
        this.c = cVar2;
        this.d = i;
        this.e = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f;
        g.a(gVar, gVar.a(this.a, this.b, this.c, this.d), this.e);
    }
}
