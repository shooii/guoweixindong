package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sm2$d extends Handler implements Runnable {
    public final int a;
    public final sm2$e b;
    public final long c;
    public sm2$b d;
    public IOException e;
    public int f;
    public Thread g;
    public boolean h;
    public volatile boolean i;
    public final /* synthetic */ sm2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm2$d(sm2 sm2Var, Looper looper, sm2$e sm2_e, sm2$b sm2_b, int i, long j) {
        super(looper);
        this.j = sm2Var;
        this.b = sm2_e;
        this.d = sm2_b;
        this.a = i;
        this.c = j;
    }

    public void a(boolean z) {
        this.i = z;
        this.e = null;
        if (hasMessages(1)) {
            this.h = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.h = true;
                    this.b.c();
                    Thread thread = this.g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((sm2$b) fw3.n(this.d)).a(this.b, jElapsedRealtime, jElapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ((sm2$b) fw3.n(this.d)).n(this.b, jElapsedRealtime, jElapsedRealtime - this.c, this.f);
        this.e = null;
        sm2.d(this.j).execute((Runnable) fw3.n(sm2.a(this.j)));
    }

    public final void c() {
        sm2.b(this.j, null);
    }

    public final long d() {
        return Math.min((this.f - 1) * 1000, 5000);
    }

    public void e(int i) throws IOException {
        IOException iOException = this.e;
        if (iOException != null && this.f > i) {
            throw iOException;
        }
    }

    public void f(long j) {
        fw3.s(sm2.a(this.j) == null);
        sm2.b(this.j, this);
        if (j > 0) {
            sendEmptyMessageDelayed(1, j);
        } else {
            b();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.i) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            b();
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        c();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.c;
        sm2$b sm2_b = (sm2$b) fw3.n(this.d);
        if (this.h) {
            sm2_b.a(this.b, jElapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                sm2_b.f(this.b, jElapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                nn2.d("LoadTask", "Unexpected exception handling load completed", e);
                sm2.c(this.j, new sm2$h(e));
                return;
            }
        }
        if (i2 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.e = iOException;
        int i3 = this.f + 1;
        this.f = i3;
        sm2$c sm2_cT = sm2_b.t(this.b, jElapsedRealtime, j, iOException, i3);
        if (sm2$c.a(sm2_cT) == 3) {
            sm2.c(this.j, this.e);
        } else if (sm2$c.a(sm2_cT) != 2) {
            if (sm2$c.a(sm2_cT) == 1) {
                this.f = 1;
            }
            f(sm2$c.b(sm2_cT) != -9223372036854775807L ? sm2$c.b(sm2_cT) : d());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.h;
                this.g = Thread.currentThread();
            }
            if (!z) {
                z15.a("load:".concat(this.b.getClass().getSimpleName()));
                try {
                    this.b.a();
                    z15.b();
                } catch (Throwable th) {
                    z15.b();
                    throw th;
                }
            }
            synchronized (this) {
                this.g = null;
                Thread.interrupted();
            }
            if (this.i) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.i) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Exception e2) {
            if (this.i) {
                return;
            }
            nn2.d("LoadTask", "Unexpected exception loading stream", e2);
            obtainMessage(3, new sm2$h(e2)).sendToTarget();
        } catch (OutOfMemoryError e3) {
            if (this.i) {
                return;
            }
            nn2.d("LoadTask", "OutOfMemory error loading stream", e3);
            obtainMessage(3, new sm2$h(e3)).sendToTarget();
        } catch (Error e4) {
            if (!this.i) {
                nn2.d("LoadTask", "Unexpected error loading stream", e4);
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        }
    }
}
