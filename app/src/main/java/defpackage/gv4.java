package defpackage;

import android.os.Handler;
import android.os.Handler$Callback;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gv4 implements jc0 {
    @Override // defpackage.jc0
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.jc0
    public long b() {
        return SystemClock.uptimeMillis();
    }

    @Override // defpackage.jc0
    public mz1 c(Looper looper, Handler$Callback handler$Callback) {
        return new hv4(new Handler(looper, handler$Callback));
    }

    @Override // defpackage.jc0
    public long d() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.jc0
    public long nanoTime() {
        return System.nanoTime();
    }

    @Override // defpackage.jc0
    public void e() {
    }
}
