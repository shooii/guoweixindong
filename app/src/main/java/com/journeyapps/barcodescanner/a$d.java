package com.journeyapps.barcodescanner;

import defpackage.b94;
import defpackage.s50;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$d implements b94 {
    public final /* synthetic */ a a;

    public a$d(a aVar) {
        this.a = aVar;
    }

    public static /* synthetic */ void b(a$d a_d) {
        a.g(a_d.a);
    }

    @Override // defpackage.b94
    public void a(int i) {
        a.f(this.a).postDelayed(new s50(this), 250L);
    }
}
