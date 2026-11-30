package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r$2 implements Runnable {
    final /* synthetic */ boolean a = false;
    final /* synthetic */ r b;

    public r$2(r rVar) {
        this.b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            r.a(this.b, this.a);
        } catch (Throwable th) {
            al.a(th);
        }
    }
}
