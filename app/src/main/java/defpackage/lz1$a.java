package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lz1$a extends ThreadLocal {
    public ScheduledExecutorService a() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return b70.c();
        }
        if (Looper.myLooper() != null) {
            return new lz1(new Handler(Looper.myLooper()));
        }
        return null;
    }

    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() {
        return a();
    }
}
