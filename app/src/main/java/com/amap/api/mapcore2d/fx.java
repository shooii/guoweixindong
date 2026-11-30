package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class fx implements Runnable {
    fx$a d;

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        fx$a fx_a;
        try {
            fx$a fx_a2 = this.d;
            if (fx_a2 != null) {
                fx_a2.a(this);
            }
            if (Thread.interrupted()) {
                return;
            }
            a();
            if (Thread.interrupted() || (fx_a = this.d) == null) {
                return;
            }
            fx_a.b(this);
        } catch (Throwable th) {
            Cdo.c(th, "ThreadTask", "run");
            th.printStackTrace();
        }
    }
}
