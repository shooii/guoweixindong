package com.journeyapps.barcodescanner;

import defpackage.i24;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$b implements a$f {
    public final /* synthetic */ b a;

    public b$b(b bVar) {
        this.a = bVar;
    }

    @Override // com.journeyapps.barcodescanner.a$f
    public void b() {
        if (b.h(this.a)) {
            b.i();
            b.j(this.a);
        }
    }

    @Override // com.journeyapps.barcodescanner.a$f
    public void c(Exception exc) {
        b bVar = this.a;
        bVar.m(b.g(bVar).getString(i24.c));
    }

    @Override // com.journeyapps.barcodescanner.a$f
    public void a() {
    }

    @Override // com.journeyapps.barcodescanner.a$f
    public void d() {
    }

    @Override // com.journeyapps.barcodescanner.a$f
    public void e() {
    }
}
