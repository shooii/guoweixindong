package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class el implements Runnable {
    el$a e;

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        el$a el_a;
        try {
            if (Thread.interrupted()) {
                return;
            }
            a();
            if (Thread.interrupted() || (el_a = this.e) == null) {
                return;
            }
            el_a.a(this);
        } catch (Throwable th) {
            cs.c(th, "ThreadTask", "run");
            th.printStackTrace();
        }
    }
}
