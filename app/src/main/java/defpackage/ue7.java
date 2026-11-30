package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ue7 {
    public final xw4 a;
    public final AtomicLong b = new AtomicLong(-1);

    public ue7(Context context, String str) {
        this.a = ww4.b(context, yw4.a().b("mlkit:vision").a());
    }

    public static ue7 a(Context context) {
        return new ue7(context, "mlkit:vision");
    }

    public final /* synthetic */ void b(long j, Exception exc) {
        this.b.set(j);
    }

    public final synchronized void c(int i, int i2, long j, long j2) {
        AtomicLong atomicLong = this.b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && jElapsedRealtime - this.b.get() <= 1800000) {
            return;
        }
        this.a.a(new vw4(0, Arrays.asList(new ty2(i, i2, 0, j, j2, null, null, 0, -1)))).d(new te7(this, jElapsedRealtime));
    }
}
