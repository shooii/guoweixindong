package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r$c implements Runnable {
    final /* synthetic */ r a;
    private long b;

    public r$c(r rVar, long j) {
        this.a = rVar;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b();
        this.a.a(this.b);
    }
}
