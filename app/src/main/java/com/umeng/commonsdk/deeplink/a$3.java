package com.umeng.commonsdk.deeplink;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$3 implements Runnable {
    final /* synthetic */ OnAttributionListener a;
    final /* synthetic */ int b;
    final /* synthetic */ a c;

    public a$3(a aVar, OnAttributionListener onAttributionListener, int i) {
        this.c = aVar;
        this.a = onAttributionListener;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.onAttributionFail(this.b);
        } catch (Throwable unused) {
        }
    }
}
