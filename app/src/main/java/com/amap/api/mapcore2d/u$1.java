package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class u$1 implements Runnable {
    final /* synthetic */ String a;

    public u$1(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            u.b(this.a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
