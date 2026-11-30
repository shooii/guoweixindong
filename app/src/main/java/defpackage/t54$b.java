package defpackage;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class t54$b implements Runnable {
    public Callable a;
    public yj0 b;
    public Handler c;

    public t54$b(Handler handler, Callable callable, yj0 yj0Var) {
        this.a = callable;
        this.b = yj0Var;
        this.c = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object objCall;
        try {
            objCall = this.a.call();
        } catch (Exception unused) {
            objCall = null;
        }
        this.c.post(new t54$b$a(this, this.b, objCall));
    }
}
