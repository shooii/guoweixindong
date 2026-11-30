package com.huawei.hms.framework.network.grs.g;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class g$a implements Callable<d> {
    final /* synthetic */ com.huawei.hms.framework.network.grs.g.j.c a;
    final /* synthetic */ String b;
    final /* synthetic */ com.huawei.hms.framework.network.grs.e.c c;
    final /* synthetic */ g d;

    public g$a(g gVar, com.huawei.hms.framework.network.grs.g.j.c cVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2) {
        this.d = gVar;
        this.a = cVar;
        this.b = str;
        this.c = cVar2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public d call() {
        return new c(this.a, g.a(this.d)).a(g.a(), this.b, this.c);
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ d call() {
        return call();
    }
}
