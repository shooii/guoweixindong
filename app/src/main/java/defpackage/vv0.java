package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vv0 extends nw4 {
    public final Object a = new Object();
    public final ExecutorService b = Executors.newFixedThreadPool(4, new vv0$a(this));
    public volatile Handler c;

    public static Handler e(Looper looper) {
        return vv0$b.a(looper);
    }

    @Override // defpackage.nw4
    public void a(Runnable runnable) {
        this.b.execute(runnable);
    }

    @Override // defpackage.nw4
    public boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // defpackage.nw4
    public void d(Runnable runnable) {
        if (this.c == null) {
            synchronized (this.a) {
                try {
                    if (this.c == null) {
                        this.c = e(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.c.post(runnable);
    }
}
