package com.journeyapps.barcodescanner;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$e implements a$f {
    public final /* synthetic */ a a;

    public a$e(a aVar) {
        this.a = aVar;
    }

    @Override // com.journeyapps.barcodescanner.a$f
    public void a() {
        Iterator it = a.h(this.a).iterator();
        while (it.hasNext()) {
            ((a$f) it.next()).a();
        }
    }

    @Override // com.journeyapps.barcodescanner.a$f
    public void b() {
        Iterator it = a.h(this.a).iterator();
        while (it.hasNext()) {
            ((a$f) it.next()).b();
        }
    }

    @Override // com.journeyapps.barcodescanner.a$f
    public void c(Exception exc) {
        Iterator it = a.h(this.a).iterator();
        while (it.hasNext()) {
            ((a$f) it.next()).c(exc);
        }
    }

    @Override // com.journeyapps.barcodescanner.a$f
    public void d() {
        Iterator it = a.h(this.a).iterator();
        while (it.hasNext()) {
            ((a$f) it.next()).d();
        }
    }

    @Override // com.journeyapps.barcodescanner.a$f
    public void e() {
        Iterator it = a.h(this.a).iterator();
        while (it.hasNext()) {
            ((a$f) it.next()).e();
        }
    }
}
