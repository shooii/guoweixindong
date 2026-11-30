package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ai$1 implements Runnable {
    final /* synthetic */ Runnable a;
    final /* synthetic */ ai b;

    public ai$1(ai aiVar, Runnable runnable) {
        this.b = aiVar;
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
        synchronized (ai.a(this.b)) {
            ai.b(this.b);
        }
    }
}
