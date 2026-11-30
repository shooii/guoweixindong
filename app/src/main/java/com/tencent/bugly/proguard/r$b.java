package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r$b implements Runnable {
    final /* synthetic */ r a;

    public r$b(r rVar) {
        this.a = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < r.b(this.a)) {
            ak.a().a(new r$b(this.a), (r.b(this.a) - jCurrentTimeMillis) + 5000);
        } else {
            this.a.a(3, false);
            this.a.a();
        }
    }
}
