package defpackage;

import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class fo5$b extends HandlerThread {
    public final /* synthetic */ fo5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo5$b(fo5 fo5Var, String str) {
        super(str);
        this.a = fo5Var;
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            try {
                fo5.b(this.a, new pq5(this.a.l));
            } catch (Throwable th) {
                xp5.h(th, "APSManager$ActionThread", "init 2");
            }
            try {
                wp5.j(this.a.l);
                wp5.a(this.a.l);
            } catch (Throwable th2) {
                xp5.h(th2, "APSManager$ActionThread", "init 3");
            }
            this.a.n = new so5(false);
            super.onLooperPrepared();
        } catch (Throwable th3) {
            xp5.h(th3, "APSManager$ActionThread", "onLooperPrepared");
        }
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            super.run();
        } catch (Throwable th) {
            xp5.h(th, "APSManager$ActionThread", "run");
        }
    }
}
