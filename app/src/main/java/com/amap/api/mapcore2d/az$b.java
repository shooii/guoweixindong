package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class az$b {
    public boolean a = false;
    int b = 0;
    final /* synthetic */ az c;

    public az$b(az azVar) {
        this.c = azVar;
        e();
    }

    public void a() {
        bn<an> bnVar;
        if (az$a.a(this.c.e)) {
            this.c.e.b();
        }
        int i = this.b + 1;
        this.b = i;
        if (i < 20 || i % 20 != 0 || (bnVar = this.c.e.a) == null || bnVar.size() == 0) {
            return;
        }
        int size = this.c.e.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.c.e.a.get(i2).q.i();
        }
    }

    public void b() {
        az azVar = this.c;
        azVar.c.a = false;
        bn<an> bnVar = azVar.e.a;
        if (bnVar == null || bnVar.size() == 0) {
            return;
        }
        int size = this.c.e.a.size();
        for (int i = 0; i < size; i++) {
            this.c.e.a.get(i).q.b();
        }
    }

    public void c() {
        bn<an> bnVar = this.c.e.a;
        if (bnVar == null || bnVar.size() == 0) {
            return;
        }
        try {
            int size = this.c.e.a.size();
            for (int i = 0; i < size; i++) {
                this.c.e.a.get(i).q.d();
            }
        } catch (Throwable unused) {
        }
    }

    public void d() {
        bv bvVar;
        bn<an> bnVar = this.c.e.a;
        if (bnVar == null || bnVar.size() == 0) {
            return;
        }
        int size = this.c.e.a.size();
        for (int i = 0; i < size; i++) {
            an anVar = this.c.e.a.get(i);
            if (anVar != null && (bvVar = anVar.q) != null) {
                bvVar.c();
            }
        }
    }

    public void e() {
        bv bvVar;
        bn<an> bnVar = this.c.e.a;
        if (bnVar == null || bnVar.size() == 0) {
            return;
        }
        int size = this.c.e.a.size();
        for (int i = 0; i < size; i++) {
            an anVar = this.c.e.a.get(i);
            if (anVar != null && (bvVar = anVar.q) != null) {
                bvVar.h();
            }
        }
    }
}
