package defpackage;

import android.os.Handler;
import android.os.Handler$Callback;
import android.os.HandlerThread;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ot3$b extends HandlerThread implements Handler$Callback {
    public x51 a;
    public Handler b;
    public Error c;
    public RuntimeException d;
    public ot3 e;

    public ot3$b() {
        super("ExoPlayer:PlaceholderSurface");
    }

    public ot3 a(int i) {
        boolean z;
        start();
        this.b = new Handler(getLooper(), this);
        this.a = new x51(this.b);
        synchronized (this) {
            z = false;
            this.b.obtainMessage(1, i, 0).sendToTarget();
            while (this.e == null && this.d == null && this.c == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = this.d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = this.c;
        if (error == null) {
            return (ot3) fw3.n(this.e);
        }
        throw error;
    }

    public final void b(int i) throws xx1$a {
        fw3.n(this.a);
        this.a.h(i);
        this.e = new ot3(this, this.a.g(), i != 0, null);
    }

    public void c() {
        fw3.n(this.b);
        this.b.sendEmptyMessage(2);
    }

    public final void d() {
        fw3.n(this.a);
        this.a.i();
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        try {
            if (i != 1) {
                if (i != 2) {
                    return true;
                }
                try {
                    d();
                } catch (Throwable th) {
                    try {
                        nn2.d("PlaceholderSurface", "Failed to release placeholder surface", th);
                    } finally {
                        quit();
                    }
                }
                return true;
            }
            try {
                b(message.arg1);
                synchronized (this) {
                    notify();
                }
            } catch (Error e) {
                nn2.d("PlaceholderSurface", "Failed to initialize placeholder surface", e);
                this.c = e;
                synchronized (this) {
                    notify();
                }
            } catch (RuntimeException e2) {
                nn2.d("PlaceholderSurface", "Failed to initialize placeholder surface", e2);
                this.d = e2;
                synchronized (this) {
                    notify();
                }
            } catch (xx1$a e3) {
                nn2.d("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                this.d = new IllegalStateException(e3);
                synchronized (this) {
                    notify();
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}
