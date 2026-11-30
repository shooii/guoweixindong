package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ci {
    public final long e;
    public final Executor f;
    public cs4 i;
    public ds4 a = null;
    public final Handler b = new Handler(Looper.getMainLooper());
    public Runnable c = null;
    public final Object d = new Object();
    public int g = 0;
    public long h = SystemClock.uptimeMillis();
    public boolean j = false;
    public final Runnable k = new ci$a(this);
    public final Runnable l = new ci$b(this);

    public ci(long j, TimeUnit timeUnit, Executor executor) {
        this.e = timeUnit.toMillis(j);
        this.f = executor;
    }

    public void a() {
        synchronized (this.d) {
            try {
                this.j = true;
                cs4 cs4Var = this.i;
                if (cs4Var != null) {
                    cs4Var.close();
                }
                this.i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        synchronized (this.d) {
            try {
                int i = this.g;
                if (i <= 0) {
                    throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
                }
                int i2 = i - 1;
                this.g = i2;
                if (i2 == 0) {
                    if (this.i == null) {
                    } else {
                        this.b.postDelayed(this.k, this.e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object c(dw1 dw1Var) {
        try {
            return dw1Var.apply(e());
        } finally {
            b();
        }
    }

    public cs4 d() {
        cs4 cs4Var;
        synchronized (this.d) {
            cs4Var = this.i;
        }
        return cs4Var;
    }

    public cs4 e() {
        synchronized (this.d) {
            try {
                this.b.removeCallbacks(this.k);
                this.g++;
                if (this.j) {
                    throw new IllegalStateException("Attempting to open already closed database.");
                }
                cs4 cs4Var = this.i;
                if (cs4Var != null && cs4Var.isOpen()) {
                    return this.i;
                }
                ds4 ds4Var = this.a;
                if (ds4Var == null) {
                    throw new IllegalStateException("AutoCloser has not been initialized. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                cs4 writableDatabase = ds4Var.getWritableDatabase();
                this.i = writableDatabase;
                return writableDatabase;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(ds4 ds4Var) {
        if (this.a != null) {
            Log.e("ROOM", "AutoCloser initialized multiple times. Please file a bug against room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
        } else {
            this.a = ds4Var;
        }
    }

    public boolean g() {
        return !this.j;
    }

    public void h(Runnable runnable) {
        this.c = runnable;
    }
}
