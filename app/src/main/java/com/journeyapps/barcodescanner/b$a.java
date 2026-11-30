package com.journeyapps.barcodescanner;

import defpackage.cn;
import defpackage.u70;
import defpackage.zm;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$a implements zm {
    public final /* synthetic */ b a;

    public b$a(b bVar) {
        this.a = bVar;
    }

    public static /* synthetic */ void c(b$a b_a, cn cnVar) {
        b_a.a.y(cnVar);
    }

    @Override // defpackage.zm
    public void b(cn cnVar) {
        b.d(this.a).g();
        b.e(this.a).d();
        b.f(this.a).post(new u70(this, cnVar));
    }

    @Override // defpackage.zm
    public void a(List list) {
    }
}
