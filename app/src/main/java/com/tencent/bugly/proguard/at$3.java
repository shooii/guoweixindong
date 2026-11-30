package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class at$3 implements Runnable {
    final /* synthetic */ Thread b;
    final /* synthetic */ Throwable c;
    final /* synthetic */ boolean g;
    final /* synthetic */ at h;
    final /* synthetic */ boolean a = false;
    final /* synthetic */ String d = null;
    final /* synthetic */ byte[] e = null;
    final /* synthetic */ boolean f = true;

    public at$3(at atVar, Thread thread, Throwable th, boolean z) {
        this.h = atVar;
        this.b = thread;
        this.c = th;
        this.g = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            al.c("post a throwable %b", Boolean.valueOf(this.a));
            at.a(this.h).a(this.b, this.c, false, this.d, this.e, this.f);
            if (this.g) {
                al.a("clear user datas", new Object[0]);
                aa.a(at.b(this.h)).x();
            }
        } catch (Throwable th) {
            if (!al.b(th)) {
                th.printStackTrace();
            }
            al.e("java catch error: %s", this.c.toString());
        }
    }
}
