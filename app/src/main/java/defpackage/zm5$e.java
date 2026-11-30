package defpackage;

import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class zm5$e extends HandlerThread {
    public zm5 a;

    public zm5$e(String str, zm5 zm5Var) {
        super(str);
        this.a = zm5Var;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            this.a.p.b();
            cq5.a(zm5.f0(this.a));
            zm5.m0(this.a);
            zm5 zm5Var = this.a;
            if (zm5Var != null && zm5.f0(zm5Var) != null) {
                wp5.j(zm5.f0(this.a));
                wp5.a(zm5.f0(this.a));
            }
            super.onLooperPrepared();
        } catch (Throwable unused) {
        }
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            super.run();
        } catch (Throwable unused) {
        }
    }
}
