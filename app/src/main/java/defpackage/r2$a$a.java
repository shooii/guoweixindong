package defpackage;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class r2$a$a implements Runnable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ r2$a b;

    public r2$a$a(r2$a r2_a, Runnable runnable) {
        this.b = r2_a;
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        this.a.run();
    }
}
