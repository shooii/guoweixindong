package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class at$2 implements Runnable {
    final /* synthetic */ at a;

    public at$2(at atVar) {
        this.a = atVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            at atVar = this.a;
            atVar.a.a(atVar.e());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
