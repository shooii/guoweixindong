package com.umeng.analytics.pro;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cj$1 implements Runnable {
    final /* synthetic */ cj a;

    public cj$1(cj cjVar) {
        this.a = cjVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iA = cj.a(this.a);
        cj cjVar = this.a;
        if (iA == 0) {
            if (cj.b(cjVar)) {
                cj.a(this.a, false);
                cj.c(this.a);
                return;
            }
            return;
        }
        if (cj.b(cjVar)) {
            return;
        }
        cj.a(this.a, true);
        cj.d(this.a);
    }
}
