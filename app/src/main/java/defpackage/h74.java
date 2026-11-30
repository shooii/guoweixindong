package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h74 {
    public boolean a;
    public final Handler b = new Handler(Looper.getMainLooper(), new h74$a());

    public synchronized void a(u64 u64Var, boolean z) {
        try {
            if (this.a || z) {
                this.b.obtainMessage(1, u64Var).sendToTarget();
            } else {
                this.a = true;
                u64Var.n();
                this.a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
