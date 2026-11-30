package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ay$a extends Thread {
    final /* synthetic */ ay a;

    private ay$a(ay ayVar) {
        this.a = ayVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            setName("MarkerThread");
            while (!Thread.currentThread().isInterrupted() && ay.a(this.a) != null && ay.a(this.a).size() > 1) {
                int iB = ay.b(this.a);
                int size = ay.a(this.a).size() - 1;
                ay ayVar = this.a;
                if (iB == size) {
                    ay.a(ayVar, 0);
                } else {
                    ay.c(ayVar);
                }
                ay.d(this.a).a().postInvalidate();
                try {
                    Thread.sleep(ay.e(this.a) * 250);
                } catch (InterruptedException e) {
                    cm.a(e, "MarkerDelegateImp", "run");
                }
                if (ay.a(this.a) == null) {
                    Thread.currentThread().interrupt();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public /* synthetic */ ay$a(ay ayVar, ay$1 ay_1) {
        this(ayVar);
    }
}
