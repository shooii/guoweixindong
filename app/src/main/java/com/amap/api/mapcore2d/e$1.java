package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$1 implements Runnable {
    final /* synthetic */ e a;

    public e$1(e eVar) {
        this.a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e.a(this.a);
        if (!this.a.f()) {
            if (e.b(this.a) != null) {
                e.b(this.a).removeCallbacks(this);
            }
            e.a(this.a, null);
            boolean zC = e.c(this.a);
            e eVar = this.a;
            if (zC) {
                eVar.c();
                return;
            } else {
                eVar.b();
                return;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.a.a();
        e.d(this.a);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        int i = this.a.b;
        if (jCurrentTimeMillis2 < i) {
            try {
                Thread.sleep(((long) i) - jCurrentTimeMillis2);
            } catch (InterruptedException e) {
                cm.a(e, "AnimBase", "run");
            }
        }
    }
}
