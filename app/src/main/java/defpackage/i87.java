package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class i87 extends hy1 {
    public final HashMap f = new HashMap();
    public final Context g;
    public volatile Handler h;
    public final t67 i;
    public final ki0 j;
    public final long k;
    public final long l;
    public volatile Executor m;

    public i87(Context context, Looper looper, Executor executor) {
        t67 t67Var = new t67(this, null);
        this.i = t67Var;
        this.g = context.getApplicationContext();
        this.h = new fn6(looper, t67Var);
        this.j = ki0.a();
        this.k = 5000L;
        this.l = 300000L;
        this.m = executor;
    }

    public static /* bridge */ /* synthetic */ long f(i87 i87Var) {
        return i87Var.l;
    }

    public static /* bridge */ /* synthetic */ Context g(i87 i87Var) {
        return i87Var.g;
    }

    public static /* bridge */ /* synthetic */ Handler h(i87 i87Var) {
        return i87Var.h;
    }

    public static /* bridge */ /* synthetic */ ki0 i(i87 i87Var) {
        return i87Var.j;
    }

    public static /* bridge */ /* synthetic */ HashMap j(i87 i87Var) {
        return i87Var.f;
    }

    @Override // defpackage.hy1
    public final void c(q27 q27Var, ServiceConnection serviceConnection, String str) {
        ew3.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f) {
            try {
                a47 a47Var = (a47) this.f.get(q27Var);
                if (a47Var == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + q27Var.toString());
                }
                if (!a47Var.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + q27Var.toString());
                }
                a47Var.f(serviceConnection, str);
                if (a47Var.i()) {
                    this.h.sendMessageDelayed(this.h.obtainMessage(0, q27Var), this.k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.hy1
    public final boolean e(q27 q27Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        ew3.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f) {
            try {
                a47 a47Var = (a47) this.f.get(q27Var);
                if (executor == null) {
                    executor = this.m;
                }
                if (a47Var == null) {
                    a47Var = new a47(this, q27Var);
                    a47Var.d(serviceConnection, serviceConnection, str);
                    a47Var.e(str, executor);
                    this.f.put(q27Var, a47Var);
                } else {
                    this.h.removeMessages(0, q27Var);
                    if (a47Var.h(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + q27Var.toString());
                    }
                    a47Var.d(serviceConnection, serviceConnection, str);
                    int iA = a47Var.a();
                    if (iA == 1) {
                        serviceConnection.onServiceConnected(a47Var.b(), a47Var.c());
                    } else if (iA == 2) {
                        a47Var.e(str, executor);
                    }
                }
                zJ = a47Var.j();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zJ;
    }
}
