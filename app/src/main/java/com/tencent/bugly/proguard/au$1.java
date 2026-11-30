package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class au$1 implements Runnable {
    final /* synthetic */ au a;

    public au$1(au auVar) {
        this.a = auVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        au.a(this.a);
    }
}
