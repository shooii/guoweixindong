package org.repackage.com.vivo.identifier;

import android.content.ContentValues;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class IdentifierIdClient$1 implements Runnable {
    final /* synthetic */ IdentifierIdClient a;

    public IdentifierIdClient$1(IdentifierIdClient identifierIdClient) {
        this.a = identifierIdClient;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (IdentifierIdClient.l() + IdentifierIdClient.m() + IdentifierIdClient.n() + IdentifierIdClient.o() + IdentifierIdClient.p() + IdentifierIdClient.q() + IdentifierIdClient.r() + IdentifierIdClient.o() + IdentifierIdClient.s() + IdentifierIdClient.t() + IdentifierIdClient.u() + IdentifierIdClient.v() > 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("oaid", IdentifierIdClient.a(this.a, IdentifierIdClient.l(), IdentifierIdClient.m(), IdentifierIdClient.n(), IdentifierIdClient.w()));
            contentValues.put("vaid", IdentifierIdClient.a(this.a, IdentifierIdClient.p(), IdentifierIdClient.q(), IdentifierIdClient.r(), IdentifierIdClient.o()));
            contentValues.put("aaid", IdentifierIdClient.a(this.a, IdentifierIdClient.s(), IdentifierIdClient.t(), IdentifierIdClient.u(), IdentifierIdClient.v()));
            IdentifierIdClient.x().a(7, "vivo", new ContentValues[]{contentValues});
            IdentifierIdClient.a(IdentifierIdClient.b(IdentifierIdClient.c(IdentifierIdClient.d(IdentifierIdClient.e(IdentifierIdClient.f(0))))));
            IdentifierIdClient.g(IdentifierIdClient.h(IdentifierIdClient.i(IdentifierIdClient.j(IdentifierIdClient.k(IdentifierIdClient.l(0))))));
        }
    }
}
