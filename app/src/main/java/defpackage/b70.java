package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class b70 {
    public static Executor a() {
        return a21.b();
    }

    public static Executor b() {
        return zc2.b();
    }

    public static ScheduledExecutorService c() {
        return vq2.a();
    }

    public static ScheduledExecutorService d(Handler handler) {
        return new lz1(handler);
    }

    public static Executor e(Executor executor) {
        return new re4(executor);
    }
}
