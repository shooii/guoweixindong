package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ct0$c extends Handler {
    public boolean a;
    public final /* synthetic */ ct0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct0$c(ct0 ct0Var, Looper looper) {
        super(looper);
        this.b = ct0Var;
    }

    public final boolean a(Message message, cu2 cu2Var) {
        ct0$d ct0_d = (ct0$d) message.obj;
        if (!ct0_d.b) {
            return false;
        }
        int i = ct0_d.e + 1;
        ct0_d.e = i;
        if (i > ct0.s(this.b).b(3)) {
            return false;
        }
        om2 om2Var = new om2(ct0_d.a, cu2Var.dataSpec, cu2Var.uriAfterRedirects, cu2Var.responseHeaders, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - ct0_d.c, cu2Var.bytesLoaded);
        long jA = ct0.s(this.b).a(new nm2$a(om2Var, new gu2(3), cu2Var.getCause() instanceof IOException ? (IOException) cu2Var.getCause() : new ct0$f(cu2Var.getCause()), ct0_d.e));
        if (jA == -9223372036854775807L) {
            return false;
        }
        synchronized (ct0.q(this.b)) {
            try {
                if (ct0.r(this.b) != null) {
                    ct0.r(this.b).c(om2Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this) {
            try {
                if (this.a) {
                    return false;
                }
                sendMessageDelayed(Message.obtain(message), jA);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(int i, Object obj, boolean z) {
        obtainMessage(i, new ct0$d(om2.b(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
    }

    public synchronized void c() {
        removeCallbacksAndMessages(null);
        this.a = true;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Object objA;
        ct0$d ct0_d = (ct0$d) message.obj;
        try {
            int i = message.what;
            if (i == 1) {
                objA = ct0.p(this.b).a(ct0.o(this.b), (va1$d) ct0_d.d);
            } else {
                if (i != 2) {
                    throw new RuntimeException();
                }
                bu2$b bu2_bB = ct0.p(this.b).b(ct0.o(this.b), (va1$a) ct0_d.d);
                synchronized (ct0.q(this.b)) {
                    try {
                        if (ct0.r(this.b) != null && bu2_bB.b != null) {
                            ct0.r(this.b).c(bu2_bB.b.a(ct0_d.a, SystemClock.elapsedRealtime() - ct0_d.c));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                objA = bu2_bB;
            }
        } catch (cu2 e) {
            boolean zA = a(message, e);
            objA = e;
            if (zA) {
                return;
            }
        } catch (Exception e2) {
            nn2.i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
            objA = e2;
        }
        ct0.s(this.b).c(ct0_d.a);
        synchronized (this) {
            try {
                if (!this.a) {
                    ct0.t(this.b).obtainMessage(message.what, Pair.create(ct0_d.d, objA)).sendToTarget();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
