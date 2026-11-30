package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class yp2 {
    public static final Object b = new Object();
    public static yp2 c;
    public final Handler a;

    public yp2(Looper looper) {
        this.a = new xv5(looper);
    }

    public static yp2 a() {
        yp2 yp2Var;
        synchronized (b) {
            try {
                yp2Var = c;
                if (yp2Var == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    yp2 yp2Var2 = new yp2(handlerThread.getLooper());
                    c = yp2Var2;
                    yp2Var = yp2Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return yp2Var;
    }

    public static Executor d() {
        return bk6.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Handler e(yp2 yp2Var) {
        return yp2Var.a;
    }

    public kw4 b(Callable callable) {
        mw4 mw4Var = new mw4();
        c(new jd6(callable, mw4Var));
        return mw4Var.a();
    }

    public void c(Runnable runnable) {
        d().execute(runnable);
    }
}
