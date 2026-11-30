package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ej$1 implements Runnable {
    final /* synthetic */ Runnable a;
    final /* synthetic */ ej b;

    public ej$1(ej ejVar, Runnable runnable) {
        this.b = ejVar;
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.run();
        } catch (Throwable unused) {
        }
    }
}
