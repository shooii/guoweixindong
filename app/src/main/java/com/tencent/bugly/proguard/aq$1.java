package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class aq$1 implements Runnable {
    final /* synthetic */ aq a;
    final /* synthetic */ aq b;

    public aq$1(aq aqVar, aq aqVar2) {
        this.b = aqVar;
        this.a = aqVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            al.a(aq.b().getClass(), "Register broadcast receiver of Bugly.", new Object[0]);
            synchronized (this.a) {
                aq.b(this.b).registerReceiver(aq.b(), aq.a(this.b), "com.tencent.bugly.BuglyBroadcastReceiver.permission", null);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
