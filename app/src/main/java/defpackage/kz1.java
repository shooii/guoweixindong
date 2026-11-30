package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kz1 extends Handler implements yv3 {
    public final iq3 a;
    public final int b;
    public final l91 c;
    public boolean d;

    public kz1(l91 l91Var, Looper looper, int i) {
        super(looper);
        this.c = l91Var;
        this.b = i;
        this.a = new iq3();
    }

    @Override // defpackage.yv3
    public void a(sp4 sp4Var, Object obj) {
        hq3 hq3VarA = hq3.a(sp4Var, obj);
        synchronized (this) {
            try {
                this.a.a(hq3VarA);
                if (!this.d) {
                    this.d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new o91("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                hq3 hq3VarB = this.a.b();
                if (hq3VarB == null) {
                    synchronized (this) {
                        hq3VarB = this.a.b();
                        if (hq3VarB == null) {
                            this.d = false;
                            return;
                        }
                    }
                }
                this.c.g(hq3VarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.b);
            if (!sendMessage(obtainMessage())) {
                throw new o91("Could not send handler message");
            }
            this.d = true;
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }
}
